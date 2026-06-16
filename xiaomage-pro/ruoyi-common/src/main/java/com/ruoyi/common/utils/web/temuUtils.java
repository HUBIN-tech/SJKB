package com.ruoyi.common.utils.web;

import com.alibaba.fastjson2.JSONObject;
import com.github.kevinsawicki.http.HttpRequest;
import com.ruoyi.common.core.domain.mes.MesSys;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class temuUtils {



    /**
     * Temu商家中心的token
     * @param cookie
     * @return
     */
    public static JSONObject getagentAuthInfo(String cookie)  {
        JSONObject param = new JSONObject();
        String url = "https://agentseller.temu.com/api/seller/auth/userInfo";
        String body = HttpRequest.post(url)
                .header("cookie",cookie)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    /**
     * Temu美区商家中心的token
     * @param cookie
     * @return
     */
    public static JSONObject getUsagentAuthInfo(String cookie)  {
        JSONObject param = new JSONObject();
        String url = "https://agentseller-us.temu.com/api/seller/auth/userInfo";
        String body = HttpRequest.post(url)
                .header("cookie",cookie)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    /**
     * Temu英区商家中心的token
     * @param cookie
     * @return
     */
    public static JSONObject getEuAgentAuthInfo(String cookie)  {
        JSONObject param = new JSONObject();
        String url = "https://agentseller-eu.temu.com/api/seller/auth/userInfo";
        String body = HttpRequest.post(url)
                .header("cookie",cookie)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    /**
     *
     * @param val  值
     * @param priceAdjustRecentDays 价格调整
     * @return
     */
    public static JSONObject listWarehouse(String val, Integer priceAdjustRecentDays, BigInteger mallId,Integer pageNo,Integer pageSize) {
        JSONObject param = new JSONObject();
        param.put("pageNo", pageNo);//排产任务号
        param.put("pageSize", pageSize);
        param.put("isLack", 0);
        param.put("priceAdjustRecentDays", priceAdjustRecentDays);
        param.put("thirtyDaysSaleVolumMin", 1);
        param.put("thirtyDaysSaleVolumMax", 9999);
        String url = "https://agentseller.temu.com/mms/venom/api/supplier/sales/management/listWarehouse";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }


    public static JSONObject getMessageBoxCount(String token) {
        JSONObject param = new JSONObject();
        param.put("push_type", 2);
        String url = "https://ads.temu.com/api/v1/coconut/message_box/count";
        String body = HttpRequest.post(url)
                .header("cookie",token)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    //TEMU广告中心商品数据明细
//    {"list_id":"1f5a93f6-a076-4f74-bf36-9ddc2fa49f4e"}
    public static JSONObject getAdsReport(String token,String SpuId,long start_time,long end_time) {
        JSONObject param = new JSONObject();
        List<String> ad_status = new ArrayList<>();
        param.put("ad_status", ad_status);
        param.put("page_number", 1);
        param.put("page_size", 10);
        param.put("specific_query_info", SpuId);
        param.put("sort_by", 0);
        param.put("sort_type", "desc");
        param.put("start_time", start_time);
        param.put("end_time", end_time);
        param.put("source", 1);
        param.put("need_del_status_ad", true);
        param.put("need_calculate_goods_summary", true);
        param.put("columns_type", 4);
        param.put("data_filter", null);
        param.put("ad_group_list", null);
        param.put("selected_site_id_list", null);
        param.put("ad_phase", -1);
        String url = "https://ads.temu.com/api/v1/coconut/ad/ads_report";
        String body = HttpRequest.post(url)
                .header("cookie",token)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    /**
     *
     * @param val
     * @param startTs
     * @param endTs
     * @param source
     * @param queryType
     * @param sortType
     * @param ascOrder
     * @param needQueryLastCycle
     * @param lastStartTs
     * @param lastEndTs
     * @return
     */
    public static JSONObject queryReports1(String val, long startTs, long endTs, int source, int queryType, int sortType,int siteId,int columnsType,int timeType, boolean ascOrder, boolean needQueryLastCycle,long lastStartTs,long lastEndTs) {
        JSONObject param = new JSONObject();
        param.put("start_ts", startTs);//排产任务号
        param.put("end_ts", endTs);
        param.put("source", source);
        param.put("query_type", queryType);
        param.put("sort_type", sortType);
        param.put("asc_order", ascOrder);
        param.put("need_query_last_cycle", needQueryLastCycle);
        param.put("site_id", siteId);
        param.put("columns_type", columnsType);
        param.put("time_type", timeType);
        param.put("last_start_ts", lastStartTs);
        param.put("last_end_ts", lastEndTs);
        String url = "https://ads.temu.com/api/v1/coconut/reports/queryReports";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    /**
     *
     * @param val
     * @param startTs
     * @param endTs
     * @param source
     * @param queryType
     * @param sortType
     * @param ascOrder
     * @param needQueryLastCycle
     * @param lastStartTs
     * @param lastEndTs
     * @return
     */
    public static JSONObject queryReports(String val, long startTs, long endTs, int source, int queryType, int sortType,int siteId,int columnsType,int timeType, boolean ascOrder, boolean needQueryLastCycle, long lastStartTs, long lastEndTs) {
        JSONObject param = new JSONObject();
        param.put("start_ts", startTs);//排产任务号
        param.put("end_ts", endTs);
        param.put("source", source);
        param.put("query_type", queryType);
        param.put("sort_type", sortType);
        param.put("asc_order", ascOrder);
        param.put("need_query_last_cycle", needQueryLastCycle);
        param.put("last_start_ts", lastStartTs);
        param.put("last_end_ts", lastEndTs);
//        param.put("site_id", siteId);
//        param.put("columns_type", columnsType);
//        param.put("time_type", timeType);
        String url = "https://ads.temu.com/api/v1/coconut/reports/queryReports";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject getKuaJinguserInfo(String token) {
        JSONObject param = new JSONObject();
        String url = "https://seller.kuajingmaihuo.com/bg/quiet/api/mms/userInfo";
        String body = HttpRequest.post(url)
                .header("cookie",token)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);

    }

    /**
     * 对账中心的账务明细
     * @param val
     * @param fundTypeList
     * @param startTs
     * @param endTs
     * @param
     * @param
     * @return
     */
    public static JSONObject pagedetailSearch(String val, List<Integer> fundTypeList, long startTs, long endTs, int pageNum, int pageSize,BigInteger mallId) {
        JSONObject param = new JSONObject();
        param.put("fundType",fundTypeList);
        param.put("beginTime", startTs);
        param.put("endTime", endTs);
        param.put("pageNum", pageNum);
        param.put("pageSize", pageSize);
        String url = "https://seller.kuajingmaihuo.com/api/merchant/fund/detail/pageSearch";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject detailWindow(String val, Integer fundTypeList, String batchId, String createTime,BigInteger mallId) {
        JSONObject param = new JSONObject();
        param.put("fundType",fundTypeList);
        param.put("batchId", batchId);
        param.put("createdTime", createTime);
        String url = "https://seller.kuajingmaihuo.com/api/merchant/fund/detail/detail-window";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject cashRecord(String val, int pageNum, int pageSize,BigInteger mallId) {
        JSONObject param = new JSONObject();
        param.put("page", pageNum);
        param.put("pageSize", pageSize);
        String url = "https://seller.kuajingmaihuo.com/api/merchant/payment/account/withdraw/cash/record";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject searchForSemiSupplier(String val, int timeType, BigInteger mallId, int pageNum, int pageSize,long timeBegin,long timeEnd) {
        JSONObject param = new JSONObject();
        List<Integer> secondarySelectStatusList = new ArrayList<>();
//        secondarySelectStatusList.add(12);
        param.put("pageNum", pageNum);//排产任务号
        param.put("pageSize", pageSize);
        param.put("timeType", timeType);//排产任务号
        param.put("timeBegin", timeBegin);
        param.put("timeEnd", timeEnd);
        param.put("supplierTodoTypeList", new ArrayList<>());
//        param.put("secondarySelectStatusList", secondarySelectStatusList);
        String url = "https://agentseller.temu.com/api/kiana/mms/robin/searchForSemiSupplier";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject uploadImg(List<Map<String,Object>> uploadList) {
        JSONObject param = new JSONObject();
        param.put("token", "asdzxcqwe");//排产任务号
        param.put("upload_list", uploadList);
        String url = "http://8.138.14.17:9000/api/images/upload_batch_with_url";
        String body = HttpRequest.post(url)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject deleteImg(List<String> uploadList) {
        JSONObject param = new JSONObject();
        param.put("token", "asdzxcqwe");//排产任务号
        param.put("spu_list", uploadList);
        String url = "http://8.138.14.17:9000/api/images/delete_by_spu ";
        String body = HttpRequest.post(url)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }



    public static JSONObject tradeSettingInfo(String token) {
        JSONObject param = new JSONObject();
        String url = "https://tshirt.riin.com/trade/setting/info";
        String body = HttpRequest.post(url)
                .header("Authorization",token)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject productInfoPageInfo(String val, int pageIndex, int pageSize) {
        JSONObject param = new JSONObject();
        param.put("pageIndex", pageIndex);
        param.put("pageSize", pageSize);
        param.put("styleCode", "");
        param.put("colorCode", "");
        param.put("sizeCode", "");
        param.put("productCode", "");
        String url = "https://tshirt.riin.com/trade/productInfo/pageInfo";
        String body = HttpRequest.post(url)
                .header("Authorization",val)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject tradeOrderPage(String val,int timeType,int lessMore,String startTime,String endTime,
                                            String goodsTotalQty,int pageIndex, int pageSize,int orderStatus,boolean hasRefund,String dayRangeGroup,Integer orderType) {
        JSONObject param = new JSONObject();
        param.put("timeType", timeType);
        param.put("lessMore", lessMore);
        param.put("startTime", startTime);
        param.put("endTime", endTime);
        param.put("goodsTotalQty", goodsTotalQty);
        param.put("pageIndex", pageIndex);
        param.put("pageSize", pageSize);
        param.put("orderStatus", orderStatus);
        param.put("hasRefund", hasRefund);
        param.put("dayRangeGroup", dayRangeGroup);
        param.put("orderType", orderType);
        String url = "https://tshirt.riin.com/trade/order/page";
        String body = HttpRequest.post(url)
                .header("Authorization",val)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }


    public static JSONObject orderPage(String val,String orderId) {
        JSONObject param = new JSONObject();
        param.put("orderId", orderId);
        String url = "https://tshirt.riin.com/trade/order/goods";
        String body = HttpRequest.post(url)
                .header("Authorization",val)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject searchForSemiSupplierByType(String val, BigInteger mallId, int pageNum, int pageSize, List<Integer> secondarySelectStatusList) {
        JSONObject param = new JSONObject();
        param.put("pageNum", pageNum);//排产任务号
        param.put("pageSize", pageSize);
        param.put("supplierTodoTypeList", new ArrayList<>());
        param.put("secondarySelectStatusList", secondarySelectStatusList);
        String url = "https://agentseller.temu.com/api/kiana/mms/robin/searchForSemiSupplier";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }


    //流量加速列表
    public static JSONObject flowAnalysisList(String val, BigInteger mallId, int pageNumber, int pageSize, List<BigInteger> productIdList) {
        JSONObject param = new JSONObject();
        param.put("pageNumber", pageNumber);
        param.put("pageSize", pageSize);
        param.put("productIdList", productIdList);
        param.put("timeDimension", 1);

        String url = "https://agentseller-us.temu.com/api/flow/analysis/list";
        if (mallId.toString().equals("634418228009245") || mallId.toString().equals("634418228015112") || mallId.toString().equals("634418228225577")
                || mallId.toString().equals("634418228015348") || mallId.toString().equals("634418227738228") || mallId.toString().equals("634418228225521")
                || mallId.toString().equals("634418228225604") || mallId.toString().equals("634418228199168") || mallId.toString().equals("634418228203286")
                || mallId.toString().equals("634418228203389")) {
            url = "https://agentseller-eu.temu.com/api/flow/analysis/list";
        }

        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }


    public static JSONObject queryIncreaseFlowPriceInfo(String val, BigInteger mallId, BigInteger productId, BigInteger siteId, Boolean maxSwitch) {
        JSONObject param = new JSONObject();
        param.put("productId", productId);
        param.put("siteId", siteId);
        param.put("maxSwitch", maxSwitch);
        String url = "https://agentseller-us.temu.com/api/kiana/marvel-mms/cyborg/increase/flow/queryIncreaseFlowPriceInfo";
        if (mallId.toString().equals("634418228009245") || mallId.toString().equals("634418228015112") || mallId.toString().equals("634418228225577")
                || mallId.toString().equals("634418228015348") || mallId.toString().equals("634418227738228") || mallId.toString().equals("634418228225521")
                || mallId.toString().equals("634418228225604") || mallId.toString().equals("634418228199168") || mallId.toString().equals("634418228203286")
                || mallId.toString().equals("634418228203389")) {
            url = "https://agentseller-eu.temu.com/api/kiana/marvel-mms/cyborg/increase/flow/queryIncreaseFlowPriceInfo";
        }
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject queryFlowPredByPrice(String val, BigInteger mallId, BigInteger productId, BigInteger siteId, List<Map<String, Object>> skuPriceList) {
        JSONObject param = new JSONObject();
        param.put("productId", productId);
        param.put("siteId", siteId);
        param.put("skuPriceList", skuPriceList);
        String url = "https://agentseller-us.temu.com/api/kiana/marvel-mms/cyborg/increase/flow/queryFlowPredByPrice";
        if (mallId.toString().equals("634418228009245") || mallId.toString().equals("634418228015112") || mallId.toString().equals("634418228225577")
                || mallId.toString().equals("634418228015348") || mallId.toString().equals("634418227738228") || mallId.toString().equals("634418228225521")
                || mallId.toString().equals("634418228225604") || mallId.toString().equals("634418228199168") || mallId.toString().equals("634418228203286")
                || mallId.toString().equals("634418228203389")) {
            url = "https://agentseller-eu.temu.com/api/kiana/marvel-mms/cyborg/increase/flow/queryFlowPredByPrice";
        }
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject submitIncreaseFlowPriceInfo(String val, BigInteger mallId, BigInteger productId, BigInteger siteId, List<Map<String, Object>> skuPriceList, int increaseFlowDays, int increaseFlowLevel, boolean maxSwitch, boolean isAutoRenew) {
        JSONObject param = new JSONObject();
        param.put("productId", productId);
        param.put("siteId", siteId);
        param.put("skuPriceList", skuPriceList);
        param.put("increaseFlowDays", increaseFlowDays);
        param.put("increaseFlowLevel", increaseFlowLevel);
        param.put("maxSwitch", maxSwitch);
        param.put("isAutoRenew", isAutoRenew);
        String url = "https://agentseller-us.temu.com/api/kiana/marvel-mms/cyborg/increase/flow/submitIncreaseFlowPriceInfo";
        if (mallId.toString().equals("634418228009245") || mallId.toString().equals("634418228015112") || mallId.toString().equals("634418228225577")
                || mallId.toString().equals("634418228015348") || mallId.toString().equals("634418227738228") || mallId.toString().equals("634418228225521")
                || mallId.toString().equals("634418228225604") || mallId.toString().equals("634418228199168") || mallId.toString().equals("634418228203286")
                || mallId.toString().equals("634418228203389")) {
            url = "https://agentseller-eu.temu.com/api/kiana/marvel-mms/cyborg/increase/flow/submitIncreaseFlowPriceInfo";
        }
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }
}
