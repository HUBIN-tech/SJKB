package com.ruoyi.web.controller.monitor;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.mes.*;
import com.ruoyi.common.core.domain.temu.*;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.web.temuUtils;
import com.ruoyi.common.utils.web.temuUsUtils;
import com.ruoyi.system.service.Temu.TemuReturnCostService;
import com.ruoyi.system.service.mes.MesSysService;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import com.ruoyi.system.service.mes.TemuOrderService;
import com.ruoyi.system.service.mes.TemuUsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;


/**
 * temu美国区域平台有关的接口
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/monitor/temuUs")
public class TemuUsController extends BaseController {

    @Autowired
    private MesSysService mesSysService;

    @Autowired
    private TemuUsService temuUsService;

    @Autowired
    private TemuKuaJingController temuKuaJingController;

    @Autowired
    private TemuOrderService temuOrderService;

    @Autowired
    private TemuOperRecordService temuOperRecordService;

    @Autowired
    private TemuReturnCostService temuReturnCostService;

    /**
     *  获取temu销售利润日报表
     * @param receiveVo
     * @return
     */
    @PreAuthorize("@ss.hasPermi('temu:finance:getTemuSaleDay')")
    @GetMapping("/getTemuSaleDay")
    public Map<String,Object> getTemuSaleDay(ReceiveVo receiveVo) {
        Map<String,Object> rmap = new HashMap<>();
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0){
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for(MesSys mesSys : list){
                //昨天开始时间结束时间
                long start_ts = DateUtils.getTimeStamp(1);
                long end_ts = DateUtils.getTimeStampEnd()-1;

                //前天开始时间结束时间
                long last_start_ts = DateUtils.getTimeStamp(2);
                long last_end_ts = start_ts-1; // 获取前天结束时间戳

                //广告数据
                JSONObject json = temuUtils.queryReports(mesSys.getUsVal(),start_ts,end_ts,0,0,0,-1,1,1,true,true,last_start_ts,last_end_ts);
                if(!json.getString("success").equals("true") ) {
                    continue;
                }
                JSONObject result = json.getJSONObject("result");
                JSONObject reportsSummary = result.getJSONObject("reports_summary");
                Long ad_spend_all = reportsSummary.getJSONObject("ad_spend_all").getLong("val");//总花费
                //全店数据
                json = temuUtils.queryReports(mesSys.getUsVal(),start_ts,end_ts,1,0,0,-1,2,1,true,true,last_start_ts,last_end_ts);
                if(!json.getString("success").equals("true") ) {
                    continue;
                }
                result = json.getJSONObject("result");
                reportsSummary = result.getJSONObject("reports_summary_whole");
                Long order_pay_amt_all = reportsSummary.getJSONObject("order_pay_amt_all").getLong("val");//销售额
                Long goods_num = reportsSummary.getJSONObject("goods_num").getLong("val");//件数
                List<Integer> fundTypeList = new ArrayList<Integer>();
                fundTypeList.add(100);
                json = temuUtils.pagedetailSearch(mesSys.getKjVal(),fundTypeList,start_ts,end_ts,1,20,mesSys.getMallId());
                if(!json.getString("success").equals("true") ) {
                    continue;
                }
                result = json.getJSONObject("result");
                BigDecimal amount = new BigDecimal("0.00");
                JSONArray resultList = result.getJSONArray("resultList");
                boolean thisWhile = false;
                for (int i = 0; i < resultList.size(); i++) {
                    String createTime = resultList.getJSONObject(i).getString("createTime");
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = null;
                    try {
                        date = sdf.parse(createTime);
                    } catch (ParseException e) {
                        throw new RuntimeException(e);
                    }
                    long timestamp = date.getTime();
                    if (start_ts <= timestamp && timestamp <= end_ts
                            && resultList.getJSONObject(i).getString("fundTypeDesc").equals("结算")
                            && resultList.getJSONObject(i).getString("batchId") != null) {
                        json = temuUtils.detailWindow(mesSys.getKjVal(),100,resultList.getJSONObject(i).getString("batchId"),createTime,mesSys.getMallId());
                        if(!json.getString("success").equals("true") ) {
                            thisWhile = true;
                            break;
                        }
                        result = json.getJSONObject("result");
                        JSONArray items = result.getJSONArray("items");
                        for (int j = 0; j < items.size(); j++) {
                            JSONObject item = items.getJSONObject(j);
                            if (item.getString("fundItemTypeName").contains("退款")){
                                BigDecimal thisAmount = new BigDecimal(item.getString("amount"));
                                amount = amount.add(thisAmount);
                            }
                        }
                    }
                }

                if (thisWhile == true){
                    continue;//获取数据失败 结束本次循环
                }
                TemuSaleProfit saleProfit = new TemuSaleProfit();
                saleProfit.setCreateDate(new Date(new Date().getTime()-24*60*60*1000));
                saleProfit.setMallId(mesSys.getMallId());
                TemuSaleProfit temuSaleProfit = temuUsService.getTemuSaleProfit(saleProfit);
                if (temuSaleProfit == null){
                    temuSaleProfit = new TemuSaleProfit();
                }
                temuSaleProfit.setAdSpendAll(BigDecimal.valueOf(ad_spend_all).divide(new BigDecimal(100),2,BigDecimal.ROUND_HALF_UP));
                temuSaleProfit.setOrderPayAmtAll(BigDecimal.valueOf(order_pay_amt_all).divide(new BigDecimal(100),2,BigDecimal.ROUND_HALF_UP));
                temuSaleProfit.setGoodsNum(goods_num);
                temuSaleProfit.setAmount(amount);
                temuSaleProfit.setCreateDate(new Date(new Date().getTime()-24*60*60*1000));
                temuSaleProfit.setMallId(mesSys.getMallId());
                temuSaleProfit.setMallName(mesSys.getMallName());
                temuSaleProfit.setStatus(0);
                temuUsService.saveOrUpdate(temuSaleProfit);
                temuKuaJingController.getAccount(mesSys);

            }


        }
        return rmap;
    }



    @Autowired
    private RedisCache redisCache;

    public void getTemuSales(MesSys mesSys,String beginTime,String endTime,String userName,Long userId){
        TemuOperRecord temuOperRecord = new TemuOperRecord();
        temuOperRecord.setCreateTime(new Date());
        temuOperRecord.setCreateBy(String.valueOf(userId));
        temuOperRecord.setStatus(0);
        temuOperRecord.setMallName(mesSys.getMallName());
        temuOperRecord.setTitle("获取"+beginTime+"-"+endTime+"的下单信息.");
//        LoginUser user = redisCache.getCacheObject(CacheConstants.LOGIN_TOKEN_KEY);


        int comNum = 0;
        try {
            List<TemuOrder> insert = new ArrayList<>();
            long start_ts = DateUtils.getTimeStampByDayString(beginTime)/1000;
            long end_ts = DateUtils.getTimeStampByDayEndString(endTime)/1000;
            List<Object> sellerNoteLabelList = new ArrayList<>();
            JSONObject json = temuUsUtils.recentOrderList(null,1,20,0,1,start_ts,end_ts,"UTC+8",sellerNoteLabelList,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),mesSys.getProject());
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
                json = temuUsUtils.recentOrderList(null,k,100,0,1,start_ts,end_ts,"UTC+8",sellerNoteLabelList,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),mesSys.getProject());
                if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                    return ;
                }
                JSONArray pageItems = json.getJSONObject("result").getJSONArray("pageItems");
                for (int i = 0; i < pageItems.size(); i++) {
                    JSONObject parentOrderMap = pageItems.getJSONObject(i).getJSONObject("parentOrderMap");
                    String parentOrderSn = parentOrderMap.getString("parentOrderSn");
                    Integer parentOrderStatus = parentOrderMap.getInteger("parentOrderStatus");

                    String parentOrderTimeStr = parentOrderMap.getString("parentOrderTimeStr");
                    String parentConfirmTimeStr = parentOrderMap.getString("parentConfirmTimeStr");
                    String parentOrderPendingEndTimeStr = parentOrderMap.getString("expectDeliveryEndTimeStr");
                    String expectShipLatestTimeStr = parentOrderMap.getString("expectShipLatestTimeStr");
                    String parentShippingTimeStr = parentOrderMap.getString("parentShippingTimeStr");
                    String expectDeliveryEndTimeStr = parentOrderMap.getString("expectDeliveryEndTimeStr");
                    String parentReceiptTimeStr = parentOrderMap.getString("parentReceiptTimeStr");



                    JSONArray orderList = pageItems.getJSONObject(i).getJSONArray("orderList");//子订单信息
                    for (int j = 0; j < orderList.size(); j++) {
                        JSONObject orders = orderList.getJSONObject(j);
                        String orderSn = orders.getString("orderSn");
                        String originalSpecName = orders.getString("originalSpecName");
//                        String target = "/ ";
//                        int lastIndex = originalSpecName.lastIndexOf(target);
//                        if (lastIndex != -1) { // 确保找到了目标字符
//                            originalSpecName = originalSpecName.substring(lastIndex + target.length());
//                        }

                        Integer orderStatus = orders.getInteger("orderStatus");
                        Integer orderNum = orders.getInteger("quantity");//数量
                        Integer cancelQuantity = orders.getInteger("cancelQuantity");//取消数量
                        orderNum = orderNum - cancelQuantity;
                        if (orderStatus == 3 && parentShippingTimeStr == null) {//订单已取消 还没有实际发货时间
                            orderNum = 0;//下单件数为0
                        }
                        String extCode = orders.getJSONArray("extCodeList").getString(0);
                        Integer num = 0;
                        String trackingNumber = null;//运单号
                        String packageSn = null;
                        String companyName = null;
                        String sendWarehouseName = null;
                        if (orders.getJSONArray("orderPackageInfoList") != null){
                            JSONObject orderPackageInfo = orders.getJSONArray("orderPackageInfoList").getJSONObject(0);
                            trackingNumber = orderPackageInfo.getString("trackingNumber");//运单号
                            packageSn = orderPackageInfo.getString("packageSn");
                            companyName = orderPackageInfo.getString("companyName");
                            sendWarehouseName = orderPackageInfo.getString("sendWarehouseName");
                        }
                        String parStatus = null;
                        String status = null;
                        if (parentOrderStatus == 1) {//平台处理中
                            parStatus = "平台处理中";
                        }else if(parentOrderStatus == 2) {//待发货
                            parStatus = "待发货";
                        }else if(parentOrderStatus == 4) {//已发货
                            parStatus = "已发货";
                        }else if(parentOrderStatus == 5) {//已签收
                            parStatus = "已签收";
                        }else if(parentOrderStatus == 3) {//已取消
                            parStatus = "已取消";
                        }
                        if (orderStatus == 1) {//平台处理中
                            status = "平台处理中";
                        }else if(orderStatus == 2) {//待发货
                            status = "待发货";
                        }else if(orderStatus == 4) {//已发货
                            status = "已发货";
                        }else if(orderStatus == 5) {//已签收
                            status = "已签收";
                        }else if(orderStatus == 3) {//已取消
                            status = "已取消";
                        }
                        String styleName = null;
                        TemuSkuCode temuSkuCode = temuOrderService.getExtCode(extCode);


                        JSONObject productInfo = orders.getJSONArray("productInfoList").getJSONObject(0);
                        String productSkuId = productInfo.getString("productSkuId");
                        String productSkcId = productInfo.getString("productSkcId");
                        String productSpuId = productInfo.getString("productSpuId");


                        TemuOrder temuOrder = new TemuOrder();
                        temuOrder.setOriginalSpecName(originalSpecName);
                        temuOrder.setMallId(mallId);
                        temuOrder.setMallName(mallName);
                        temuOrder.setParentOrderSn(parentOrderSn);
                        temuOrder.setOrderSn(orderSn);
                        temuOrder.setRealCost(temuSkuCode.getCost());//运营的价格
                        temuOrder.setProductSkuId(productSkuId);
                        temuOrder.setProductSkcId(productSkcId);
                        temuOrder.setProductSpuId(productSpuId);

                        temuOrder.setParentOrderStatus(parStatus);
                        temuOrder.setOrderStatus(status);
                        temuOrder.setOrderNum(orderNum);
                        temuOrder.setExtCode(extCode);
                        temuOrder.setTrackingNumber(trackingNumber);
                        temuOrder.setPackageSn(packageSn);
                        temuOrder.setCompanyName(companyName);
                        temuOrder.setSendWarehouseName(sendWarehouseName);
                        temuOrder.setParentOrderTimeStr(parentOrderTimeStr != null ? DateUtils.dateTime("yyyy-MM-dd HH:mm:ss",parentOrderTimeStr):null);
                        temuOrder.setParentConfirmTimeStr(parentConfirmTimeStr != null ?DateUtils.dateTime("yyyy-MM-dd HH:mm:ss",parentConfirmTimeStr):null);
                        temuOrder.setParentOrderPendingEndTimeStr(parentOrderPendingEndTimeStr != null ?DateUtils.dateTime("yyyy-MM-dd HH:mm:ss",parentOrderPendingEndTimeStr):null);
                        temuOrder.setExpectShipLatestTimeStr(expectShipLatestTimeStr != null ?DateUtils.dateTime("yyyy-MM-dd HH:mm:ss",expectShipLatestTimeStr):null);
                        temuOrder.setParentShippingTimeStr(parentShippingTimeStr != null ? DateUtils.dateTime("yyyy-MM-dd HH:mm:ss",parentShippingTimeStr):null);
                        temuOrder.setExpectDeliveryEndTimeStr(expectDeliveryEndTimeStr != null ? DateUtils.dateTime("yyyy-MM-dd HH:mm:ss",expectDeliveryEndTimeStr) : null);
                        temuOrder.setParentReceiptTimeStr(parentReceiptTimeStr != null ? DateUtils.dateTime("yyyy-MM-dd HH:mm:ss",parentReceiptTimeStr) : null);
                        temuOrder.setStyleName(styleName);

                        insert.add(temuOrder);
                        if (insert.size()>500){
                            temuOrderService.insertTemuOrders(insert);//批量新增
                            insert  = new ArrayList<>();
                        }
                    }
                    comNum = comNum + 1;
                }
                k++;
            }
            if (insert.size()>0){
                temuOrderService.insertTemuOrders(insert);//批量新增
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


    /**
     *  获取temu销售利润日报表
     * @param receiveVo
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temuUs:getTemuSaleMonth')")
    @GetMapping("/getTemuSaleMonth")
    public AjaxResult getTemuSaleMonth(ReceiveVo receiveVo, String beginTime, String endTime,Long userId, HttpServletRequest request) {
        Map<String,Object> rmap = new HashMap<>();
        String userName = getUsernameByCookie(request);
//        try {
            if(receiveVo.getIds()!=null && receiveVo.getIds().length>0){
                List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
                for(MesSys mesSys : list){
                    Thread thread = new Thread() {
                        @Override
                        public void run() {
                            try {
                                getTemuSales(mesSys,beginTime,endTime,userName,userId);
                            } catch (Exception e) {
                                System.out.println(mesSys.getSysName()+"异常");
                            }
                        }
                    };
                    thread.start();
                }
            }
            return success("执行成功！");
//        }catch (Exception e){
//            return error("系统异常！");
//        }
    }


    static int pageDetailSearchNum = 0;

    public JSONObject getPagedetailSearch(String kjVal,long start_ts,long end_ts,int page,int pageSize,BigInteger mallId){
        JSONObject ggJson = temuUtils.pagedetailSearch(kjVal,null,start_ts,end_ts,page,pageSize,mallId);
        if(ggJson.getString("success") == null || !ggJson.getString("success").equals("true")  ) {
            if(ggJson.getString("error_msg") != null && ggJson.getString("error_msg").contains("网络超时")){
                if (pageDetailSearchNum <= 6){//网络超时再请求一次
                    pageDetailSearchNum = pageDetailSearchNum +1;
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    getPagedetailSearch(kjVal,start_ts,end_ts,page,pageSize,mallId);
                }
                pageDetailSearchNum = 0;//重置请求次数
                return ggJson;
            }else {
                pageDetailSearchNum = 0;//重置请求次数
                return ggJson;
            }
        }
        pageDetailSearchNum = 0;//重置请求次数
        return ggJson;
    }


    /**
     *  获取temu销售广告费
     * @param receiveVo
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temuUs:getTemuAdvert')")
    @GetMapping("/getTemuAdvert")
    public AjaxResult getTemuAdvert(ReceiveVo receiveVo, String beginTime, String endTime,Long userId) {
            if(receiveVo.getIds()!=null && receiveVo.getIds().length>0){
                List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
                for(MesSys mesSys : list){
                    TemuOperRecord temuOperRecord = new TemuOperRecord();
                    temuOperRecord.setCreateTime(new Date());
                    temuOperRecord.setCreateBy(String.valueOf(userId));
                    temuOperRecord.setStatus(0);
                    temuOperRecord.setMallName(mesSys.getMallName());
                    temuOperRecord.setTitle("获取"+beginTime+"到"+endTime+"的广告费.");
                    try {
                        long start_ts = DateUtils.getTimeStampByDayString(beginTime);
                        long end_ts = DateUtils.getTimeStampByDayEndString(endTime);
                        //前天开始时间结束时间
                        long month = Long.parseLong("2678400000");
                        long last_start_ts = start_ts-month;
                        long last_end_ts = start_ts-1; // 获取前天结束时间戳
                        //广告数据
                        JSONObject json = temuUtils.queryReports(mesSys.getUsVal(),start_ts,end_ts,0,0,0,-1,1,1,true,true,last_start_ts,last_end_ts);
                        if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                            continue;
                        }

                        JSONObject result = json.getJSONObject("result");
                        JSONObject reportsSummary = result.getJSONObject("reports_summary");
                        Long ad_spend_all = reportsSummary.getJSONObject("ad_spend_all").getLong("val");//总花费
                        //全店数据
                        TemuOrder temuOrder = new TemuOrder();
                        temuOrder.setMallId(mesSys.getMallId());
                        Map<String,Object> dateMap = new HashMap<>();
                        dateMap.put("beginTime",beginTime);
                        dateMap.put("endTime",endTime);
                        temuOrder.setParams(dateMap);
                        BigDecimal amount = BigDecimal.valueOf(ad_spend_all/100);
                        List<TemuOrder> TemuOrderList = temuOrderService.getTemuOrderList01(temuOrder);
                        int listSize = TemuOrderList.size();
                        temuOperRecord.setDataNum(listSize);
                        temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);


                        if (listSize > 0){
                            BigDecimal avgPrice  = amount.divide(BigDecimal.valueOf(listSize), 2, RoundingMode.HALF_UP);
                            temuOrderService.updatePromotionPrice(beginTime,endTime,avgPrice,mesSys.getMallId());
                        }
                        temuOperRecord.setStatus(1);
                        temuOperRecord.setCompleteNum(listSize);
                        temuOperRecord.setCompleteTime(new Date());
                        temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                    }catch (Exception e){
                        temuOperRecord.setStatus(2);
                        temuOperRecord.setCompleteNum(0);
                        temuOperRecord.setCompleteTime(new Date());
                        temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                        return error("系统异常！");
                    }
                }
            }

            return success("执行成功！");

    }

    @Transactional
    public void getTrackingNumber(MesSys mesSys,String beginTime,String endTime,Long userId){
        TemuOperRecord temuOperRecord = new TemuOperRecord();
        temuOperRecord.setCreateTime(new Date());
        temuOperRecord.setCreateBy(String.valueOf(userId));
        temuOperRecord.setStatus(0);
        temuOperRecord.setMallName(mesSys.getMallName());
        temuOperRecord.setTitle("获取"+beginTime+"到"+endTime+"的实际运费.");
        int comNum = 0;
        try {
            TemuOrder temuOrder = new TemuOrder();
            temuOrder.setMallId(mesSys.getMallId());
            temuOrder.setCarriagePrice(new BigDecimal("11111"));
            Map<String,Object> dateMap = new HashMap<>();
            dateMap.put("beginTime",beginTime);
            dateMap.put("endTime",endTime);
            temuOrder.setParams(dateMap);
            int num = 0;
            List<TemuOrder> temuOrderList = temuOrderService.getTemuOrderListByCarr(temuOrder);
            int dataNum = 0;
            if (temuOrderList != null){
                dataNum = temuOrderList.size();
            }
            temuOperRecord.setDataNum(dataNum);
            temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
            for (TemuOrder temuOrder1 : temuOrderList) {
                num = num +1;
                if (num % 60 == 0) {
                    mesSys = mesSysService.getMesSys(mesSys.getId());
                }
                if (temuOrder1.getTrackingNumber() == null){
                    continue;
                }
                if (temuOrder1.getTrackingNumber().length()<=5){
                    continue;
                }
                Boolean carriageNum = false;
                List<Integer> reconciliationTypeList = new ArrayList<>();
                List<String> waybillSnList = new ArrayList<>();
                waybillSnList.add(temuOrder1.getTrackingNumber());
                JSONObject reconBillJson = temuUsUtils.reconBillList(reconciliationTypeList,2,waybillSnList,10,null,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),0,0,mesSys.getProject());
                if(reconBillJson.getString("success").equals("true") ) {
                    JSONArray sellerBillList = reconBillJson.getJSONObject("result").getJSONArray("overview");
                    if (sellerBillList != null && !sellerBillList.isEmpty()){
                        String amountYuan = sellerBillList.getJSONObject(0).getJSONObject("priceCurrencyFormat").getString("amountYuan");
                        temuOrderService.updateCarriagePrice(temuOrder1.getParentOrderSn(),new BigDecimal(amountYuan));
                        comNum = comNum +1;
                        continue;
                    }
                }

                if (!carriageNum && beginTime.contains("2025-0")){
                    long day = 2591999000L;
                    long deductTimeBegin = DateUtils.getTimeStampByDayString(beginTime);
                    long deductTimeEnd = deductTimeBegin+day;
                    reconBillJson = temuUsUtils.reconBillList(reconciliationTypeList,1,waybillSnList,10,null,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),deductTimeBegin,deductTimeEnd,mesSys.getProject());
                    if(reconBillJson.getString("success").equals("true") ) {
                        JSONArray sellerBillList = reconBillJson.getJSONObject("result").getJSONArray("overview");
                        if (sellerBillList != null && !sellerBillList.isEmpty()){
                            String amountYuan = sellerBillList.getJSONObject(0).getJSONObject("priceCurrencyFormat").getString("amountYuan");
                            temuOrderService.updateCarriagePrice(temuOrder1.getParentOrderSn(),new BigDecimal(amountYuan));
                            comNum = comNum +1;
                        }else{
                            deductTimeBegin = deductTimeEnd;
                            deductTimeEnd = deductTimeEnd+day;
                            reconBillJson = temuUsUtils.reconBillList(reconciliationTypeList,1,waybillSnList,10,null,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),deductTimeBegin,deductTimeEnd,mesSys.getProject());
                            if(reconBillJson.getString("success").equals("true") ) {
                                sellerBillList = reconBillJson.getJSONObject("result").getJSONArray("overview");
                                if (sellerBillList != null && !sellerBillList.isEmpty()){
                                    String amountYuan = sellerBillList.getJSONObject(0).getJSONObject("priceCurrencyFormat").getString("amountYuan");
                                    temuOrderService.updateCarriagePrice(temuOrder1.getParentOrderSn(),new BigDecimal(amountYuan));
                                    comNum = comNum + 1;
                                } else{
                                    deductTimeBegin = deductTimeEnd;
                                    deductTimeEnd = deductTimeEnd+day;
                                    reconBillJson = temuUsUtils.reconBillList(reconciliationTypeList,1,waybillSnList,10,null,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),deductTimeBegin,deductTimeEnd,mesSys.getProject());
                                    if(reconBillJson.getString("success").equals("true") ) {
                                        sellerBillList = reconBillJson.getJSONObject("result").getJSONArray("overview");
                                        if (sellerBillList != null && !sellerBillList.isEmpty()){
                                            String amountYuan = sellerBillList.getJSONObject(0).getJSONObject("priceCurrencyFormat").getString("amountYuan");
                                            temuOrderService.updateCarriagePrice(temuOrder1.getParentOrderSn(),new BigDecimal(amountYuan));
                                            comNum = comNum +1;
                                        }
                                    }
                                }
                            }

                        }
                    }
                    continue;
                }

                if (!carriageNum){
                    long deductTimeBegin = DateUtils.getTimeStamp(30);
                    long deductTimeEnd = DateUtils.getTimeStampEnd();
                    reconBillJson = temuUsUtils.reconBillList(reconciliationTypeList,1,waybillSnList,10,null,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),deductTimeBegin,deductTimeEnd,mesSys.getProject());
                    if(reconBillJson.getString("success").equals("true") ) {
                        JSONArray sellerBillList = reconBillJson.getJSONObject("result").getJSONArray("overview");
                        if (sellerBillList != null && !sellerBillList.isEmpty()){
                            String amountYuan = sellerBillList.getJSONObject(0).getJSONObject("priceCurrencyFormat").getString("amountYuan");
                            temuOrderService.updateCarriagePrice(temuOrder1.getParentOrderSn(),new BigDecimal(amountYuan));
                            comNum = comNum +1;
                        }else{
                            deductTimeBegin = DateUtils.getTimeStamp(60);
                            deductTimeEnd = DateUtils.getTimeStamp(30)-1;
                            reconBillJson = temuUsUtils.reconBillList(reconciliationTypeList,1,waybillSnList,10,null,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),deductTimeBegin,deductTimeEnd,mesSys.getProject());
                            if(reconBillJson.getString("success").equals("true") ) {
                                sellerBillList = reconBillJson.getJSONObject("result").getJSONArray("overview");
                                if (sellerBillList != null && !sellerBillList.isEmpty()){
                                    String amountYuan = sellerBillList.getJSONObject(0).getJSONObject("priceCurrencyFormat").getString("amountYuan");
                                    temuOrderService.updateCarriagePrice(temuOrder1.getParentOrderSn(),new BigDecimal(amountYuan));
                                    comNum = comNum + 1;
                                } else{
                                    deductTimeBegin = DateUtils.getTimeStamp(90);
                                    deductTimeEnd = DateUtils.getTimeStamp(60)-1;
                                    reconBillJson = temuUsUtils.reconBillList(reconciliationTypeList,1,waybillSnList,10,null,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),deductTimeBegin,deductTimeEnd,mesSys.getProject());
                                    if(reconBillJson.getString("success").equals("true") ) {
                                        sellerBillList = reconBillJson.getJSONObject("result").getJSONArray("overview");
                                        if (sellerBillList != null && !sellerBillList.isEmpty()){
                                            String amountYuan = sellerBillList.getJSONObject(0).getJSONObject("priceCurrencyFormat").getString("amountYuan");
                                            temuOrderService.updateCarriagePrice(temuOrder1.getParentOrderSn(),new BigDecimal(amountYuan));
                                            comNum = comNum +1;
                                        }
                                    }
                                }
                            }

                        }
                    }

                }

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

    /**
     *  获取temu实际运费
     * @param receiveVo
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temuUs:getTemuTrackingNumber')")
    @GetMapping("/getTemuTrackingNumber")
    public AjaxResult getTemuTrackingNumber(ReceiveVo receiveVo, String beginTime, String endTime,Long userId) {
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0){
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for(MesSys mesSys : list) {
                Thread thread = new Thread() {
                    @Override
                    public void run() {
                        try {
                            getTrackingNumber(mesSys,beginTime,endTime,userId);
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

    /**
     *  获取temu退货面单费
     * @param receiveVo
     * @return
     */
    @GetMapping("/getTemuReturnTracking")
    public AjaxResult getTemuReturnTracking(ReceiveVo receiveVo, String beginTime, String endTime,Long userId) {
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0){
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for(MesSys mesSys : list) {
                Thread thread = new Thread() {
                    @Override
                    public void run() {
                        try {
                            getReturnTracking(mesSys,beginTime,endTime,userId);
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

    public void getReturnTracking(MesSys mesSys,String beginTime,String endTime,Long userId){
        TemuOperRecord temuOperRecord = new TemuOperRecord();
        temuOperRecord.setCreateTime(new Date());
        temuOperRecord.setCreateBy(String.valueOf(userId));
        temuOperRecord.setStatus(0);
        temuOperRecord.setMallName(mesSys.getMallName());
        temuOperRecord.setTitle("获取"+beginTime+"到"+endTime+"的退货面单费");
        int comNum = 0;
        try {
            String scrollContextString = null;
            long deductTimeBegin = DateUtils.getTimeStampByDayString(beginTime);
            long deductTimeEnd = DateUtils.getTimeStampByDayEndString(endTime);
            Integer num = 0;
            JSONObject reconBillJson = temuUsUtils.centerBillList(deductTimeBegin,deductTimeEnd,200,scrollContextString,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),mesSys.getProject());
            if(reconBillJson.getString("success").equals("true") ) {
                Integer total =  reconBillJson.getJSONObject("result").getInteger("total");
                num = total;
                temuOperRecord.setDataNum(total);
                temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                JSONArray sellerBillList = reconBillJson.getJSONObject("result").getJSONArray("list");
                for (int i = 0; i < sellerBillList.size(); i++) {
                    TemuOrder temuOrder = new TemuOrder();
                    temuOrder.setParentOrderSn(sellerBillList.getJSONObject(i).getString("parentOrderSn"));
                    TemuOrder thisTemuOrder = temuOrderService.getTemuOrder(temuOrder);
                    if (thisTemuOrder != null && thisTemuOrder.getId() != null) {
                        TemuTargetAppeals temuTargetAppeals = new TemuTargetAppeals();
                        temuTargetAppeals.setParentOrderSn("退货面单费"+sellerBillList.getJSONObject(i).getString("parentOrderSn"));
                        temuTargetAppeals.setViolationType(sellerBillList.getJSONObject(i).getInteger("deductType"));
                        temuTargetAppeals.setViolationPrice(sellerBillList.getJSONObject(i).getBigDecimal("totalCharge"));
                        BigDecimal violationPrice = temuOrderService.saveOrUpdatetemuTargetAppeals(temuTargetAppeals);
                        thisTemuOrder.setReturnCarriagePrice(violationPrice);
                        temuOrderService.updateTemuOrder(thisTemuOrder);
                        comNum = comNum + 1;
                    }
                    String reconciliationId = sellerBillList.getJSONObject(i).getString("reconciliationId");
                    String wayBillSn = sellerBillList.getJSONObject(i).getString("wayBillSn");
                    String parentOrderSn = sellerBillList.getJSONObject(i).getString("parentOrderSn");
                    String deductTypeDesc = sellerBillList.getJSONObject(i).getString("deductTypeDesc");
                    String totalCharge = sellerBillList.getJSONObject(i).getString("totalCharge");
                    String sellerCurrency = sellerBillList.getJSONObject(i).getString("sellerCurrency");
                    TemuReturnCost temuReturnCost = new TemuReturnCost();
                    temuReturnCost.setMallId(mesSys.getMallId());
                    temuReturnCost.setMallName(mesSys.getMallName());
                    temuReturnCost.setParentOrderSn(parentOrderSn);
                    temuReturnCost.setDeductTypeDesc(deductTypeDesc);
                    temuReturnCost.setTotalCharge(totalCharge);
                    temuReturnCost.setSellerCurrency(sellerCurrency);
                    temuReturnCost.setReconciliationId(reconciliationId);
                    temuReturnCost.setWayBillSn(wayBillSn);
                    temuReturnCostService.insertTemuReturnCost(temuReturnCost);
                }
            }

            reconBillJson = temuUsUtils.sunquanCenterBillList(deductTimeBegin,deductTimeEnd,200,scrollContextString,temuUsUtils.getValByProject(mesSys),mesSys.getMallId(),mesSys.getProject());
            if(reconBillJson.getString("success").equals("true") ) {
                JSONArray sellerBillList = reconBillJson.getJSONObject("result").getJSONArray("list");
                Integer total =  reconBillJson.getJSONObject("result").getInteger("total");
                num = num + total;
                temuOperRecord.setDataNum(num);
                for (int i = 0; i < sellerBillList.size(); i++) {
                    TemuOrder temuOrder = new TemuOrder();
                    temuOrder.setParentOrderSn(sellerBillList.getJSONObject(i).getString("parentOrderSn"));
                    TemuOrder thisTemuOrder = temuOrderService.getTemuOrder(temuOrder);
                    if (thisTemuOrder != null && thisTemuOrder.getId() != null) {
                        TemuTargetAppeals temuTargetAppeals = new TemuTargetAppeals();
                        temuTargetAppeals.setParentOrderSn("退货面单费"+sellerBillList.getJSONObject(i).getString("parentOrderSn"));
                        temuTargetAppeals.setViolationType(sellerBillList.getJSONObject(i).getInteger("deductType"));
                        temuTargetAppeals.setViolationPrice(sellerBillList.getJSONObject(i).getBigDecimal("totalCharge"));
                        BigDecimal violationPrice = temuOrderService.saveOrUpdatetemuTargetAppeals(temuTargetAppeals);
                        thisTemuOrder.setReturnCarriagePrice(violationPrice);
                        temuOrderService.updateTemuOrder(thisTemuOrder);
                        comNum = comNum + 1;
                    }
                    String reconciliationId = sellerBillList.getJSONObject(i).getString("reconciliationId");
                    String wayBillSn = sellerBillList.getJSONObject(i).getString("wayBillSn");
                    String parentOrderSn = sellerBillList.getJSONObject(i).getString("parentOrderSn");
                    String deductTypeDesc = sellerBillList.getJSONObject(i).getString("deductTypeDesc");
                    String totalCharge = sellerBillList.getJSONObject(i).getString("totalCharge");
                    String sellerCurrency = sellerBillList.getJSONObject(i).getString("sellerCurrency");
                    TemuReturnCost temuReturnCost = new TemuReturnCost();
                    temuReturnCost.setMallId(mesSys.getMallId());
                    temuReturnCost.setMallName(mesSys.getMallName());
                    temuReturnCost.setParentOrderSn(parentOrderSn);
                    temuReturnCost.setDeductTypeDesc(deductTypeDesc);
                    temuReturnCost.setTotalCharge(totalCharge);
                    temuReturnCost.setSellerCurrency(sellerCurrency);
                    temuReturnCost.setReconciliationId(reconciliationId);
                    temuReturnCost.setWayBillSn(wayBillSn);
                    temuReturnCostService.insertTemuReturnCost(temuReturnCost);
                }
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


    /**
     *  获取temu违规订单信息
     * @param receiveVo
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temuUs:getTemuViolation')")
    @GetMapping("/getTemuViolation")
    public AjaxResult getTemuViolation(ReceiveVo receiveVo, String beginTime, String endTime,Long userId) {
            if(receiveVo.getIds()!=null && receiveVo.getIds().length>0){
                List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
                for(MesSys mesSys : list){
                    TemuOperRecord temuOperRecord = new TemuOperRecord();
                    temuOperRecord.setCreateTime(new Date());
                    temuOperRecord.setCreateBy(String.valueOf(userId));
                    temuOperRecord.setStatus(0);
                    temuOperRecord.setMallName(mesSys.getMallName());
                    temuOperRecord.setTitle("获取"+beginTime+"到"+endTime+"的违规信息.");
                    try {
                        long start_ts = DateUtils.getTimeStampByDayString(beginTime);
                        long end_ts = DateUtils.getTimeStampByDayEndString(endTime);
                        Integer targetType = 1;
                        int pageNo = 1;
                        int pageSize = 100;
                        List<Integer> appealProgressList = new ArrayList<>();
                        appealProgressList.add(3);
                        appealProgressList.add(4);

                        mesSys = mesSysService.getMesSys(mesSys.getId());
                        //违规列表
                        JSONObject json = temuUsUtils.queryMallAppeals(temuUsUtils.getValByProject(mesSys),start_ts,end_ts,targetType,pageNo,pageSize,appealProgressList,mesSys.getMallId(),mesSys.getProject());
                        if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                            continue;
                        }

                        Integer total =  json.getJSONObject("result").getInteger("total");
                        temuOperRecord.setDataNum(total);
                        temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                        int k = 1;
                        while (k * 100 <= total+100) {
                            json = temuUsUtils.queryMallAppeals(temuUsUtils.getValByProject(mesSys),start_ts,end_ts,targetType,k,100,appealProgressList,mesSys.getMallId(),mesSys.getProject());
                            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                                continue;
                            }
                            if (!json.getJSONObject("result").containsKey("pageData")){
                                continue;
                            }
                            JSONArray pageData = json.getJSONObject("result").getJSONArray("pageData");
                            if (pageData != null){
                                for (int i = 0; i < pageData.size(); i++) {
                                    BigInteger violationAppealSn = pageData.getJSONObject(i).getBigInteger("violationAppealSn");
                                    Integer violationType = pageData.getJSONObject(i).getInteger("violationType");
//                                    if (violationType.equals(15)){
//                                        continue;
//                                    }
                                    JSONObject targetAppealsJson = temuUsUtils.querySubTargetAppeals(temuUsUtils.getValByProject(mesSys),violationAppealSn,violationType,mesSys.getMallId(),mesSys.getProject());
                                    if(targetAppealsJson.getString("success") == null || !targetAppealsJson.getString("success").equals("true") ) {
                                        continue;
                                    }
                                    if (!targetAppealsJson.getJSONObject("result").containsKey("subTargetList")){
                                        continue;
                                    }
                                    JSONArray subTargetList = targetAppealsJson.getJSONObject("result").getJSONArray("subTargetList");
                                    if (subTargetList == null){
                                        continue;
                                    }
                                    for (int z = 0; z < subTargetList.size(); z++) {
                                        JSONObject subTarget = subTargetList.getJSONObject(z);
                                        if (!subTarget.containsKey("targetId")){
                                            continue;
                                        }
                                        String targetId = subTarget.getString("targetId");
                                        if (targetId == null){
                                            continue;
                                        }
                                        int sub = targetId.lastIndexOf("|");
                                        if (sub != -1) {
                                            targetId = targetId.substring(0, sub);
                                        }
                                        if (!subTarget.containsKey("targetAttribute")){
                                            continue;
                                        }
                                        JSONObject targetAttribute = subTarget.getJSONObject("targetAttribute");
                                        if (!targetAttribute.containsKey("amount")){
                                            continue;
                                        }
                                        String amount = subTarget.getJSONObject("targetAttribute").getString("amount");
                                        if (amount == null || !amount.contains(".")){
                                            amount = "0.00";
                                        }
                                        int index = amount.indexOf(".");
                                        amount = amount.substring(0, index);
                                        BigDecimal violationPrice = new BigDecimal(amount);

                                        String appealReason = subTarget.getString("appealReason");
                                        Integer appealStage = subTarget.getInteger("appealStage");
                                        String isAppeal = subTarget.getString("isAppeal");
                                        if (isAppeal == null){
                                            isAppeal = "超时关闭申诉";
                                        }
                                        if (isAppeal.equals("true")){
                                            isAppeal = "申诉";
                                        }
                                        if (isAppeal.equals("false")){
                                            isAppeal = "未申诉";
                                        }

                                        TemuTargetAppeals temuTargetAppeals = new TemuTargetAppeals();
                                        temuTargetAppeals.setParentOrderSn(targetId);
                                        temuTargetAppeals.setViolationType(violationType);
                                        temuTargetAppeals.setViolationPrice(violationPrice);
                                        temuTargetAppeals.setAppealReason(appealReason);
                                        temuTargetAppeals.setAppealStage(appealStage);
                                        temuTargetAppeals.setIsAppeal(isAppeal);
                                        temuTargetAppeals.setMallId(mesSys.getMallId());
                                        temuTargetAppeals.setMallName(mesSys.getMallName());

                                        violationPrice = temuOrderService.saveOrUpdatetemuTargetAppeals(temuTargetAppeals);

                                        temuOrderService.updateViolationPrice(targetId,violationPrice);
                                    }
                                }
                            }
                            k++;
                        }
                        temuOperRecord.setStatus(1);
                        temuOperRecord.setCompleteNum(total);
                        temuOperRecord.setCompleteTime(new Date());
                        temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                    }catch (Exception e){
                        temuOperRecord.setStatus(2);
                        temuOperRecord.setCompleteNum(0);
                        temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                        return error("系统异常！");
                    }

                }
            }
            return success("执行成功！");

    }










}
