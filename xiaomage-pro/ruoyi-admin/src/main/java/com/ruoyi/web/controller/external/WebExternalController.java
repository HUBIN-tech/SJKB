package com.ruoyi.web.controller.external;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.core.domain.mes.MesSys;
import com.ruoyi.common.core.domain.mes.ReceiveVo;
import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.domain.temu.MarketingEnroll;
import com.ruoyi.common.core.domain.yinHe.OpOrder;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.web.temuUsUtils;
import com.ruoyi.common.utils.web.temuUtils;
import com.ruoyi.system.service.mes.MesSysService;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import javax.servlet.http.HttpServletRequest;
import java.math.BigInteger;
import java.util.*;

/**
 * 外部用来抓单放行的接口
 *
 * @author zihan
 */
@RestController
@RequestMapping("/external")
public class WebExternalController {

    @Autowired
    private MesSysService mesSysService;

    @CrossOrigin(origins="*",maxAge=3600)
    @RequestMapping(value = "/saveToken")
    @ResponseBody
    public Map<String, Object> saveToken(String token, String mobile, String domainName, String cookieStr, String source) {
        Map<String, Object> map = new HashMap<>();
        //temu全球商家中心 主要用这个 看数据
        if(!StringUtils.isEmpty(domainName) && domainName.contains("agentseller.temu.com")) {//
            JSONObject json = temuUtils.getagentAuthInfo(token);
            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                map.put("code", -1);
                map.put("msg", "取获失败，请重新登录或找管理员！");
                return map;
            }
            JSONObject result = json.getJSONObject("result");
            BigInteger accountId = result.getBigInteger("accountId");
            String DateStr = DateUtils.getTime();
            JSONArray malInfoList = result.getJSONArray("mallList");
            for (int i = 0; i < malInfoList.size(); i++) {
                JSONObject malInfo = malInfoList.getJSONObject(i);
                BigInteger mallId = malInfo.getBigInteger("mallId");
                String mallName = malInfo.getString("mallName");
                Integer managedType = malInfo.getInteger("managedType");
                MesSys mesSys = new MesSys();
                mesSys.setUpdateDate(DateStr);
                mesSys.setUserId(accountId);
                mesSys.setMallId(mallId);
                mesSys.setMallName(mallName);
                mesSys.setMallStatus(managedType);
                mesSys.setVal(token);
                mesSysService.updateMesSysByMallId(mesSys);
            }
            map.put("code", 0);
            return map;

        }

        //temu美区 主要用这个 看数据
        if(!StringUtils.isEmpty(domainName) && domainName.contains("agentseller-us.temu.com")) {//
            JSONObject json = temuUtils.getUsagentAuthInfo(token);
            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                map.put("code", -1);
                map.put("msg", "取获失败，请重新登录或找管理员！");
                return map;
            }
            JSONObject result = json.getJSONObject("result");
            String DateStr = DateUtils.getTime();
            JSONArray malInfoList = result.getJSONArray("mallList");
            for (int i = 0; i < malInfoList.size(); i++) {
                JSONObject malInfo = malInfoList.getJSONObject(i);
                BigInteger mallId = malInfo.getBigInteger("mallId");
                if (mallId.toString().equals("634418228009245") || mallId.toString().equals("634418228015112") || mallId.toString().equals("634418228015348")
                        || mallId.toString().equals("634418227738228") || mallId.toString().equals("634418228225521") || mallId.toString().equals("634418228225577")
                        || mallId.toString().equals("634418228225604") || mallId.toString().equals("634418228199168") || mallId.toString().equals("634418228203286")
                        || mallId.toString().equals("634418228203389") ) {
                    return map;
                }
                MesSys mesSys = new MesSys();
                mesSys.setAgentsellerUsUpdateDate(DateStr);
                mesSys.setMallId(mallId);
                mesSys.setAgentsellerUsVal(token);
                mesSysService.updateMesSysByMallId(mesSys);
            }
            map.put("code", 0);
            return map;

        }

        //temu英区 主要用这个 看数据
        if(!StringUtils.isEmpty(domainName) && domainName.contains("agentseller-eu.temu.com")) {//
            JSONObject json = temuUtils.getEuAgentAuthInfo(token);
            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                map.put("code", -1);
                map.put("msg", "取获失败，请重新登录或找管理员！");
                return map;
            }
            JSONObject result = json.getJSONObject("result");
            String DateStr = DateUtils.getTime();
            JSONArray malInfoList = result.getJSONArray("mallList");
            for (int i = 0; i < malInfoList.size(); i++) {
                JSONObject malInfo = malInfoList.getJSONObject(i);
                BigInteger mallId = malInfo.getBigInteger("mallId");
                if (mallId.toString().equals("634418228009245") || mallId.toString().equals("634418228015112") || mallId.toString().equals("634418228225577")
                        || mallId.toString().equals("634418228015348") || mallId.toString().equals("634418227738228") || mallId.toString().equals("634418228225521")
                        || mallId.toString().equals("634418228225604") || mallId.toString().equals("634418228199168") || mallId.toString().equals("634418228203286")
                        || mallId.toString().equals("634418228203389")) {
                    MesSys mesSys = new MesSys();
                    mesSys.setAgentsellerUsUpdateDate(DateStr);
                    mesSys.setMallId(mallId);
                    mesSys.setAgentsellerUsVal(token);
                    mesSysService.updateMesSysByMallId(mesSys);
                }
            }
            map.put("code", 0);
            return map;

        }

        //银河平台
        if(!StringUtils.isEmpty(domainName) && domainName.contains("tshirt.riin.com")) {//
            JSONObject json = temuUtils.tradeSettingInfo(token);
            if(json.getString("successful") == null || !json.getString("successful").equals("true") ) {
                map.put("code", -1);
                map.put("msg", "取获失败，请重新登录或找管理员！");
                return map;
            }
            JSONObject result = json.getJSONObject("data");
            String DateStr = DateUtils.getTime();
            MesSys mesSys = new MesSys();
            mesSys.setAgentsellerUsUpdateDate(DateStr);
            mesSys.setMallId(BigInteger.valueOf(result.getInteger("tenantId")));
            mesSys.setVal(token);
            mesSysService.updateMesSysByMallId(mesSys);
            map.put("code", 0);
            return map;

        }

        /**
         * 跨境卖货平台
         */
        if(!StringUtils.isEmpty(domainName) && domainName.contains("seller.kuajingmaihuo.com")) {
            JSONObject json = temuUtils.getKuaJinguserInfo(token);
            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                map.put("code", -1);
                map.put("msg", "取获失败，请重新登录或找管理员！");
                return map;
            }
            JSONObject result = json.getJSONObject("result");
            String DateStr = DateUtils.getTime();
            JSONArray malInfoList = result.getJSONArray("companyList").getJSONObject(0).getJSONArray("malInfoList");
            for (int i = 0; i < malInfoList.size(); i++) {
                JSONObject malInfo = malInfoList.getJSONObject(i);
                BigInteger mallId = malInfo.getBigInteger("mallId");
                MesSys mesSys = new MesSys();
                mesSys.setKjUpdateDate(DateStr);
                mesSys.setKjVal(token);
                mesSys.setMallId(mallId);
                mesSysService.updateMesSysByMallId(mesSys);
            }
            map.put("code", 0);
            return map;

        }


        //temu美国广告平台
        if(!StringUtils.isEmpty(domainName) && domainName.contains("ads.temu.com")) {
            JSONObject json = temuUtils.getMessageBoxCount(token);
            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                map.put("code", -1);
                map.put("msg", "取获失败，请重新登录或找管理员！");
                return map;
            }
            JSONObject result = json.getJSONObject("result");
            BigInteger targetSellerId = result.getBigInteger("target_seller_id");
            String DateStr = DateUtils.getTime();
            MesSys mesSys = new MesSys();
            mesSys.setUsUpdateDate(DateStr);
            mesSys.setUsVal(token);
            mesSys.setMallId(targetSellerId);
            mesSysService.updateMesSysByMallId(mesSys);
            map.put("code", 0);
            return map;

        }

        return map;
    }

    @Autowired
    private TemuOperRecordService temuOperRecordService;

    /**
     * 抓取售后单
     */
    @PostMapping("/getOpOrder")
    public void getOpOrder(HttpServletRequest request, ReceiveVo receiveVo,String mallName,int id)
    {
            TemuOperRecord temuOperRecord = new TemuOperRecord();
            temuOperRecord.setCreateTime(new Date());
            temuOperRecord.setCreateBy("1");
            temuOperRecord.setStatus(1);
            temuOperRecord.setMallName(mallName);
            temuOperRecord.setTitle("抓取Op订单"+mallName);
            int service_id = 1;
            JSONObject json = temuUsUtils.opOrderList(service_id,id,"All",50,1,"");
            if(json.getString("status_count") == null || json.getJSONObject("status_count").getString("All") == null
                    || json.getJSONObject("status_count").getInteger("3") <=0) {
                return ;
            }
            int comNum = 0;
            Integer total =  json.getJSONObject("status_count").getInteger("3");
            temuOperRecord.setDataNum(total);
            temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);

            int k = 1;
            List<OpOrder> insert = new ArrayList<>();
            while (k * 100 <= total+100) {
                json = temuUsUtils.opOrderList(service_id,id,"All",100,k,"");
                if(json.getString("status_count") == null || json.getJSONObject("status_count").getString("3") == null
                        || json.getJSONObject("status_count").getInteger("All") <= 0) {
                    return ;
                }
                JSONArray orderList = json.getJSONArray("orders");
                for (int i = 0; i < orderList.size(); i++) {
                    String parentOrderSn = orderList.getJSONObject(i).getString("parent_order_sn");
                    JSONArray order_items = orderList.getJSONObject(i).getJSONArray("order_items");
                    JSONObject time_info = orderList.getJSONObject(i).getJSONObject("time_info");
                    String producedTime = time_info.getString("produced_time");
                    for (int j = 0; j < order_items.size(); j++) {
                        String orderSn = order_items.getJSONObject(j).getString("order_sn");
                        String thumb_url = order_items.getJSONObject(j).getString("thumb_url");
                        String skuCode = order_items.getJSONObject(j).getString("sku_cargo_number");
                        String skuId = order_items.getJSONObject(j).getString("sku_id");
                        String spec = order_items.getJSONObject(j).getString("spec");
                        OpOrder opOrder = new OpOrder();
                        opOrder.setOrderSn(orderSn);
                        opOrder.setThumbUrl(thumb_url);
                        opOrder.setSkuCode(skuCode);
                        opOrder.setParentOrderSn(parentOrderSn);
                        opOrder.setMallId(Long.valueOf(id));
                        opOrder.setMallName(mallName);
                        opOrder.setSpec(spec);
                        opOrder.setProducedTime(producedTime);
                        opOrder.setSkuId(skuId);
                        insert.add(opOrder);
                        if (insert.size()>500){
                            temuOperRecordService.insertOpOrders(insert);//批量新增
                            insert  = new ArrayList<>();
                        }
                    }
                    comNum = comNum + 1;
                }
                k++;
            }
            if (insert.size()>0){
                temuOperRecordService.insertOpOrders(insert);//批量新增
            }
            temuOperRecord.setStatus(1);
            temuOperRecord.setCompleteNum(comNum);
            temuOperRecord.setCompleteTime(new Date());
            temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);




    }


    /**
     * 抓取活动数据
     */
    @PostMapping("/getMarketingEnrollList")
    public void getMarketingEnrollList()
    {
        MesSys mesSys = mesSysService.getMesSys(Long.valueOf("11"));
        Integer total =  43628;
        int num = 0;
        int k = 1;
        while (k * 40 <= total+40) {
            JSONObject json = temuUsUtils.getMarketingEnrollList(mesSys.getMallId(),mesSys.getVal(),1,40);
            if(json.getString("success") == null || !json.getString("success").equals("true") ) {
                k++;
                return ;
            }
            JSONArray list = json.getJSONObject("result").getJSONArray("list");
            for (int i = 0; i < list.size(); i++) {
                JSONArray skcList = list.getJSONObject(i).getJSONArray("skcList");
                for (int j = 0; j < skcList.size(); j++) {
                    String skc = skcList.getJSONObject(j).getString("skcId");
                    JSONArray sitePriceList = skcList.getJSONObject(j).getJSONArray("sitePriceList");
                    JSONObject sitePrice = sitePriceList.getJSONObject(0);
                    String MallName = mesSys.getMallName();
                    String extCode = skcList.getJSONObject(j).getString("extCode");
                    String dailyPrice = sitePrice.getString("dailyPrice");
                    String activityPrice = sitePrice.getString("activityPrice");
                    MarketingEnroll marketingEnroll = new MarketingEnroll();
                    marketingEnroll.setMallName(MallName);
                    marketingEnroll.setSkc(skc);
                    marketingEnroll.setExtCode(extCode);
                    marketingEnroll.setDailyPrice(dailyPrice);
                    marketingEnroll.setActivityPrice(activityPrice);
                    temuOperRecordService.insertMarketingEnroll(marketingEnroll);
                }
                num = num +1;
            }
            k++;
        }
    }





}
