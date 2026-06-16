package com.ruoyi.web.controller.temu;


import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.core.domain.excel.YinHeOrder;
import com.ruoyi.common.core.domain.mes.MesSys;
import com.ruoyi.common.core.domain.mes.ReceiveVo;
import com.ruoyi.common.core.domain.temu.TemuBatchOrder;
import com.ruoyi.common.core.domain.temu.TemuBatchOrderImport;
import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.domain.temu.TemuOrder;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.web.temuUsUtils;
import com.ruoyi.system.service.Temu.TemuBatchOrderService;
import com.ruoyi.system.service.mes.MesSysService;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * temu合作仓比对Controller
 *
 * @author ruoyi
 * @date 2026-05-12
 */
@RestController
@RequestMapping("/temu/batchOrder")
public class TemuBatchOrderController extends BaseController
{
    @Autowired
    private TemuBatchOrderService temuBatchOrderService;

    @Autowired
    private MesSysService mesSysService;

    @Autowired
    private TemuOperRecordService temuOperRecordService;

    /**
     * 查询temu合作仓比对列表
     */
    @GetMapping("/list")
    public TableDataInfo list(TemuBatchOrder temuBatchOrder)
    {
        startPage();
        List<TemuBatchOrder> list = temuBatchOrderService.selectTemuBatchOrderList(temuBatchOrder);
        return getDataTable(list);
    }

    /**
     * 导出temu合作仓比对列表
     */
    @Log(title = "temu合作仓比对", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TemuBatchOrder temuBatchOrder)
    {
        List<TemuBatchOrder> list = temuBatchOrderService.selectTemuBatchOrderList(temuBatchOrder);
        ExcelUtil<TemuBatchOrder> util = new ExcelUtil<TemuBatchOrder>(TemuBatchOrder.class);
        util.exportExcel(response, list, "temu合作仓比对数据");
    }

    /**
     * 获取temu合作仓比对详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(temuBatchOrderService.selectTemuBatchOrderById(id));
    }

    /**
     * 新增temu合作仓比对
     */
    @Log(title = "temu合作仓比对", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TemuBatchOrder temuBatchOrder)
    {
        return toAjax(temuBatchOrderService.insertTemuBatchOrder(temuBatchOrder));
    }

    /**
     * 修改temu合作仓比对
     */
    @Log(title = "temu合作仓比对", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TemuBatchOrder temuBatchOrder)
    {
        return toAjax(temuBatchOrderService.updateTemuBatchOrder(temuBatchOrder));
    }

    /**
     * 删除temu合作仓比对
     */
    @Log(title = "temu合作仓比对", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(temuBatchOrderService.deleteTemuBatchOrderByIds(ids));
    }


    /**
     *  获取合作仓履约订单
     * @param receiveVo
     * @return
     */
    @GetMapping("/addTemuWorkHouse")
    public AjaxResult addTemuWorkHouse(ReceiveVo receiveVo, String beginTime, String endTime, Long userId, HttpServletRequest request) {
        Map<String,Object> rmap = new HashMap<>();
        String userName = getUsernameByCookie(request);
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0){
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for(MesSys mesSys : list){
                Thread thread = new Thread() {
                    @Override
                    public void run() {
                        try {
                            addWorkHouse(mesSys,beginTime,endTime,userName,userId);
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


    @Log(title = "银河成本导入", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    @Transactional
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        int num = 0;
        int subjectNum = 0;

        ExcelUtil<TemuBatchOrderImport> util = new ExcelUtil<TemuBatchOrderImport>(TemuBatchOrderImport.class);
        List<TemuBatchOrderImport> temuBatchOrders = util.importExcel(file.getInputStream(),"数据");
        num = temuBatchOrders.size();
        for (TemuBatchOrderImport temuBatchOrder : temuBatchOrders){
            String parOrderSn = temuBatchOrder.getParentOrderSn();
            String batchOrderNo = temuBatchOrder.getBatchOrderNo();
            TemuBatchOrder temuBatchOrderUp = new TemuBatchOrder();
            temuBatchOrderUp.setBatchOrderNo(batchOrderNo);
            temuBatchOrderUp.setParentOrderSn(parOrderSn);
            temuBatchOrderUp.setIfHave("是");
            temuBatchOrderService.updateBatchOrder(temuBatchOrderUp);
            subjectNum = subjectNum +1;
        }
        return success("执行完成：共"+num+"条数据,其中成功导入"+subjectNum+"条数据");
    }



    public void addWorkHouse(MesSys mesSys,String beginTime,String endTime,String userName,Long userId){
        TemuOperRecord temuOperRecord = new TemuOperRecord();
        temuOperRecord.setCreateTime(new Date());
        temuOperRecord.setCreateBy(String.valueOf(userId));
        temuOperRecord.setStatus(0);
        temuOperRecord.setMallName(mesSys.getMallName());
        temuOperRecord.setTitle("获取"+beginTime+"-"+endTime+"的发货仓履约信息.");
        int comNum = 0;
        try {
            long start_ts = DateUtils.getTimeStampByDayString(beginTime)/1000;
            long end_ts = DateUtils.getTimeStampByDayEndString(endTime)/1000;
            List<Object> sellerNoteLabelList = new ArrayList<>();
            JSONObject json = temuUsUtils.recentOrderList(1,1,20,0,1,start_ts,end_ts,"UTC+8",sellerNoteLabelList,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),mesSys.getProject());
            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                return ;
            }
            BigInteger mallId = mesSys.getMallId();
            String mallName = mesSys.getMallName();
            Integer total =  json.getJSONObject("result").getInteger("totalItemNum");
            temuOperRecord.setDataNum(total);
            temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
            int k = 1;
            while (k * 100 <= total+100) {
                mesSys = mesSysService.getMesSys(mesSys.getId());
                json = temuUsUtils.recentOrderList(1,k,100,0,1,start_ts,end_ts,"UTC+8",sellerNoteLabelList,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),mesSys.getProject());
                if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                    return ;
                }
                JSONArray pageItems = json.getJSONObject("result").getJSONArray("pageItems");
                for (int i = 0; i < pageItems.size(); i++) {
                    JSONObject parentOrderMap = pageItems.getJSONObject(i).getJSONObject("parentOrderMap");
                    String parentOrderSn = parentOrderMap.getString("parentOrderSn");
                    String parentOrderTimeStr = parentOrderMap.getString("parentOrderTimeStr");
                    JSONArray cwBatchOrderInfo = parentOrderMap.getJSONArray("cwBatchOrderInfo");
                    String batchOrderNo = parentOrderMap.getString("batchOrderNo");
                    if (cwBatchOrderInfo != null && cwBatchOrderInfo.size() > 0) {
                        batchOrderNo = cwBatchOrderInfo.getJSONObject(0).getString("batchOrderNo");
                    }
                    TemuBatchOrder temuBatchOrder = new TemuBatchOrder();
                    temuBatchOrder.setBatchOrderNo(batchOrderNo);
                    temuBatchOrder.setCreateDate(parentOrderTimeStr);
                    temuBatchOrder.setParentOrderSn(parentOrderSn);
                    temuBatchOrder.setMallId(mallId);
                    temuBatchOrder.setMallName(mesSys.getMallName());
                    temuBatchOrder.setIfHave("否");
                    temuBatchOrderService.insertTemuBatchOrder(temuBatchOrder);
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









}
