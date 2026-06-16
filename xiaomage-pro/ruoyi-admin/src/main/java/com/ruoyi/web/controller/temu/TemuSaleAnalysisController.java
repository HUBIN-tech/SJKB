package com.ruoyi.web.controller.temu;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.core.domain.mes.*;
import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.domain.temu.TemuSaleAnalysis;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.web.temuUsUtils;
import com.ruoyi.system.service.Temu.TemuSaleAnalysisService;
import com.ruoyi.system.service.mes.MesSysService;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.core.page.TableDataInfo;

import java.util.*;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2026-01-23
 */
@RestController
@RequestMapping("/temu/analysis")
public class TemuSaleAnalysisController extends BaseController
{
    @Autowired
    private TemuSaleAnalysisService temuSaleAnalysisService;

    @Autowired
    private MesSysService mesSysService;

    @Autowired
    private TemuOperRecordService temuOperRecordService;

    /**
     *  抓取半托销量分析
     * @param receiveVo
     * @return
     */
    @GetMapping("/getTemuAnalysis")
    public AjaxResult getTemuAnalysis(ReceiveVo receiveVo, String beginTime, String endTime,Long userId, HttpServletRequest request) {
        Map<String,Object> rmap = new HashMap<>();
        String userName = getUsernameByCookie(request);
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0){
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for(MesSys mesSys : list){
                Thread thread = new Thread() {
                    @Override
                    public void run() {
                        try {
                            getTemuAnalysis(mesSys,userName,userId);
                            getTemuAnalysisWeek(mesSys,userName,userId);
                        } catch (Exception e) {
                            System.out.println(mesSys.getSysName()+"异常");
                        }
                    }
                };
                thread.start();
            }
        }
        return success("执行成功！");
    }

    public void getTemuAnalysisWeek(MesSys mesSys,String userName,Long userId){
        TemuOperRecord temuOperRecord = new TemuOperRecord();
        temuOperRecord.setCreateTime(new Date());
        temuOperRecord.setCreateBy(String.valueOf(userId));
        temuOperRecord.setStatus(0);
        temuOperRecord.setMallName(mesSys.getMallName());
        temuOperRecord.setTitle("获取的半托周销量分析");

        int comNum = 0;
        try {
            JSONObject json = temuUsUtils.analysisDetail(1,30,"DESC","goodsSkuQty",1,mesSys.getVal(),mesSys.getMallId());
            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                return ;
            }
            Integer total =  json.getJSONObject("result").getInteger("total");
            temuOperRecord.setDataNum(total);
            temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
            int k = 1;
            while (k * 50 < total+50) {
                json = temuUsUtils.analysisDetail(k,50,"DESC","goodsSkuQty",1,mesSys.getVal(),mesSys.getMallId());
                if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                    return ;
                }
                JSONArray dataList = json.getJSONObject("result").getJSONArray("saleAnalysisDetailDTOList");
                for (int i = 0; i < dataList.size(); i++) {
                    String skuExtCode = dataList.getJSONObject(i).getString("skuExtCode");
                    String productId =  dataList.getJSONObject(i).getString("productId");
                    Integer goodsSkuQty = dataList.getJSONObject(i).getInteger("goodsSkuQty");
                    String skuSize = dataList.getJSONObject(i).getString("skuSize");
                    TemuSaleAnalysis temuSaleAnalysis = new TemuSaleAnalysis();
                    temuSaleAnalysis.setSkcCode(skuExtCode);
                    temuSaleAnalysis.setColorSize(skuSize);
                    temuSaleAnalysis.setSpuId(productId);
                    temuSaleAnalysis.setWeekSale(goodsSkuQty);
                    temuSaleAnalysis.setUpdateDate(new Date());
                    temuSaleAnalysisService.insertTemuSaleAnalysis(temuSaleAnalysis);
                    comNum = comNum + 1;
                }
                k++;
            }
            temuOperRecord.setStatus(1);
            temuOperRecord.setCompleteNum(comNum);
            temuOperRecord.setCompleteTime(new Date());
            temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
        }catch (Exception e){
            temuOperRecord.setStatus(2);
            temuOperRecord.setCompleteNum(comNum);
            temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);

        }

    }

    public void getTemuAnalysis(MesSys mesSys,String userName,Long userId){
        TemuOperRecord temuOperRecord = new TemuOperRecord();
        temuOperRecord.setCreateTime(new Date());
        temuOperRecord.setCreateBy(String.valueOf(userId));
        temuOperRecord.setStatus(0);
        temuOperRecord.setMallName(mesSys.getMallName());
        temuOperRecord.setTitle("获取的半托日销量分析");

        int comNum = 0;
        try {
            JSONObject json = temuUsUtils.analysisDetail(1,30,"DESC","goodsSkuQty",4,mesSys.getVal(),mesSys.getMallId());
            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                return ;
            }
            Integer total =  json.getJSONObject("result").getInteger("total");
            temuOperRecord.setDataNum(total);
            temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
            int k = 1;
            while (k * 50 < total+50) {
                json = temuUsUtils.analysisDetail(k,50,"DESC","goodsSkuQty",4,mesSys.getVal(),mesSys.getMallId());
                if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                    return ;
                }
                JSONArray dataList = json.getJSONObject("result").getJSONArray("saleAnalysisDetailDTOList");
                for (int i = 0; i < dataList.size(); i++) {
                    String skuExtCode = dataList.getJSONObject(i).getString("skuExtCode");
                    String productId =  dataList.getJSONObject(i).getString("productId");
                    Integer goodsSkuQty = dataList.getJSONObject(i).getInteger("goodsSkuQty");
                    String skuSize = dataList.getJSONObject(i).getString("skuSize");
                    TemuSaleAnalysis temuSaleAnalysis = new TemuSaleAnalysis();
                    temuSaleAnalysis.setSkcCode(skuExtCode);
                    temuSaleAnalysis.setSpuId(productId);
                    temuSaleAnalysis.setColorSize(skuSize);
                    temuSaleAnalysis.setDaySale(goodsSkuQty);
                    temuSaleAnalysis.setUpdateDate(new Date());
                    temuSaleAnalysisService.insertTemuSaleAnalysis(temuSaleAnalysis);
                    comNum = comNum + 1;
                }
                k++;
            }

            temuOperRecord.setStatus(1);
            temuOperRecord.setCompleteNum(comNum);
            temuOperRecord.setCompleteTime(new Date());
            temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
        }catch (Exception e){
            temuOperRecord.setStatus(2);
            temuOperRecord.setCompleteNum(comNum);
            temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);

        }

    }

    //{"pageNum":1,"pageSize":30,"sortType":"DESC","sortField":"goodsSkuQty","timeType":4} 今日
    //{"pageNum":1,"pageSize":30,"sortType":"DESC","sortField":"goodsSkuQty","timeType":1} 7日



    /**
     * 查询销量分析列表
     */
    @GetMapping("/list")
    public TableDataInfo list(TemuSaleAnalysis temuSaleAnalysis)
    {
        startPage();
        List<TemuSaleAnalysis> list = temuSaleAnalysisService.selectTemuSaleAnalysisList(temuSaleAnalysis);
        return getDataTable(list);
    }

    /**
     * 导出销量分析列表
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TemuSaleAnalysis temuSaleAnalysis)
    {
        List<TemuSaleAnalysis> list = temuSaleAnalysisService.selectTemuSaleAnalysisList(temuSaleAnalysis);
        ExcelUtil<TemuSaleAnalysis> util = new ExcelUtil<TemuSaleAnalysis>(TemuSaleAnalysis.class);
        util.exportExcel(response, list, "销量分析数据");
    }

    /**
     * 获取销量分析详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(temuSaleAnalysisService.selectTemuSaleAnalysisById(id));
    }

    /**
     * 新增销量分析
     */
    @Log(title = "销量分析", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TemuSaleAnalysis temuSaleAnalysis)
    {
        return toAjax(temuSaleAnalysisService.insertTemuSaleAnalysis(temuSaleAnalysis));
    }

    /**
     * 修改销量分析
     */
    @Log(title = "销量分析", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TemuSaleAnalysis temuSaleAnalysis)
    {
        return toAjax(temuSaleAnalysisService.updateTemuSaleAnalysis(temuSaleAnalysis));
    }

    /**
     * 删除销量分析
     */
    @Log(title = "销量分析", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(temuSaleAnalysisService.deleteTemuSaleAnalysisByIds(ids));
    }
}
