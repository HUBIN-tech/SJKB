package com.ruoyi.web.controller.monitor;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.mes.MesSys;
import com.ruoyi.common.core.domain.temu.TemuAccountPush;
import com.ruoyi.common.utils.web.temuUtils;
import com.ruoyi.system.service.mes.TemuKuaJingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Date;


/**
 * temu跨境卖货有关的接口
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/monitor/temuKuaJing")
public class TemuKuaJingController extends BaseController {

    @Autowired
    private TemuKuaJingService temuKuaJingService;

    /**
     *  获取temu销售利润日报表
     * @param
     * @return
     */
    public void getAccount(MesSys mesSys) {
        JSONObject json = temuUtils.cashRecord(mesSys.getKjVal(),1,30,mesSys.getMallId());
        if(!json.getString("success").equals("true") ) {
           return;
        }
        JSONObject result = json.getJSONObject("result");
        JSONArray cashRecordList = result.getJSONArray("resultList");
        for (int i = 0; i < cashRecordList.size(); i++) {
            JSONObject cashRecord = cashRecordList.getJSONObject(i);
            String fundAccount =cashRecord.getString("fundAccount");
            String createTime = cashRecord.getString("createTime");
            Integer statusCode = cashRecord.getInteger("statusCode");//0受理中 3 受理成功
            //statusDate受理成功时间
            BigDecimal price = cashRecord.getJSONObject("withdrawCashAmountFormat").getBigDecimal("value").divide(new BigDecimal(100),2,BigDecimal.ROUND_HALF_UP);
            String withdrawOrderId = cashRecord.getString("withdrawOrderId");//唯一标识

            TemuAccountPush temuAccount = new TemuAccountPush();
            temuAccount.setCreateDate(new Date(new Date().getTime()-24*60*60*1000));
            temuAccount.setMallId(mesSys.getMallId());
            temuAccount.setWithdrawOrderId(withdrawOrderId);
            TemuAccountPush temuAccountPush = temuKuaJingService.getTemuAccountPush(temuAccount);
            if(temuAccountPush == null) {
                temuAccountPush = new TemuAccountPush();
            }
            boolean status = false;
            if (temuAccountPush.getId() != null && temuAccountPush.getStatusDate() == null){
                status = true;
            }
            temuAccountPush.setCreateDate(new Date(new Date().getTime()-24*60*60*1000));
            temuAccountPush.setMallId(mesSys.getMallId());
            temuAccountPush.setMallName(mesSys.getMallName());
            temuAccountPush.setFundAccount(fundAccount);
            temuAccountPush.setCreateTime(createTime);
            temuAccountPush.setStatusCode(statusCode);
            if (statusCode==3 && status){
                temuAccountPush.setStatusDate(new Date());
            }
            temuAccountPush.setPrice(price);
            temuAccountPush.setWithdrawOrderId(withdrawOrderId);
            temuKuaJingService.saveOrUpDateTemuAccountPush(temuAccountPush);
        }
    }


}
