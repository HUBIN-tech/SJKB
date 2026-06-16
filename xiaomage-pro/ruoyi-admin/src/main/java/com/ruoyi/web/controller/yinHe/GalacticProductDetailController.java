package com.ruoyi.web.controller.yinHe;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.mes.*;
import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.domain.yinHe.GalacticProductDetail;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.web.temuUtils;
import com.ruoyi.system.service.mes.GalacticProductDetailService;
import com.ruoyi.system.service.mes.MesSysService;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/galactic/productDetail")
public class GalacticProductDetailController extends BaseController {

    @Autowired
    private GalacticProductDetailService galacticProductDetailService;

    @Autowired
    private MesSysService mesSysService;


    @Autowired
    private TemuOperRecordService temuOperRecordService;

    @GetMapping("/list")
    public TableDataInfo list(GalacticProductDetail galacticProductDetail)
    {
        startPage();
        List<GalacticProductDetail> list = galacticProductDetailService.getGalacticList(galacticProductDetail);
        return getDataTable(list);
    }

    @Log(title = "导出产品信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GalacticProductDetail galacticProductDetail)
    {
        List<GalacticProductDetail> list = galacticProductDetailService.getGalacticList(galacticProductDetail);
        ExcelUtil<GalacticProductDetail> util = new ExcelUtil<GalacticProductDetail>(GalacticProductDetail.class);
        util.exportExcel(response, list, "产品信息");
    }

    /**
     *
     * @param receiveVo
     * @return
     */
    @GetMapping("/addVal")
    public void addVal(ReceiveVo receiveVo, String galacticVal,HttpServletRequest request) {
        Map<String,Object> returnMap =new HashMap<>();
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0) {
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for (MesSys mesSys : list) {
                mesSys.setVal(galacticVal);
                mesSys.setKjUpdateDate(DateUtils.getTime());
                mesSysService.updateMesSysByMallId(mesSys);
            }
        }
    }

    /**
     *  店铺广告数据
     * @param receiveVo
     * @return
     */
    @GetMapping("/getproductDetail")
    public void getproductDetail(ReceiveVo receiveVo,Long userId,HttpServletRequest request) {
        Map<String,Object> returnMap =new HashMap<>();
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0) {
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for (MesSys mesSys : list) {
                TemuOperRecord temuOperRecord = new TemuOperRecord();
                temuOperRecord.setCreateTime(new Date());
                temuOperRecord.setCreateBy(String.valueOf(userId));
                temuOperRecord.setStatus(0);
                temuOperRecord.setMallName(mesSys.getMallName());
                temuOperRecord.setTitle("获取银河的产品信息.");


                JSONObject json = temuUtils.productInfoPageInfo(mesSys.getVal(),1,10);
                if(!json.getString("successful").equals("true") ) {
                    return ;
                }
                Integer total =  json.getJSONObject("data").getInteger("total");
                temuOperRecord.setDataNum(total);
                temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                galacticProductDetailService.delGalacticList(mesSys.getMallId());
                int k = 1;
                while (k * 100 < total+100) {
                    json = temuUtils.productInfoPageInfo(mesSys.getVal(),k,100);
                    if(!json.getString("successful").equals("true") ) {
                        return ;
                    }
                    JSONObject data = json.getJSONObject("data");
                    JSONArray records = data.getJSONArray("records");
                    for (int i = 0; i < records.size(); i++) {
                        GalacticProductDetail galacticProductDetail = new GalacticProductDetail();
                        galacticProductDetail.setMallId(mesSys.getMallId());
                        galacticProductDetail.setMallName(mesSys.getMallName());
                        galacticProductDetail.setProductCode(records.getJSONObject(i).getString("productCode"));
                        galacticProductDetail.setStyleCode(records.getJSONObject(i).getString("styleCode"));
                        galacticProductDetail.setColorCode(records.getJSONObject(i).getString("colorCode"));
                        galacticProductDetail.setSizeCode(records.getJSONObject(i).getString("sizeCode"));
                        JSONObject size = records.getJSONObject(i).getJSONObject("extendInfo").getJSONObject("size");
                        String si = size.getString("length")+"*"+size.getString("width")+"*"+size.getString("height");
                        galacticProductDetail.setSize(si);
                        galacticProductDetail.setWeight(size.getString("weight"));
                        galacticProductDetail.setStockNum(records.getJSONObject(i).getInteger("stockNum")== null?0:records.getJSONObject(i).getInteger("stockNum"));
                        galacticProductDetailService.saveGalacticProductDetail(galacticProductDetail);
                    }
                    k++;
                }
            }
        }
    }



}
