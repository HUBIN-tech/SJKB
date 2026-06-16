package com.ruoyi.common.utils.web;

import com.alibaba.fastjson2.JSONObject;
import com.github.kevinsawicki.http.HttpRequest;
import com.ruoyi.common.core.domain.mes.MesSys;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class temuUsUtils {
    public static final String Url = "https://agentseller.temu.com/";
    public static final String UsUrl = "https://agentseller-us.temu.com/";
    public static final String EuUrl = "https://agentseller-eu.temu.com/";

    public static String getUrlByProject(String project){
        if (project.equals("泰国")){
            return Url;
        }
        if (project.equals("择远-英国")){
            return EuUrl;
        }
        return UsUrl;
    }

    public static String getValByProject(MesSys mesSys){
        String project = mesSys.getProject();
        if (project.equals("泰国")){
            return mesSys.getVal();
        }
        return mesSys.getAgentsellerUsVal();
    }


    public static JSONObject recentOrderList(Object fulfillmentMode, int pageNumber, int pageSize, int queryType, int sortType, long startTs, long endTs, String timeZone, List<Object> sellerNoteLabelList, String cookie, BigInteger mallId,String project) {
        JSONObject param = new JSONObject();
        param.put("fulfillmentMode", fulfillmentMode);
        param.put("pageNumber", pageNumber);
        param.put("pageSize", pageSize);
        param.put("queryType", queryType);
        param.put("sortType", sortType);
        param.put("parentOrderTimeStart", startTs);
        param.put("parentOrderTimeEnd", endTs);
        param.put("timeZone", timeZone);
        param.put("sellerNoteLabelList", sellerNoteLabelList);
        String url = getUrlByProject(project)+"kirogi/bg/mms/recentOrderList";

        String body = HttpRequest.post(url)
                .header("cookie",cookie)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject reconBillList(List<Integer> reconciliationTypeList, Integer settleStatus,List<String> waybillSnList, Integer rowCount, String scrollContext, String cookie, BigInteger mallId,long deductTimeBegin,long deductTimeEnd,String project) {
        JSONObject param = new JSONObject();
        param.put("reconciliationTypeList", reconciliationTypeList);
        param.put("settleStatus", settleStatus);
        param.put("waybillSnList", waybillSnList);
        param.put("rowCount", rowCount);
        param.put("scrollContext", scrollContext);
        if (deductTimeBegin != 0 && deductTimeEnd != 0){
            param.put("deductTimeBegin", deductTimeBegin);
            param.put("deductTimeEnd", deductTimeEnd);
        }
        String url = "https://agentseller-us.temu.com/api/udp/yuanbenchu/seller_central/recon_bill/overview";
        if (project.equals("泰国")){
            url = "https://agentseller.temu.com/api/yuanbenchu/seller_central/recon_bill/overview";
        }else if (project.equals("择远-英国")){
            url = "https://agentseller-eu.temu.com/api/yuanbenchu/seller_central/recon_bill/overview";
        }
        String body = HttpRequest.post(url)
                .header("cookie",cookie)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject queryMallAppeals(String agentsellerUsVal, long startTs, long endTs, Integer targetType, int pageNo, int pageSize, List<Integer> appealProgressList,BigInteger mallId,String project) {
        JSONObject param = new JSONObject();
        param.put("informTimeBegin", startTs);
        param.put("informTimeEnd", endTs);
        param.put("targetType", targetType);
        param.put("pageNo", pageNo);
        param.put("pageSize", pageSize);
        param.put("appealProgressList", appealProgressList);
        String url = getUrlByProject(project)+"reaper/violation/appeal/queryMallAppeals";
        String body = HttpRequest.post(url)
                .header("cookie",agentsellerUsVal)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }


    public static JSONObject queryReturnAndRefundPaList(String agentsellerUsVal, long groupSearchType, long timeSearchType, long reverseSignedTimeSearchType,Boolean selectOnlyRefund,Boolean selectReturnRefund, int pageNumber, int pageSize,BigInteger mallId,String project) {
        JSONObject param = new JSONObject();
        param.put("groupSearchType", groupSearchType);
        param.put("timeSearchType", timeSearchType);
        param.put("reverseSignedTimeSearchType", reverseSignedTimeSearchType);
        param.put("selectOnlyRefund", selectOnlyRefund);
        param.put("selectReturnRefund", selectReturnRefund);
        param.put("pageNumber", pageNumber);
        param.put("pageSize", pageSize);
        String url = getUrlByProject(project)+"garen/mms/afterSales/queryReturnAndRefundPaList";
        String body = HttpRequest.post(url)
                .header("cookie",agentsellerUsVal)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject queryAdditionInfos(String agentsellerUsVal, String parentOrderSn, String parentAfterSalesSn, long queryScene,BigInteger mallId,String project) {
        Map<String,Object> map = new HashMap<>();
        map.put("parentOrderSn", parentOrderSn);
        map.put("parentAfterSalesSn", parentAfterSalesSn);
        map.put("queryScene", queryScene);
        JSONObject param = new JSONObject();
        param.put("userApplyCertificateQuery", map);
        String url = getUrlByProject(project)+"garen/mms/afterSales/queryAdditionInfos";
        String body = HttpRequest.post(url)
                .header("cookie",agentsellerUsVal)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }

    public static JSONObject querySubTargetAppeals(String agentsellerUsVal, BigInteger violationAppealSn, Integer violationType, BigInteger mallId,String project) {
        JSONObject param = new JSONObject();
        param.put("violationAppealSn", violationAppealSn);
        param.put("violationType", violationType);
        String url = getUrlByProject(project)+"reaper/violation/appeal/querySubTargetAppeals";
        String body = HttpRequest.post(url)
                .header("cookie",agentsellerUsVal)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }



    public static JSONObject centerBillList(long deductTimeBegin, long deductTimeEnd, int pageSize, String scrollContextString, String agentsellerUsVal, BigInteger mallId,String project) {
        JSONObject param = new JSONObject();
        param.put("deductTimeBegin", deductTimeBegin);
        param.put("deductTimeEnd", deductTimeEnd);
        param.put("pageSize", pageSize);
        param.put("scrollContextString", scrollContextString);
        String url = "https://agentseller-us.temu.com/portal/udp/sunce/seller/center/bill/list";
        if (project.equals("泰国")){
            url = "https://agentseller.temu.com/portal/sunce/seller/center/bill/list";
        }else if (project.equals("择远-英国")){
            url = "https://agentseller-eu.temu.com/portal/sunce/seller/center/bill/list";
        }
        String body = HttpRequest.post(url)
                .header("cookie",agentsellerUsVal)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }


    public static JSONObject sunquanCenterBillList(long deductTimeBegin, long deductTimeEnd, int pageSize, String scrollContextString, String agentsellerUsVal, BigInteger mallId,String project) {
        JSONObject param = new JSONObject();
        param.put("deductTimeBegin", deductTimeBegin);
        param.put("deductTimeEnd", deductTimeEnd);
        param.put("pageSize", pageSize);
        param.put("scrollContextString", scrollContextString);
        String url = "https://agentseller-us.temu.com/portal/udp/sunquan/seller/center/bill/list";
        if (project.equals("泰国")){
            url = "https://agentseller.temu.com/portal/sunquan/seller/center/bill/list";
        }else if (project.equals("择远-英国")){
            url = "https://agentseller-eu.temu.com/portal/sunquan/seller/center/bill/list";
        }
        String body = HttpRequest.post(url)
                .header("cookie",agentsellerUsVal)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }


    public static JSONObject opOrderList(int service_id, int id,String status, int search_page_count, int page,String cookie) {
        try {
            String baseUrl = "https://portal.printverse.com/temu/orders/order_list?service_id=1&store_name="+id+"&status=3&parent_order_sn=&search_page_count="+search_page_count+"&page="+page;

            URL url = new URL(baseUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            // 4. 配置GET请求
            conn.setRequestMethod("GET"); // 必须大写
            conn.setConnectTimeout(60000); // 连接超时（ms）
            conn.setReadTimeout(60000); // 读取超时（ms）
//            // 可选：设置请求头（如User-Agent、Token）
//            conn.setRequestProperty("User-Agent", "Java HttpURLConnection");
//            conn.setRequestProperty("Authorization", "Bearer your_token");
            conn.setRequestProperty("Cookie", "_openprint_session=BAh7CUkiD3Nlc3Npb25faWQGOgZFVEkiJTY4NmI5NTY2MWFmNGViZjEyYWQyYjgxM2ZjYWE5MDM3BjsAVEkiEF9jc3JmX3Rva2VuBjsARkkiMWtMdll3UGNKWDlMekNTcDhCS0ZnRS9WRGJhTzVLWVhtQS9odG8yTTd3Z009BjsARkkiEXRlbXVfdXNlcl9pZAY7AEZpTEkiF3RlbXVfc2Vzc2lvbl90b2tlbgY7AEZJIi04MDBiNjQwNjczNDQ5MDUxNmU0NDEwMzA5ZDUxNjIzYzBkMGVkNTY3BjsAVA%3D%3D--f9dc937a3f9fd2d7f77e58310860f703e64bd161");
            int responseCode = conn.getResponseCode();
            System.out.println("响应码：" + responseCode);
            // 6. 读取响应体
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8)
            );
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // 7. 输出结果
            System.out.println("响应内容：" + response);
            return JSONObject.parseObject(response.toString());

        } catch (IOException e) {
            e.printStackTrace();
        }
        return JSONObject.parseObject("");
    }

    public static JSONObject analysisDetail(int pageNum, int pageSize, String sortType, String sortField, int timeType, String val, BigInteger mallId) {
        JSONObject param = new JSONObject();
        param.put("pageSize", pageSize);
        param.put("pageNum", pageNum);
        LocalDate yesterday = LocalDate.now().minusDays(1);//昨天的日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String yesterdayStr = yesterday.format(formatter);
        if (timeType == 4){
            param.put("hisStartDate", yesterdayStr);
            param.put("hisEndDate", yesterdayStr);
        }else{
            param.put("timeType", timeType);
        }
        String url = "https://agentseller.temu.com/api/sale/analysis/detail";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);

    }

    public static JSONObject getMarketingEnrollList(BigInteger mallId, String val, int pageNo, int pageSize) {
        JSONObject param = new JSONObject();
        param.put("pageNo", pageNo);
        param.put("pageSize", pageSize);
        param.put("sessionStartTimeFrom", "1761926400000");
        param.put("sessionEndTimeTo", "1767196799000");
        String url = "https://agentseller.temu.com/api/kiana/gamblers/marketing/enroll/list";
        String body = HttpRequest.post(url)
                .header("cookie",val)
                .header("mallid",mallId)
                .contentType("application/json", "UTF-8")
                .send(param.toJSONString())
                .body();
        return JSONObject.parseObject(body);
    }
}
