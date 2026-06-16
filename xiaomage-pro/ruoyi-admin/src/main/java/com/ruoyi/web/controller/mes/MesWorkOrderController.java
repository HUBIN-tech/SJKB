package com.ruoyi.web.controller.mes;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.mes.MesSys;
import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.MimeTypeUtils;
import com.ruoyi.common.utils.web.temuUtils;
import com.ruoyi.system.domain.mes.MesWorkOrder;
import com.ruoyi.system.service.mes.MesSysService;
import com.ruoyi.system.service.mes.MesWorkOrderService;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2025-12-29
 */
@RestController
@RequestMapping("/mes/workOrder")
public class MesWorkOrderController extends BaseController
{
    @Autowired
    private MesWorkOrderService mesWorkOrderService;

    @Autowired
    private MesSysService mesSysService;

    @Autowired
    private TemuOperRecordService temuOperRecordService;

    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(MesWorkOrder mesWorkOrder)
    {
        startPage();
        List<MesWorkOrder> list = mesWorkOrderService.selectMesWorkOrderList(mesWorkOrder);
        return getDataTable(list);
    }


    /**
     * 上传图片
     */
    @Log(title = "上传图片", businessType = BusinessType.UPDATE)
    @PostMapping("/uploadImgs")
    public AjaxResult uploadImg(@RequestParam("file") MultipartFile file) throws Exception
    {
        if (!file.isEmpty())
        {
            String avatar = FileUploadUtils.upload(RuoYiConfig.getUploadPath(), file, MimeTypeUtils.IMAGE_EXTENSION, false);
            {
                AjaxResult ajax = AjaxResult.success();
                ajax.put("imgUrl", avatar);
                return ajax;
            }
        }
        return error("上传图片异常，请联系管理员");
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MesWorkOrder mesWorkOrder)
    {
        List<MesWorkOrder> list = mesWorkOrderService.selectMesWorkOrderList(mesWorkOrder);
        ExcelUtil<MesWorkOrder> util = new ExcelUtil<MesWorkOrder>(MesWorkOrder.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mesWorkOrderService.selectMesWorkOrderById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:order:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesWorkOrder mesWorkOrder)
    {
        return toAjax(mesWorkOrderService.insertMesWorkOrder(mesWorkOrder));
    }

    /**
     * 修改【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:order:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesWorkOrder mesWorkOrder)
    {
        return toAjax(mesWorkOrderService.updateMesWorkOrder(mesWorkOrder));
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('system:order:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesWorkOrderService.deleteMesWorkOrderByIds(ids));
    }

    /**
     * 修改保存角色
     */
    @Log(title = "修改单元格", businessType = BusinessType.UPDATE)
    @PostMapping("/updateScope")
    public AjaxResult updateScope(MesWorkOrder mesWorkOrder)
    {
        if (mesWorkOrder.getProblem() == null){
            return error("请输入具体信息");
        }
        MesWorkOrder oldWorkOrder = mesWorkOrderService.selectMesWorkOrderById(mesWorkOrder.getId());
        oldWorkOrder.setProblem(mesWorkOrder.getProblem());
        oldWorkOrder.setStatus(1);
        oldWorkOrder.setFinshTime(new Date());
        Integer num = mesWorkOrderService.updateMesWorkOrder(oldWorkOrder);
        if (num > 0)
        {
            return success();
        }
        return error("修改失败，请联系管理员");
    }


    /**
     * 抓取工单
     */
    @GetMapping("/getMesWorkOrder")
    public void getMesWorkOrder(HttpServletRequest request)
    {
        Map<String,Object> returnMap =new HashMap<>();
//        if(receiveVo.getIds()!=null && receiveVo.getIds().length>0) {
//            List<MesSys> list = mesSysService.getMesSysList(receiveVo.getIds());
//            for (MesSys mesSys : list) {
        MesSys mesSys = mesSysService.getMesSys(Long.valueOf("165"));
        String cookie = mesSys.getVal();
                TemuOperRecord temuOperRecord = new TemuOperRecord();
                temuOperRecord.setCreateTime(new Date());
                temuOperRecord.setCreateBy("1");
                temuOperRecord.setStatus(0);
                temuOperRecord.setMallName(mesSys.getMallName());
                temuOperRecord.setTitle("获取银河工单信息.");

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

                LocalDateTime now = LocalDateTime.now();
                // 30天前 + 固定时分秒（00:00:00）
                LocalDateTime thirtyDaysAgoZero = now.minusDays(29)
                        .withHour(0)    // 小时设为0
                        .withMinute(0)  // 分钟设为0
                        .withSecond(0)  // 秒设为0
                        .withNano(0);   // 纳秒设为0（可选，避免毫秒干扰）

                String thirtyDaysAgoStr = thirtyDaysAgoZero.format(formatter);
                LocalDateTime today = now.minusDays(0)
                    .withHour(23)    // 小时设为0
                    .withMinute(59)  // 分钟设为0
                    .withSecond(59)  // 秒设为0
                    .withNano(0);   // 纳秒设为0（可选，避免毫秒干扰）
                String nowDate = today.format(formatter);
                int comNum = 0;
                JSONObject json = temuUtils.tradeOrderPage(cookie,1,1,thirtyDaysAgoStr,nowDate,null,1,20,3,false,null,2);
                if(!json.getString("successful").equals("true") ) {
                    return ;
                }
                Integer total =  json.getJSONObject("data").getInteger("total");
                temuOperRecord.setDataNum(total);
                temuOperRecord = temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);
                int k = 1;
                while (k * 20 < total+20) {
                    json = temuUtils.tradeOrderPage(cookie,1,1,thirtyDaysAgoStr,nowDate,null,k,20,3,false,null,2);
                    if(!json.getString("successful").equals("true") ) {
                        k++;
                        continue;
                    }
                    JSONObject data = json.getJSONObject("data");
                    JSONArray records = data.getJSONArray("records");
                    for (int i = 0; i < records.size(); i++) {
                        String orderNo= records.getJSONObject(i).getString("sourcePlatformOid");
                        String mallName = records.getJSONObject(i).getString("platformShopName");
                        String pushTime  = records.getJSONObject(i).getString("pushTime");
                        String rejectReason = records.getJSONObject(i).getString("rejectReason");
                        String id = records.getJSONObject(i).getString("id");
                        JSONObject orderPage = temuUtils.orderPage(cookie,id);
                        if(!orderPage.getString("successful").equals("true") ) {
                            continue;
                        }
                        JSONArray orderGoodsData = orderPage.getJSONArray("data");
                        for (int j = 0; j < orderGoodsData.size(); j++) {
                            String platformSkcCode = orderGoodsData.getJSONObject(j).getString("platformSkcCode");
                            String mappingSkuCode = orderGoodsData.getJSONObject(j).getString("mappingSkuCode");
                            String skuImage = orderGoodsData.getJSONObject(j).getString("skuImage");
                            String specification = orderGoodsData.getJSONObject(j).getString("specification");
                            String childId = orderGoodsData.getJSONObject(j).getString("id");

                            LocalDate localDate = LocalDate.parse(pushTime, formatter);
                            // 2. 转为传统java.util.Date（指定东八区，避免时区偏差）
                            Date date = Date.from(localDate.atStartOfDay(ZoneId.of("Asia/Shanghai")).toInstant());
                            MesSys selMesSys = new MesSys();
                            selMesSys.setMallName(mallName);

                            MesWorkOrder mesWorkOrder = new MesWorkOrder();
                            mesWorkOrder.setOrderNo(orderNo);
                            mesWorkOrder.setMallName(mallName);
                            mesWorkOrder.setRemark(rejectReason);
                            mesWorkOrder.setMappingCode(mappingSkuCode);
                            mesWorkOrder.setImg(skuImage);
                            mesWorkOrder.setCodeNo(platformSkcCode);
                            mesWorkOrder.setChildId(childId);
                            mesWorkOrder.setShipmentNo(specification);
                            mesWorkOrder.setCreateTime(date);

                            List<MesSys> mesSysList = mesSysService.selectMesSysList(selMesSys);
                            if (mesSysList != null && mesSysList.size() > 0) {
                                mesSys = mesSysList.get(0);
                                mesWorkOrder.setAssigner(mesSys.getLeader());
                            }
                            mesWorkOrderService.insertMesWorkOrder(mesWorkOrder);
                        }
                        comNum = comNum + 1;
                    }
                    k++;
                }

                temuOperRecord.setStatus(1);
                temuOperRecord.setCompleteNum(comNum);
                temuOperRecord.setCompleteTime(new Date());
                temuOperRecordService.saveOrUpdateTemuOperRecord(temuOperRecord);

//            }
//        }

    }


}
