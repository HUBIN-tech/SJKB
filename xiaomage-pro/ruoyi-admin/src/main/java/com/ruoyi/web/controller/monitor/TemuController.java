package com.ruoyi.web.controller.monitor;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.mes.*;
import com.ruoyi.common.core.domain.temu.*;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.web.temuUtils;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.Temu.TemuSkuAvgSaleService;
import com.ruoyi.system.service.mes.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * temu平台有关的接口
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/monitor/temu")
public class TemuController extends BaseController {

    @Autowired
    private MesSysService mesSysService;

    @Autowired
    private TemuService temuService;

    @Autowired
    private TemuSpuPushNumService temuSpuPushNumService;

    @Autowired
    private TemuOperRecordService temuOperRecordService;

    @Autowired
    private ISysDeptService sysDeptService;

    @Autowired
    private TemuOrderService temuOrderService;

    @Autowired
    private TemuSkuAvgSaleService temuSkuAvgSaleService;
    /**
     *  获取temu销售数据
     * @param receiveVo
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temu:addTemuList')")
    @GetMapping("/addTemuList")
    public Map<String,Object> addTemuList(ReceiveVo receiveVo,Long userId,HttpServletRequest request) {
        Map<String,Object> rmap = new HashMap<>();
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0){
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for(MesSys mesSys : list){
                TemuOperRecord temuOperRecord = new TemuOperRecord();
                temuOperRecord.setCreateTime(new Date());
                temuOperRecord.setCreateBy(String.valueOf(userId));
                temuOperRecord.setStatus(0);
                temuOperRecord.setMallName(mesSys.getMallName());
                temuOperRecord.setTitle("获取temu全托的销售数据.");

                JSONObject json = temuUtils.listWarehouse(mesSys.getVal(),30,mesSys.getMallId(),1,10);
                if(!json.getString("success").equals("true") ) {
                    rmap.put("code", -1);
                    rmap.put("msg", "取获失败，请重新登录或找管理员！");
                    return rmap;
                }
                Integer status = temuService.updateStatus(1,mesSys.getMallId(),2);
                Integer total =  json.getJSONObject("result").getInteger("total");
                temuOperRecord.setDataNum(total);
                temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                int k = 1;
                while (k * 20 < total+20) {
                    json = temuUtils.listWarehouse(mesSys.getVal(),30,mesSys.getMallId(),k,20);
                    if(!json.getString("success").equals("true") ) {
                        rmap.put("code", -1);
                        rmap.put("msg", "取获失败，请重新登录或找管理员！");
                        return rmap;
                    }
                    JSONObject result = json.getJSONObject("result");
                    JSONArray subOrderList = result.getJSONArray("subOrderList");
                    for (int i = 0; i < subOrderList.size(); i++) {
                        JSONObject subOrder = subOrderList.getJSONObject(i);
                        String productSkcId = subOrder.getString("productSkcId");//SKC
                        String productId = subOrder.getString("productId");//SPU
                        String skcExtCode = subOrder.getString("skcExtCode");//SKC货号

                        TemuSale temu = temuService.getTemuBySkc(productSkcId,mesSys.getMallId());
                        if (temu == null ){
                            temu = new TemuSale();
                        }
                        temu.setMallId(mesSys.getMallId());
                        temu.setMallName(mesSys.getMallName());
                        temu.setUpdateDate(DateUtils.getTime());
                        temu.setStatus(2);
                        temu.setProductId(productId);
                        temu.setProductSkcId(productSkcId);
                        temu.setSkcExtCode(skcExtCode);
                        if (temu.getId()!=null){
                            temuService.updateTemuSaleById(temu);
                        }else {
                            temuService.saveTemuSale(temu);
                            temu = temuService.getTemuBySkc(productSkcId,mesSys.getMallId());
                        }
                        Long id = temu.getId();
                        JSONArray skuQuantityDetailList = subOrder.getJSONArray("skuQuantityDetailList");
                        for (int j = 0; j < skuQuantityDetailList.size(); j++) {
                            JSONObject skuQuantityDetail = skuQuantityDetailList.getJSONObject(j);
                            String className = skuQuantityDetail.getString("className");//颜色 + 尺码  黑色-XS
                            String productSkuId = skuQuantityDetail.getString("productSkuId");//尺码颜色的 SKU ID
                            String skuExtCode = skuQuantityDetail.getString("skuExtCode");//尺码颜色的SKU货号
                            Integer todaySaleVolume = skuQuantityDetail.getInteger("todaySaleVolume");//今日销售数据
                            Integer lastSevenDaysSaleVolume = skuQuantityDetail.getInteger("lastSevenDaysSaleVolume");//近7天销售数据
                            Integer lastThirtyDaysSaleVolume = skuQuantityDetail.getInteger("lastThirtyDaysSaleVolume");//近30天销售数据
                            Integer waitDeliveryInventoryNum = skuQuantityDetail.getJSONObject("inventoryNumInfo").getInteger("waitDeliveryInventoryNum");//已创建备货单待发货库存
                            Integer warehouseInventoryNum = skuQuantityDetail.getJSONObject("inventoryNumInfo").getInteger("warehouseInventoryNum");//仓内可用库存
                            Integer waitReceiveNum = skuQuantityDetail.getJSONObject("inventoryNumInfo").getInteger("waitReceiveNum");//已发货库存


                            TemuSaleDetail temuSaleDetail = temuService.getTemuSaleDetailByClassName(id,className);
                            if (temuSaleDetail == null ){
                                temuSaleDetail = new TemuSaleDetail();
                            }
                            temuSaleDetail.setTemuSaleId(id);
                            temuSaleDetail.setClassName(className);
                            temuSaleDetail.setProductSkuId(productSkuId);
                            temuSaleDetail.setSkuExtCode(skuExtCode);
                            temuSaleDetail.setTodaySaleVolume(todaySaleVolume);
                            temuSaleDetail.setLastSevenDaysSaleVolume(lastSevenDaysSaleVolume);
                            temuSaleDetail.setWaitDeliveryInventoryNum(waitDeliveryInventoryNum);
                            temuSaleDetail.setWarehouseInventoryNum(warehouseInventoryNum);
                            temuSaleDetail.setWaitReceiveNum(waitReceiveNum);
                            temuSaleDetail.setLastThirtyDaysSaleVolume(lastThirtyDaysSaleVolume);
                            temuService.saveOrUpdateTemuSaleDetail(temuSaleDetail);
                        }
                    }
                    k++;
                }
                status = temuService.updateStatus(0,mesSys.getMallId(),1);
                temuOperRecord.setStatus(1);
                temuOperRecord.setCompleteNum(total);
                temuOperRecord.setCompleteTime(new Date());
                temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
            }
        }
        Map<String,Object> returnMap =new HashMap<>();
        return returnMap;
    }

    /**
     * 这个给运营拉图片的 一次性逻辑 后边可以删除
     * @param urlString
     * @param savePath
     * @param filename
     * @throws IOException
     */
    public static void download(String urlString, String savePath, String filename) throws IOException {
        // 构造URL
        URL url = new URL(urlString);
        // 打开连接
        URLConnection con = url.openConnection();
        //设置请求超时为20s
        con.setConnectTimeout(20 * 1000);
        //文件路径不存在 则创建
        File sf = new File(savePath);
        if (!sf.exists()) {
            sf.mkdirs();
        }
        File sdf = new File(filename);
        if (sdf.exists()) {
            filename = filename+"-1";
            sdf = new File(filename);
            if (sdf.exists()) {
                filename = filename+"-2";
                sdf = new File(filename);
                if (sdf.exists()) {
                    filename = filename+"-3";
                    sdf = new File(filename);
                    if (sdf.exists()) {
                        filename = filename+"-4";
                        sdf = new File(filename);
                        if (sdf.exists()) {
                            filename = filename+"-5";
                            sdf = new File(filename);
                            if (sdf.exists()) {
                                filename = filename+"-6";
                                if (sdf.exists()) {
                                    filename = filename+"-7";
                                    if (sdf.exists()) {
                                        filename = filename+"-8";
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        //jdk 1.7 新特性自动关闭
        try (InputStream in = con.getInputStream();
             OutputStream out = new FileOutputStream(sf.getPath() + "\\" + filename)) {
            //创建缓冲区
            byte[] buff = new byte[1024];
            int n;
            // 开始读取
            while ((n = in.read(buff)) >= 0) {
                out.write(buff, 0, n);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    }



    /**
     *  店铺广告数据
     * @param receiveVo
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temu:getTemuAdvert')")
    @GetMapping("/getTemuAdvert")
    public void getTemuAdvert(ReceiveVo receiveVo, String beginTime, String endTime,Long userId, HttpServletRequest request) {
        Map<String,Object> returnMap =new HashMap<>();
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0) {
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for (MesSys mesSys : list) {
                TemuOperRecord temuOperRecord = new TemuOperRecord();
                temuOperRecord.setCreateTime(new Date());
                temuOperRecord.setCreateBy(String.valueOf(userId));
                temuOperRecord.setStatus(1);
                temuOperRecord.setMallName(mesSys.getMallName());
                temuOperRecord.setTitle("获取" + beginTime + "-" + endTime + "区间的店铺广告数据.");
                temuOperRecord.setStatus(1);
                temuOperRecord.setCompleteNum(1);
                temuOperRecord.setCompleteTime(new Date());
                temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);

                TemuSpuPushNum temuSpuPushNum = temuSpuPushNumService.getTemuSpuPushNum(mesSys.getMallId(),beginTime);
                if (temuSpuPushNum == null || temuSpuPushNum.getId() == null){
                    return;
                }
                String yesDate = getYesDate(beginTime);
                String transactionCostIncrRate = null;
                BigDecimal yesTransactionCost = new BigDecimal("0.00");
                TemuSpuPushNum yestemuSpuPushNum = temuSpuPushNumService.getTemuSpuPushNum(mesSys.getMallId(),yesDate);
                if (yestemuSpuPushNum == null || yestemuSpuPushNum.getId() == null){
                    transactionCostIncrRate = "0.00%";
                }else {
                    if (yestemuSpuPushNum.getTransactionCost() != null){
                        yesTransactionCost = yestemuSpuPushNum.getTransactionCost();
                    }
                }

                long start_ts = DateUtils.getTimeStampByDayString(beginTime);
                long end_ts = DateUtils.getTimeStampByDayEndString(endTime);
                //减去一天的时间戳
                long month = Long.parseLong("86400000");
                long last_start_ts = start_ts-month;
                long last_end_ts = start_ts-1; //获取前天结束时间戳
                //广告数据
                JSONObject json = temuUtils.queryReports1(mesSys.getUsVal(),start_ts,end_ts,0,0,0,-1,1,1,true,true,last_start_ts,last_end_ts);
                if(!json.getString("success").equals("true") ) {
                    continue;
                }

                JSONObject result = json.getJSONObject("result");
                JSONObject reportsSummary = result.getJSONObject("reports_summary_whole");
                if (reportsSummary == null ||  reportsSummary.getJSONObject("ad_spend_all").getLong("val") == null){
                    reportsSummary = result.getJSONObject("reports_summary");
                }
                Long ad_spend_all = reportsSummary.getJSONObject("ad_spend_all") == null?0: reportsSummary.getJSONObject("ad_spend_all").getLong("val");//总花费
                Long order_pay_amt_all = reportsSummary.getJSONObject("order_pay_amt_all") == null?0:reportsSummary.getJSONObject("order_pay_amt_all").getLong("val");//销售额
                String adSpendIncrRate = reportsSummary.getJSONObject("ad_spend_all") == null?"0.00%":reportsSummary.getJSONObject("ad_spend_all").getString("incr_rate");//总花费--环比
                String orderPayIncrRate = reportsSummary.getJSONObject("order_pay_amt_all") == null?"0.00%":reportsSummary.getJSONObject("order_pay_amt_all").getString("incr_rate");//销售额--环比
//                String transactionCostIncrCate = reportsSummary.getJSONObject("transaction_cost").getString("incr_rate");//每笔成交花费--环比

                Integer goods_num = reportsSummary.getJSONObject("goods_num") == null?0:reportsSummary.getJSONObject("goods_num").getInteger("val");//件数
                Integer clk_cnt_all = reportsSummary.getJSONObject("clk_cnt_all") == null?0:reportsSummary.getJSONObject("clk_cnt_all").getInteger("val");//点击
                Integer impr_cnt_all = reportsSummary.getJSONObject("impr_cnt_all") == null?0:reportsSummary.getJSONObject("impr_cnt_all").getInteger("val");//曝光
                BigDecimal amount = BigDecimal.valueOf(ad_spend_all).divide(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP);
                BigDecimal payAmountl = BigDecimal.valueOf(order_pay_amt_all).divide(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP);
                temuSpuPushNum.setAdSpend(amount);
                temuSpuPushNum.setOrderPayAmtAll(payAmountl);
                temuSpuPushNum.setGoodsNum(goods_num);
                temuSpuPushNum.setClkCntAll(clk_cnt_all);
                temuSpuPushNum.setImprCntAll(impr_cnt_all);

                temuSpuPushNum.setAdSpendIncrRate(adSpendIncrRate);
                temuSpuPushNum.setOrderPayIncrRate(orderPayIncrRate);

                //广告数据
                json = temuUtils.queryReports1(mesSys.getUsVal(),start_ts,end_ts,1,0,0,-1,2,1,true,true,last_start_ts,last_end_ts);
                if(!json.getString("success").equals("true") ) {
                    continue;
                }
                result = json.getJSONObject("result");
                reportsSummary = result.getJSONObject("reports_summary_whole");
                if (reportsSummary == null ||  reportsSummary.getJSONObject("ad_spend_all").getLong("val") == null){
                    reportsSummary = result.getJSONObject("reports_summary");
                    Long all_order_pay_amt_all = reportsSummary.getJSONObject("total_order_pay_amt") == null?0:reportsSummary.getJSONObject("total_order_pay_amt").getLong("val");//全店销售额
                    String allOrderPayIncrRate = reportsSummary.getJSONObject("total_order_pay_amt") == null?"0.00%":reportsSummary.getJSONObject("total_order_pay_amt").getString("incr_rate");//全店销售额--环比
                    Integer all_goods_num = reportsSummary.getJSONObject("total_goods_num") == null?0:reportsSummary.getJSONObject("total_goods_num").getInteger("val");//件数
                    Integer all_clk_cnt_all = reportsSummary.getJSONObject("total_clk_cnt") == null?0:reportsSummary.getJSONObject("total_clk_cnt").getInteger("val");//点击
                    Integer all_impr_cnt_all = reportsSummary.getJSONObject("total_impr_cnt") == null?0:reportsSummary.getJSONObject("total_impr_cnt").getInteger("val");//曝光
                    BigDecimal AllPayAmountl = BigDecimal.valueOf(all_order_pay_amt_all).divide(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP);
                    BigDecimal transactionCost = new BigDecimal(0.00);
                    if (amount.compareTo(BigDecimal.ZERO) > 0 && all_goods_num >0) {
                        transactionCost = amount.divide(new BigDecimal(all_goods_num),2, RoundingMode.HALF_UP);
                    }
                    BigDecimal orderNumPrice = new BigDecimal(0.00);
                    if (AllPayAmountl.compareTo(BigDecimal.ZERO) > 0 && all_goods_num >0) {
                        orderNumPrice = AllPayAmountl.divide(new BigDecimal(all_goods_num),2, RoundingMode.HALF_UP);
                    }
                    if (yesTransactionCost.compareTo(BigDecimal.ZERO) > 0 && transactionCost.compareTo(BigDecimal.ZERO) > 0) {
                        BigDecimal difference = transactionCost.subtract(yesTransactionCost);
                        BigDecimal percentageChange = (difference.divide(yesTransactionCost, 4, BigDecimal.ROUND_HALF_UP)).multiply(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP);
                        transactionCostIncrRate = percentageChange + "%";
                        temuSpuPushNum.setTransactionCostIncrRate(transactionCostIncrRate);
                    }
                    temuSpuPushNum.setOrderNumPrice(orderNumPrice);
                    temuSpuPushNum.setTransactionCost(transactionCost);
                    temuSpuPushNum.setAllOrderPayAmtAll(AllPayAmountl);
                    temuSpuPushNum.setAllOrderPayIncrRate(allOrderPayIncrRate);
                    temuSpuPushNum.setAllGoodsNum(all_goods_num);
                    temuSpuPushNum.setAllClkCntAll(all_clk_cnt_all);
                    temuSpuPushNum.setAllImprCntAll(all_impr_cnt_all);
                    temuSpuPushNumService.updateTemuSpuPushNum(temuSpuPushNum);
                }else{
                    Long all_order_pay_amt_all = reportsSummary.getJSONObject("order_pay_amt_all") == null?0:reportsSummary.getJSONObject("order_pay_amt_all").getLong("val");//全店销售额
                    String allOrderPayIncrRate = reportsSummary.getJSONObject("order_pay_amt_all") == null?"0.00%":reportsSummary.getJSONObject("order_pay_amt_all").getString("incr_rate");//全店销售额--环比
                    Integer all_goods_num = reportsSummary.getJSONObject("goods_num") == null?0:reportsSummary.getJSONObject("goods_num").getInteger("val");//件数
                    Integer all_clk_cnt_all = reportsSummary.getJSONObject("clk_cnt_all") == null?0:reportsSummary.getJSONObject("clk_cnt_all").getInteger("val");//点击
                    Integer all_impr_cnt_all = reportsSummary.getJSONObject("impr_cnt_all") == null?0:reportsSummary.getJSONObject("impr_cnt_all").getInteger("val");//曝光
                    BigDecimal AllPayAmountl = BigDecimal.valueOf(all_order_pay_amt_all).divide(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP);
                    BigDecimal transactionCost = new BigDecimal(0.00);
                    if (amount.compareTo(BigDecimal.ZERO) > 0 && all_goods_num >0) {
                        transactionCost = amount.divide(new BigDecimal(all_goods_num),2, RoundingMode.HALF_UP);
                    }
                    BigDecimal orderNumPrice = new BigDecimal(0.00);
                    if (AllPayAmountl.compareTo(BigDecimal.ZERO) > 0 && all_goods_num >0) {
                        orderNumPrice = AllPayAmountl.divide(new BigDecimal(all_goods_num),2, RoundingMode.HALF_UP);
                    }
                    if (yesTransactionCost.compareTo(BigDecimal.ZERO) > 0 && transactionCost.compareTo(BigDecimal.ZERO) > 0) {
                        BigDecimal difference = transactionCost.subtract(yesTransactionCost);
                        BigDecimal percentageChange = (difference.divide(yesTransactionCost, 4, BigDecimal.ROUND_HALF_UP)).multiply(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP);
                        transactionCostIncrRate = percentageChange + "%";
                        temuSpuPushNum.setTransactionCostIncrRate(transactionCostIncrRate);
                    }
                    temuSpuPushNum.setOrderNumPrice(orderNumPrice);
                    temuSpuPushNum.setTransactionCost(transactionCost);
                    temuSpuPushNum.setAllOrderPayAmtAll(AllPayAmountl);
                    temuSpuPushNum.setAllOrderPayIncrRate(allOrderPayIncrRate);
                    temuSpuPushNum.setAllGoodsNum(all_goods_num);
                    temuSpuPushNum.setAllClkCntAll(all_clk_cnt_all);
                    temuSpuPushNum.setAllImprCntAll(all_impr_cnt_all);
                    temuSpuPushNumService.updateTemuSpuPushNum(temuSpuPushNum);
                }


                Thread thread = new Thread() {
                    @Override
                    public void run() {
                        getOrderSale(beginTime,endTime,mesSys);
                    }
                };
                thread.start();
            }
        }
    }
    public void getOrderSale(String beginTime,String endTime,MesSys mesSys){
        try {
            List<TemuOrder> temuOrders = temuOrderService.getTemuSpuId(beginTime,endTime,mesSys);
            long start_ts = DateUtils.getTimeStampByDayString(beginTime);
            long end_ts = DateUtils.getTimeStampByDayEndString(endTime);
            for (TemuOrder temuOrder : temuOrders) {
                System.out.println(temuOrder.getProductSpuId());
                JSONObject json = temuUtils.getAdsReport(mesSys.getUsVal(),temuOrder.getProductSpuId(),start_ts,end_ts);
                if(!json.getString("success").equals("true") ) {
                    Thread.sleep(500);
                    json = temuUtils.getAdsReport(mesSys.getUsVal(),temuOrder.getProductSpuId(),start_ts,end_ts);//重试一次
                    if(!json.getString("success").equals("true") ) {
                        continue;
                    }
                }
                JSONObject result = json.getJSONObject("result");
                JSONObject summary = result.getJSONObject("reports_summary");
                if (summary == null || summary.equals("")){
                    continue;
                }
                long order_pay_amt = summary.getJSONObject("order_pay_amt_all").getLong("val");
                Integer goods_num = summary.getJSONObject("goods_num").getInteger("val");
                BigDecimal orderNumPrice = new BigDecimal(order_pay_amt).divide(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP);
                BigDecimal avgSale = orderNumPrice.divide(new BigDecimal(goods_num),2, BigDecimal.ROUND_HALF_UP);
                String skuCode = temuOrder.getExtCode();
                String spuId = temuOrder.getProductSpuId();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                TemuSkuAvgSale temuSkuAvgSale = new TemuSkuAvgSale();
                temuSkuAvgSale.setSkuCode(skuCode);
                temuSkuAvgSale.setSpuId(spuId);
                temuSkuAvgSale.setAvgSale(avgSale);
                temuSkuAvgSale.setAddDate(sdf.parse(beginTime));
                temuSkuAvgSale.setMallId(mesSys.getMallId());
                temuSkuAvgSale.setNum(goods_num);
                temuSkuAvgSale.setMallName(mesSys.getMallName());
                temuSkuAvgSaleService.insertTemuSkuAvgSale(temuSkuAvgSale);
            }
        } catch (Exception e) {
            return ;
        }
    }

    private String getYesDate(String beginTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = sdf.parse(beginTime);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(Calendar.DATE, -1); // 减去一天
            date = calendar.getTime();
            return sdf.format(date);
        } catch (Exception e) {
            return beginTime;
        }
    }

    /**
     *  上新生命周期
     * @param receiveVo
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temu:searchForSemiSupplier')")
    @GetMapping("/searchForSemiSupplier")
    public AjaxResult searchForSemiSupplier(ReceiveVo receiveVo, String beginTime, String endTime,Long userId, HttpServletRequest request) {
        Map<String,Object> returnMap =new HashMap<>();
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0) {
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for (MesSys mesSys : list) {
                TemuOperRecord temuOperRecord = new TemuOperRecord();
                temuOperRecord.setCreateTime(new Date());
                temuOperRecord.setCreateBy(String.valueOf(userId));
                temuOperRecord.setStatus(1);
                temuOperRecord.setMallName(mesSys.getMallName());
                temuOperRecord.setTitle("获取"+beginTime+"-"+endTime+"区间的上新生命周期数据.");

                long timeBegin = DateUtils.getTimeStampByDayString(beginTime);
                long timeEnd = DateUtils.getTimeStampByDayEndString(endTime);
                JSONObject json = temuUtils.searchForSemiSupplier(mesSys.getVal(), 1, mesSys.getMallId(), 1, 10,timeBegin,timeEnd);
                if (json.getString("success") == null || !json.getString("success").equals("true")) {
                    return error(mesSys.getMallName()+"执行异常！");
                }
                Integer total =  json.getJSONObject("result").getInteger("total");
                json = temuUtils.searchForSemiSupplier(mesSys.getVal(), 6, mesSys.getMallId(), 1, 10,timeBegin,timeEnd);
                if (json.getString("success") == null || !json.getString("success").equals("true")) {
                    return error(mesSys.getMallName()+"执行异常！");
                }
                int zhanDian =  0;
                JSONArray productSkcStatusAggregation = json.getJSONObject("result").getJSONArray("productSkcStatusAggregation");
                for (int i = 0; i < productSkcStatusAggregation.size(); i++) {
                    if(productSkcStatusAggregation.getJSONObject(i).getInteger("selectStatus").equals(12)){
                        zhanDian = productSkcStatusAggregation.getJSONObject(i).getInteger("count");
                    }
                }
                TemuSpuPushNum temuSpuPushNum = new TemuSpuPushNum();
                temuSpuPushNum.setMallId(mesSys.getMallId());
                temuSpuPushNum.setMallName(mesSys.getMallName());
                temuSpuPushNum.setTotalNum(total);
                temuSpuPushNum.setPublishNum(zhanDian);
                temuSpuPushNum.setAddDate(DateUtils.dateTime("yyyy-MM-dd",beginTime));
                temuSpuPushNumService.saveOrUpdateTemuSpuPushNum(temuSpuPushNum);

                temuOperRecord.setStatus(1);
                temuOperRecord.setCompleteNum(total);
                temuOperRecord.setCompleteTime(new Date());
                temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
//                Thread thread = new Thread() {
//                    @Override
//                    public void run() {
//                        try {
//                            searchForSemiSupplierImg(mesSys,timeBegin,timeEnd);
//                            delForSemiSupplierImg(mesSys,timeBegin,timeEnd);
//                        } catch (Exception e) {
//                            System.out.println("Python异常");
//                        }
//                    }
//                };
//                thread.start();

            }

        }
        return success("执行成功！");
    }

    public void delForSemiSupplierImg(MesSys mesSys,long timeBegin,long timeEnd){
        JSONObject json = temuUtils.searchForSemiSupplier(mesSys.getVal(), 7, mesSys.getMallId(), 1, 10,timeBegin,timeEnd);
        if (json.getString("success") == null || !json.getString("success").equals("true")) {
            return ;
        }
        Integer total =  json.getJSONObject("result").getInteger("total");
        List<String> uploadList = new ArrayList<>();
        int k = 1;
        while (k * 50 < total+50) {
            json = temuUtils.searchForSemiSupplier(mesSys.getVal(), 7, mesSys.getMallId(), k, 50,timeBegin,timeEnd);
            if (json.getString("success") == null || !json.getString("success").equals("true")) {
                return;
            }
            JSONArray dataList = json.getJSONObject("result").getJSONArray("dataList");
            for (int i = 0; i < dataList.size(); i++) {
                String productId = dataList.getJSONObject(i).getString("productId");
                uploadList.add(productId);
            }
            k++;
        }
        JSONObject returnJson = temuUtils.deleteImg(uploadList);//下架图片
    }

    public void searchForSemiSupplierImg(MesSys mesSys,long timeBegin,long timeEnd){
        JSONObject json = temuUtils.searchForSemiSupplier(mesSys.getVal(), 1, mesSys.getMallId(), 1, 10,timeBegin,timeEnd);
        if (json.getString("success") == null || !json.getString("success").equals("true")) {
            return ;
        }
        Integer total =  json.getJSONObject("result").getInteger("total");
        List<Map<String,Object>> uploadList = new ArrayList<>();
        int k = 1;
        while (k * 50 < total+50) {
            json = temuUtils.searchForSemiSupplier(mesSys.getVal(), 1, mesSys.getMallId(), k, 50,timeBegin,timeEnd);
            if (json.getString("success") == null || !json.getString("success").equals("true")) {
                return;
            }
            Map<String,Object> map = new HashMap<>();
            JSONArray dataList = json.getJSONObject("result").getJSONArray("dataList");
            for (int i = 0; i < dataList.size(); i++) {
               String productId = dataList.getJSONObject(i).getString("productId");
               String url = dataList.getJSONObject(i).getJSONArray("carouselImageUrlList").getString(0);
               map.put("spu", productId);
               map.put("url", url);
               map.put("shop_id", mesSys.getMallName());
               int index = mesSys.getSysName().indexOf('-');
               String result = mesSys.getSysName().substring(index + 1);
               map.put("subject_id", result);
               uploadList.add(map);
            }
            k++;
        }
        JSONObject returnJson = temuUtils.uploadImg(uploadList);//查看上架图片

    }



    @PreAuthorize("@ss.hasPermi('monitor:temu:list')")
    @GetMapping("/list")
    public TableDataInfo list(MesSys mesSys) {

        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            mesSys.setLeader(sysDept.getLeader());
        }
        startPage();
        List<MesSys> list = mesSysService.selectMesSysList(mesSys);
        return getDataTable(list);
    }


}
