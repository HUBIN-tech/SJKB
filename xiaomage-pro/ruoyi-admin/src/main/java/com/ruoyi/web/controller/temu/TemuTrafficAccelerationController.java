package com.ruoyi.web.controller.temu;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.mes.*;
import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.domain.temu.TemuTrafficAcceleration;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.web.temuUtils;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.Temu.TemuTrafficAccelerationService;
import com.ruoyi.system.service.mes.MesSysService;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import org.springframework.security.access.prepost.PreAuthorize;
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

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2026-04-11
 */
@RestController
@RequestMapping("/temu/traffic")
public class TemuTrafficAccelerationController extends BaseController
{
    @Autowired
    private TemuTrafficAccelerationService temuTrafficAccelerationService;

    @Autowired
    private MesSysService mesSysService;

    @Autowired
    private TemuOperRecordService temuOperRecordService;

    @Autowired
    private ISysDeptService sysDeptService;
    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:acceleration:list')")
    @GetMapping("/list")
    public TableDataInfo list(TemuTrafficAcceleration temuTrafficAcceleration)
    {
        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            temuTrafficAcceleration.setStatusRemark(sysDept.getLeader());
        }
        startPage();
        List<TemuTrafficAcceleration> list = temuTrafficAccelerationService.selectTemuTrafficAccelerationList(temuTrafficAcceleration);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:acceleration:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TemuTrafficAcceleration temuTrafficAcceleration)
    {
        List<TemuTrafficAcceleration> list = temuTrafficAccelerationService.selectTemuTrafficAccelerationList(temuTrafficAcceleration);
        ExcelUtil<TemuTrafficAcceleration> util = new ExcelUtil<TemuTrafficAcceleration>(TemuTrafficAcceleration.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:acceleration:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(temuTrafficAccelerationService.selectTemuTrafficAccelerationById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:acceleration:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TemuTrafficAcceleration temuTrafficAcceleration)
    {
        return toAjax(temuTrafficAccelerationService.insertTemuTrafficAcceleration(temuTrafficAcceleration));
    }

    /**
     * 修改【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:acceleration:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TemuTrafficAcceleration temuTrafficAcceleration)
    {
        return toAjax(temuTrafficAccelerationService.updateTemuTrafficAcceleration(temuTrafficAcceleration));
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:acceleration:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(temuTrafficAccelerationService.deleteTemuTrafficAccelerationByIds(ids));
    }


    /**
     *  上新生命周期
     * @param receiveVo
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temu:addTemuTraffic')")
    @GetMapping("/addTemuTraffic")
    public AjaxResult addTemuTraffic(ReceiveVo receiveVo,Long userId, HttpServletRequest request) {
        Map<String,Object> returnMap =new HashMap<>();
        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0) {
            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
            for (MesSys mesSys : list) {
                TemuOperRecord temuOperRecord = new TemuOperRecord();
                temuOperRecord.setCreateTime(new Date());
                temuOperRecord.setCreateBy(String.valueOf(userId));
                temuOperRecord.setStatus(0);
                temuOperRecord.setMallName(mesSys.getMallName());
                temuOperRecord.setTitle("获取已发布SPU数据.");


                List<Integer> secondarySelectStatusList = new ArrayList<>();
                secondarySelectStatusList.add(12);
                JSONObject json = temuUtils.searchForSemiSupplierByType(mesSys.getVal(), mesSys.getMallId(), 1, 10,secondarySelectStatusList);
                if (json.getString("success") == null || !json.getString("success").equals("true")) {
                    return error(mesSys.getMallName()+"执行异常！");
                }
                Date date = new Date();
                Integer total =  json.getJSONObject("result").getInteger("total");
                temuOperRecord.setDataNum(total);
                temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                int completeNum = 0;
                int k = 1;
                while (k * 100 < total+100) {
                    json = temuUtils.searchForSemiSupplierByType(mesSys.getVal(),mesSys.getMallId(), k, 100,secondarySelectStatusList);
                    if (json.getString("success") == null || !json.getString("success").equals("true")) {
                        temuOperRecord.setStatus(2);
                        temuOperRecord.setCompleteNum(completeNum);
                        temuOperRecord.setCompleteTime(new Date());
                        temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                        return error(mesSys.getMallName()+"执行异常！");
                    }
                    JSONArray dataList = json.getJSONObject("result").getJSONArray("dataList");
                    for (int i = 0; i < dataList.size(); i++) {
                        BigInteger spuId = dataList.getJSONObject(i).getBigInteger("productId");
                        JSONObject skcList = dataList.getJSONObject(i).getJSONArray("skcList").getJSONObject(0);
                        String extCode = skcList.getString("extCode");
                        TemuTrafficAcceleration  temuTrafficAcceleration = new TemuTrafficAcceleration();
                        temuTrafficAcceleration.setMallId(mesSys.getMallId());
                        temuTrafficAcceleration.setMallName(mesSys.getMallName());
                        temuTrafficAcceleration.setExtCode(extCode);
                        temuTrafficAcceleration.setStatus(1);
                        temuTrafficAcceleration.setSpuId(spuId);
                        temuTrafficAcceleration.setAddDate(date);
                        temuTrafficAccelerationService.insertTemuTrafficAcceleration(temuTrafficAcceleration);
                        completeNum = completeNum + 1;
                    }
                    k++;
                }
                temuOperRecord.setStatus(1);
                temuOperRecord.setCompleteNum(completeNum);
                temuOperRecord.setCompleteTime(new Date());
                temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);

            }
        }
        return success("执行成功！");
    }


    /**
     * 一键流量加速
     */
    @PreAuthorize("@ss.hasPermi('system:acceleration:oneKeyAddSpeed')")
    @GetMapping("/oneKeyAddSpeed")
    public AjaxResult oneKeyAddSpeed(TemuTrafficAcceleration temuTrafficAcceleration,Long userId) {
        if (temuTrafficAcceleration.getMallName()== null || "".equals(temuTrafficAcceleration.getMallName())) {
            return error("请选择店铺！");
        }

        if (temuTrafficAcceleration.getUpPrice()== null || "".equals(temuTrafficAcceleration.getUpUser())) {
            return error("请选择要修改的金额！");
        }
        BigDecimal upPrice = temuTrafficAcceleration.getUpPrice();
        temuTrafficAcceleration.setUpPrice(null);
        MesSys mesSys = mesSysService.selectMesSysByMallName(temuTrafficAcceleration.getMallName());
        temuTrafficAcceleration.setStatus(1);// 1：未执行 2：查不到 3：改价不符合 4：执行失败 8：已完成
        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            temuTrafficAcceleration.setStatusRemark(sysDept.getLeader());
        }
        List<TemuTrafficAcceleration> temuTrafficAccelerationsList = temuTrafficAccelerationService.selectTemuTrafficAccelerationList(temuTrafficAcceleration);
        TemuOperRecord temuOperRecord = new TemuOperRecord();
        temuOperRecord.setCreateTime(new Date());
        temuOperRecord.setCreateBy(String.valueOf(userId));
        temuOperRecord.setStatus(0);
        temuOperRecord.setMallName(mesSys.getMallName());
        temuOperRecord.setTitle("流量加速.");
        temuOperRecord.setDataNum(temuTrafficAccelerationsList.size());
        temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
        int completeNum = 0;
        for (TemuTrafficAcceleration temuTrafficAccelerations : temuTrafficAccelerationsList) {
            int retryCount = 0;       // 重试计数器
            int maxRetry = 20;         // 最大重试10次
            boolean success = false;  // 执行成功标记

            List<BigInteger> productIdList = new ArrayList<>();
            productIdList.add(temuTrafficAccelerations.getSpuId());
            JSONObject json = new JSONObject();
            int timeOut = 0;
            while (retryCount < maxRetry && !success) {
                json = temuUtils.flowAnalysisList(mesSys.getAgentsellerUsVal(), mesSys.getMallId(), 1, 10,productIdList);
                if (json.getString("success") == null || !json.getString("success").equals("true")) {
                    if (json.getString("error_msg") != null && json.getString("error_msg").contains("Timeout")){
                        if (timeOut >= 7){
                            temuOperRecord.setStatus(2);
                            temuOperRecord.setCompleteNum(completeNum);
                            temuOperRecord.setCompleteTime(new Date());
                            temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                            return error("网络超时,请稍后再试！");
                        }
                        if (timeOut == 0){
                            try {
                                Thread.sleep(4000);
                            } catch (Exception e) {
                                continue;
                            }
                        }
                        if (timeOut >= 1){
                            try {
                                Thread.sleep(4000L*timeOut);
                            } catch (Exception e) {
                                continue;
                            }
                        }
                        timeOut++;
                    }
                    retryCount++;
                    continue;
                }
                try {
                    Thread.sleep(1500);
                } catch (Exception e) {
                   continue;
                }
                success = true; // 执行成功，退出重试循环
                timeOut = 0;
                retryCount = 0;
            }
            if (!success) {
                TemuTrafficAcceleration updateTemuTrafficAcceleration = new TemuTrafficAcceleration();
                updateTemuTrafficAcceleration.setId(temuTrafficAccelerations.getId());
                updateTemuTrafficAcceleration.setStatus(1);
                updateTemuTrafficAcceleration.setUpPrice(upPrice);
                updateTemuTrafficAcceleration.setUpUser(String.valueOf(userId));
                updateTemuTrafficAcceleration.setStatusRemark("查询token失效1");
                temuTrafficAccelerationService.updateTemuTrafficAcceleration(updateTemuTrafficAcceleration);
                mesSys = mesSysService.selectMesSysByMallName(temuTrafficAcceleration.getMallName());
               continue;
            }


            Integer total =  json.getJSONObject("result").getInteger("total");
            if (total == null || total == 0) {
                TemuTrafficAcceleration updateTemuTrafficAcceleration = new TemuTrafficAcceleration();
                updateTemuTrafficAcceleration.setId(temuTrafficAccelerations.getId());
                updateTemuTrafficAcceleration.setStatus(2);
                updateTemuTrafficAcceleration.setUpPrice(upPrice);
                updateTemuTrafficAcceleration.setUpUser(String.valueOf(userId));
                updateTemuTrafficAcceleration.setStatusRemark("此SPU暂不需要流量加速");
                temuTrafficAccelerationService.updateTemuTrafficAcceleration(updateTemuTrafficAcceleration);
                continue;
            }
            JSONObject jsonObject = json.getJSONObject("result").getJSONArray("pageItems").getJSONObject(0);
            BigInteger productId = jsonObject.getBigInteger("productId");

            BigInteger flowGrowStatus = jsonObject.getBigInteger("flowGrowStatus");
            if (flowGrowStatus == null || flowGrowStatus.equals(BigInteger.ONE)){
                TemuTrafficAcceleration updateTemuTrafficAcceleration = new TemuTrafficAcceleration();
                updateTemuTrafficAcceleration.setId(temuTrafficAccelerations.getId());
                updateTemuTrafficAcceleration.setStatus(2);
                updateTemuTrafficAcceleration.setUpPrice(upPrice);
                updateTemuTrafficAcceleration.setUpUser(String.valueOf(userId));
                updateTemuTrafficAcceleration.setStatusRemark("此SPU已加速");
                temuTrafficAccelerationService.updateTemuTrafficAcceleration(updateTemuTrafficAcceleration);
                continue;
            }
            BigInteger siteId = jsonObject.getBigInteger("siteId");
            Boolean maxSwitch = false;

            JSONObject IncreaseFlowPriceInfoJson = new JSONObject();
            success = false;  // 执行成功标记
            while (retryCount < maxRetry && !success) {
                IncreaseFlowPriceInfoJson = temuUtils.queryIncreaseFlowPriceInfo(mesSys.getAgentsellerUsVal(), mesSys.getMallId(), productId, siteId,maxSwitch);
                if (IncreaseFlowPriceInfoJson.getString("success") == null || !IncreaseFlowPriceInfoJson.getString("success").equals("true")) {
                    retryCount++;
                    continue;
                }
                success = true; // 执行成功，退出重试循环
                retryCount = 0;
            }
            if (!success) {
                TemuTrafficAcceleration updateTemuTrafficAcceleration = new TemuTrafficAcceleration();
                updateTemuTrafficAcceleration.setId(temuTrafficAccelerations.getId());
                updateTemuTrafficAcceleration.setStatus(1);
                updateTemuTrafficAcceleration.setUpPrice(upPrice);
                updateTemuTrafficAcceleration.setUpUser(String.valueOf(userId));
                updateTemuTrafficAcceleration.setStatusRemark("查询token失效2");
                temuTrafficAccelerationService.updateTemuTrafficAcceleration(updateTemuTrafficAcceleration);
                continue;
            }


            List<Map<String,Object>> skuPriceList = new ArrayList<>();
            List<Map<String,Object>> nextSkuPriceList = new ArrayList<>();
            Boolean conStatus = false;
            JSONArray skcList = IncreaseFlowPriceInfoJson.getJSONObject("result").getJSONArray("skcList");
            for (int n = 0; n < skcList.size(); n++) {
                JSONArray skuList = skcList.getJSONObject(n).getJSONArray("skuList");
                for (int i = 0; i < skuList.size(); i++) {
                    BigInteger targetSupplierPrice = (upPrice.multiply(new BigDecimal(100))).toBigInteger();
                    if(skuList.getJSONObject(i).getBigInteger("superFlowSupplierPrice").compareTo(targetSupplierPrice)<0){
                        TemuTrafficAcceleration updateTemuTrafficAcceleration = new TemuTrafficAcceleration();
                        updateTemuTrafficAcceleration.setId(temuTrafficAccelerations.getId());
                        updateTemuTrafficAcceleration.setStatus(3);
                        updateTemuTrafficAcceleration.setUpPrice(upPrice);
                        updateTemuTrafficAcceleration.setUpUser(String.valueOf(userId));
                        updateTemuTrafficAcceleration.setStatusRemark("价格过高,不能进行改价加速");
                        temuTrafficAccelerationService.updateTemuTrafficAcceleration(updateTemuTrafficAcceleration);
                        conStatus = true;
                        break;
                    }
                    Map<String,Object> skuPriceMap = new HashMap<>();
                    Map<String,Object> newSkuPriceMap = new HashMap<>();
                    BigInteger productSkuId = skuList.getJSONObject(i).getBigInteger("productSkuId");
                    BigInteger supplierPrice = skuList.getJSONObject(i).getBigInteger("supplierPrice");
                    BigInteger preSupplierPrice = skuList.getJSONObject(i).getBigInteger("supplierPrice");
                    String currencyType = skuList.getJSONObject(i).getString("currencyType");

                    skuPriceMap.put("productSkuId",productSkuId);
                    skuPriceMap.put("supplierPrice",supplierPrice);
                    skuPriceMap.put("preSupplierPrice",preSupplierPrice);
                    skuPriceMap.put("currencyType",currencyType);
                    skuPriceMap.put("targetSupplierPrice",targetSupplierPrice);
                    skuPriceList.add(skuPriceMap);
                    newSkuPriceMap.put("productSkuId",productSkuId);
                    newSkuPriceMap.put("targetSupplierPrice",targetSupplierPrice);
                    newSkuPriceMap.put("supplierPrice",targetSupplierPrice);
                    newSkuPriceMap.put("preSupplierPrice",preSupplierPrice);
                    newSkuPriceMap.put("currencyType",currencyType);
                    nextSkuPriceList.add(newSkuPriceMap);
                }
            }

            if (conStatus){
                continue;
            }


            JSONObject queryFlowPredByPrice = new JSONObject();
            success = false;  // 执行成功标记
            while (retryCount < maxRetry && !success) {
                queryFlowPredByPrice = temuUtils.queryFlowPredByPrice(mesSys.getAgentsellerUsVal(), mesSys.getMallId(), productId, siteId,skuPriceList);
                if (queryFlowPredByPrice.getString("success") == null || !queryFlowPredByPrice.getString("success").equals("true")) {
                    retryCount++;
                    continue;
                }
                success = true; // 执行成功，退出重试循环
                retryCount = 0;
            }
            if (!success) {
                TemuTrafficAcceleration updateTemuTrafficAcceleration = new TemuTrafficAcceleration();
                updateTemuTrafficAcceleration.setId(temuTrafficAccelerations.getId());
                updateTemuTrafficAcceleration.setStatus(1);
                updateTemuTrafficAcceleration.setUpPrice(upPrice);
                updateTemuTrafficAcceleration.setUpUser(String.valueOf(userId));
                updateTemuTrafficAcceleration.setStatusRemark("查询token失效3");
                temuTrafficAccelerationService.updateTemuTrafficAcceleration(updateTemuTrafficAcceleration);
                continue;
            }


            JSONObject submitIncreaseFlowPriceInfo = new JSONObject();
            success = false;  // 执行成功标记
            while (retryCount < maxRetry && !success) {
                submitIncreaseFlowPriceInfo = temuUtils.submitIncreaseFlowPriceInfo(mesSys.getAgentsellerUsVal(), mesSys.getMallId(), productId, siteId,nextSkuPriceList,7,4,false,false);
                if (submitIncreaseFlowPriceInfo.getString("success") == null || !submitIncreaseFlowPriceInfo.getString("success").equals("true")) {
                    retryCount++;
                    continue;
                }
                success = true; // 执行成功，退出重试循环
                retryCount = 0;
            }
            if (!success) {
                TemuTrafficAcceleration updateTemuTrafficAcceleration = new TemuTrafficAcceleration();
                updateTemuTrafficAcceleration.setId(temuTrafficAccelerations.getId());
                updateTemuTrafficAcceleration.setStatus(1);
                updateTemuTrafficAcceleration.setUpPrice(upPrice);
                updateTemuTrafficAcceleration.setUpUser(String.valueOf(userId));
                updateTemuTrafficAcceleration.setStatusRemark("查询token失效4");
                temuTrafficAccelerationService.updateTemuTrafficAcceleration(updateTemuTrafficAcceleration);
                continue;
            }




            String submitResMsg = submitIncreaseFlowPriceInfo.getJSONObject("result").getString("submitResMsg");
            Integer submitRes = submitIncreaseFlowPriceInfo.getJSONObject("result").getInteger("submitRes");
            TemuTrafficAcceleration updateTemuTrafficAcceleration = new TemuTrafficAcceleration();
            updateTemuTrafficAcceleration.setId(temuTrafficAccelerations.getId());
            if (submitRes == 1){
                updateTemuTrafficAcceleration.setStatus(8);
            }else {
                updateTemuTrafficAcceleration.setStatus(4);
            }
            updateTemuTrafficAcceleration.setStatusRemark(submitResMsg);
            completeNum = completeNum + 1;
            updateTemuTrafficAcceleration.setUpPrice(upPrice);
            updateTemuTrafficAcceleration.setUpUser(String.valueOf(userId));
            temuTrafficAccelerationService.updateTemuTrafficAcceleration(updateTemuTrafficAcceleration);
        }
        temuOperRecord.setStatus(1);
        temuOperRecord.setCompleteNum(completeNum);
        temuOperRecord.setCompleteTime(new Date());
        temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
        return success("执行成功！");
    }
}


