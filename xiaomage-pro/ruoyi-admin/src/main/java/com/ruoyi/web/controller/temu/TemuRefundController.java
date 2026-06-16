package com.ruoyi.web.controller.temu;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.mes.MesSys;
import com.ruoyi.common.core.domain.mes.ReceiveVo;
import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.domain.temu.TemuRefund;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.web.temuUsUtils;
import com.ruoyi.system.service.mes.MesSysService;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import com.ruoyi.system.service.mes.TemuRefundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigInteger;
import java.util.*;

@RestController
@RequestMapping("/temu/refund")
public class TemuRefundController extends BaseController {

    @Autowired
    private TemuRefundService temuRefundService;

    @Autowired
    private MesSysService mesSysService;

    @Autowired
    private TemuOperRecordService temuOperRecordService;

    /**
     * 查询【请填写功能名称】列表
     */
    @GetMapping("/list")
    public TableDataInfo list(TemuRefund temuRefund)
    {
        startPage();
        List<TemuRefund> list = temuRefundService.selectTemuRefundList(temuRefund);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @Log(title = "【售后数据】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TemuRefund temuRefund)
    {
        List<TemuRefund> list = temuRefundService.selectTemuRefundList(temuRefund);
        ExcelUtil<TemuRefund> util = new ExcelUtil<TemuRefund>(TemuRefund.class);
        util.exportExcel(response, list, "售后数据");
    }

    /**
     * 抓取售后单
     */
    @GetMapping("/getTemuRefund")
    public void getTemuRefund(HttpServletRequest request,Long userId, ReceiveVo receiveVo)
    {
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0) {
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for (MesSys mesSys : list) {
                TemuOperRecord temuOperRecord = new TemuOperRecord();
                temuOperRecord.setCreateTime(new Date());
                temuOperRecord.setCreateBy(String.valueOf(userId));
                temuOperRecord.setStatus(0);
                temuOperRecord.setMallName(mesSys.getMallName());
                temuOperRecord.setTitle("抓取售后单数据.");
                JSONObject json = temuUsUtils.queryReturnAndRefundPaList(temuUsUtils.getValByProject(mesSys),2110,5000,7000,true,true,1,10,mesSys.getMallId(),mesSys.getProject());
                if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                    return ;
                }
                BigInteger mallId = mesSys.getMallId();
                String mallName = mesSys.getMallName();
                Integer total =  json.getJSONObject("result").getJSONObject("mmsPageVO").getInteger("totalCount");
                int comNum = 0;
                temuOperRecord.setDataNum(total);
                temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                int k = 1;
                while (k * 100 <= total+100) {
                    mesSys = mesSysService.getMesSys(mesSys.getId());
                    json = temuUsUtils.queryReturnAndRefundPaList(temuUsUtils.getValByProject(mesSys),2110,5000,7000,true,true,k,100,mesSys.getMallId(),mesSys.getProject());
                    if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                        return ;
                    }
                    JSONArray data = json.getJSONObject("result").getJSONObject("mmsPageVO").getJSONArray("data");
                    for (int i = 0; i < data.size(); i++) {
                        String parentAfterSalesSn = data.getJSONObject(i).getString("parentAfterSalesSn");
                        String afterSalesTypeDesc = data.getJSONObject(i).getString("afterSalesTypeDesc");
                        String afterSalesTypeRemark = data.getJSONObject(i).getString("afterSalesTypeRemark");
                        String parentOrderSn = data.getJSONObject(i).getString("parentOrderSn");
                        String parentOrderShippingStatusDesc = data.getJSONObject(i).getString("parentOrderShippingStatusDesc");
                        String applicantScene  = data.getJSONObject(i).getString("applicantScene");
                        String beginTime = "";
                        String finishTime = "";
                        JSONArray operateNodeVOList = data.getJSONObject(i).getJSONArray("operateNodeVOList");
                        for (int j = 0; j < operateNodeVOList.size(); j++) {
                            if (operateNodeVOList.getJSONObject(j).getString("operateNodeName").equals("请求时间")){
                                beginTime = operateNodeVOList.getJSONObject(j).getString("operateTimeStr");
                            }
                            if (operateNodeVOList.getJSONObject(j).getString("operateNodeName").equals("退款完成时间")){
                                finishTime = operateNodeVOList.getJSONObject(j).getString("operateTimeStr");
                            }
                        }

                        JSONArray afterSalesItemVOList = data.getJSONObject(i).getJSONArray("afterSalesItemVOList");

                        for (int j = 0; j < afterSalesItemVOList.size(); j++) {
                            String goodsSpec = afterSalesItemVOList.getJSONObject(j).getString("goodsSpec");
                            String productSkuId = afterSalesItemVOList.getJSONObject(j).getString("productSkuId");
                            String productSkcId = afterSalesItemVOList.getJSONObject(j).getString("productSkcId");
                            String productSpuId = afterSalesItemVOList.getJSONObject(j).getString("productSpuId");
                            String afterSalesSn = afterSalesItemVOList.getJSONObject(j).getString("afterSalesSn");
                            String afterSalesReasonDesc = afterSalesItemVOList.getJSONObject(j).getString("afterSalesReasonDesc");
                            String buyerComment = afterSalesItemVOList.getJSONObject(j).getString("buyerComment");
                            Integer applyCertificateNum = afterSalesItemVOList.getJSONObject(j).getInteger("applyCertificateNum");
                            String img1 = null;
                            String img2 = null;
                            String img3 = null;
                            if (applyCertificateNum != null && applyCertificateNum > 0){
                                JSONObject imgJson = temuUsUtils.queryAdditionInfos(temuUsUtils.getValByProject(mesSys),parentOrderSn,parentAfterSalesSn,100,mesSys.getMallId(),mesSys.getProject());
                                if(imgJson.getString("success") == null || !imgJson.getString("success").equals("true") ) {
                                    continue;
                                }
                                JSONObject result = imgJson.getJSONObject("result");
                                if (result != null){
                                    JSONObject userApplyCertificateQueryResult = result.getJSONObject("userApplyCertificateQueryResult");
                                    if (userApplyCertificateQueryResult != null){
                                        JSONObject afterSalesItemCertificateList = userApplyCertificateQueryResult.getJSONArray("afterSalesItemCertificateList").getJSONObject(0);
                                        if (afterSalesItemCertificateList != null){
                                            JSONArray displayVideoAndImageList = afterSalesItemCertificateList.getJSONArray("displayVideoAndImageList");
                                            Integer num = 1;

                                            for (int img = 0; img < displayVideoAndImageList.size(); img++) {
                                                if (num > 3){
                                                    continue;
                                                }
                                                if (displayVideoAndImageList.getJSONObject(0).getString("type").equals("image")){
                                                    if (num == 1){
                                                        img1 = displayVideoAndImageList.getJSONObject(0).getString("url");
                                                    }
                                                    if (num == 2){
                                                        img2 = displayVideoAndImageList.getJSONObject(0).getString("url");
                                                    }
                                                    if (num == 3){
                                                        img3 = displayVideoAndImageList.getJSONObject(0).getString("url");
                                                    }
                                                    num = num + 1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            TemuRefund temuRefund = new TemuRefund();
                            temuRefund.setMallId(mallId);
                            temuRefund.setMallName(mallName);
                            temuRefund.setParentAfterSalesSn(parentAfterSalesSn);
                            temuRefund.setAfterSalesTypeDesc(afterSalesTypeDesc);
                            temuRefund.setAfterSalesTypeRemark(afterSalesTypeRemark);
                            temuRefund.setParentOrderSn(parentOrderSn);
                            temuRefund.setParentOrderShippingStatusDesc(parentOrderShippingStatusDesc);
                            temuRefund.setApplicantScene(applicantScene);
                            temuRefund.setBeginTime(beginTime);
                            temuRefund.setFinishTime(finishTime);
                            temuRefund.setGoodsSpec(goodsSpec);
                            temuRefund.setProductSkcId(productSkcId);
                            temuRefund.setProductSkuId(productSkuId);
                            temuRefund.setProductSpuId(productSpuId);
                            temuRefund.setAfterSalesSn(afterSalesSn);
                            temuRefund.setAfterSalesReasonDesc(afterSalesReasonDesc);
                            temuRefund.setBuyerComment(buyerComment);

                            temuRefund.setImg1(img1);
                            temuRefund.setImg2(img2);
                            temuRefund.setImg3(img3);
                            temuRefundService.insertTemuRefund(temuRefund);
                        }
                        comNum = comNum +1;

                    }
                    k++;
                }
                temuOperRecord.setStatus(1);
                temuOperRecord.setCompleteNum(comNum);
                temuOperRecord.setCompleteTime(new Date());
                temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);

            }
        }

    }
}
