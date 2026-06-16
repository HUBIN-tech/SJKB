package com.ruoyi.web.controller.temu;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.excel.AfterSalesRefund;
import com.ruoyi.common.core.domain.excel.YinHeOrder;
import com.ruoyi.common.core.domain.temu.TemuOrder;
import com.ruoyi.common.core.domain.temu.TemuOrderSkuCode;
import com.ruoyi.common.core.domain.temu.TemuOrderUpload;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.mes.TemuOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * temu美国区域订单有关的接口
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/temu/temuOrder")
public class TemuOrderController extends BaseController
{
    @Autowired
    private TemuOrderService temuOrderService;

    @Autowired
    private ISysDeptService sysDeptService;

    @PreAuthorize("@ss.hasPermi('temu:temuOrder:list')")
    @GetMapping("/list")
    public TableDataInfo list(TemuOrder temuOrder)
    {
        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            temuOrder.setUserName(sysDept.getLeader());
        }
        if (sysDept.getParentName().contains("合作商")){
            temuOrder.setSendWarehouseName(sysDept.getDeptName());
        }
        startPage();
        List<TemuOrder> list = temuOrderService.getTemuOrderList(temuOrder);
        return getDataTable(list);
    }


    @GetMapping("/totalNum")
    public AjaxResult totalNum(TemuOrder temuOrder)
    {
        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            temuOrder.setUserName(sysDept.getLeader());
        }
        if (sysDept.getParentName().contains("合作商")){
            temuOrder.setSendWarehouseName(sysDept.getDeptName());
        }
        startPage();
        TemuOrder returntemuOrder = temuOrderService.totalNum(temuOrder);
        return success(returntemuOrder);
    }

    @Log(title = "导出订单信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TemuOrder temuOrder)
    {
        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            temuOrder.setUserName(sysDept.getLeader());
            List<TemuOrderUpload> list = temuOrderService.getTemuOrderUploadList(temuOrder);
            ExcelUtil<TemuOrderUpload> util = new ExcelUtil<TemuOrderUpload>(TemuOrderUpload.class);
            util.exportExcel(response, list, "订单信息");
            return;
        }
        if (sysDept.getParentName().contains("合作商")){
            return;
        }
        List<TemuOrder> list = temuOrderService.getTemuOrderListByCarr(temuOrder);
        ExcelUtil<TemuOrder> util = new ExcelUtil<TemuOrder>(TemuOrder.class);
        util.exportExcel(response, list, "订单信息");
    }


    @PreAuthorize("@ss.hasPermi('temu:temuOrder:skuCodeList')")
    @GetMapping("/skuCodeList")
    public TableDataInfo skuCodeList(TemuOrder temuOrder)
    {
        startPage();
        List<TemuOrder> list = temuOrderService.getSkuCodeList(temuOrder);
        return getDataTable(list);
    }


    @PreAuthorize("@ss.hasPermi('temu:temuOrder:shopList')")
    @GetMapping("/shopList")
    public TableDataInfo shopList(TemuOrder temuOrder)
    {
        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            temuOrder.setUserName(sysDept.getLeader());
        }
        if (sysDept.getParentName().contains("合作商")){
            temuOrder.setSendWarehouseName(sysDept.getDeptName());
        }
        startPage();
        List<TemuOrder> list = temuOrderService.getTemuOrderShopList(temuOrder);
        return getDataTable(list);
    }

    @Log(title = "订单利润导入", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('temu:temuOrder:import')")
    @PostMapping("/importData")
    @Transactional
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        int num = 0;
        int subjectNum = 0;

        ExcelUtil<AfterSalesRefund> util = new ExcelUtil<AfterSalesRefund>(AfterSalesRefund.class);
        List<AfterSalesRefund> transaction = util.importExcel(file.getInputStream(),"结算");
        num = transaction.size();
        for (AfterSalesRefund afterSalesRefund : transaction){
            String result = afterSalesRefund.getOrderSn();
            if (result.contains("-D0")){
                String toRemove = "-D0";
                int index = result.indexOf(toRemove);
                result = result.substring(0, index);
            }
            if (afterSalesRefund.getOrderType().equals("销售回款")){
                temuOrderService.updateTransaction(result,afterSalesRefund.getPayPrice());
            }
            if (afterSalesRefund.getOrderType().equals("销售冲回")){//判断带有-D0
                if (afterSalesRefund.getPayPrice().abs().compareTo(BigDecimal.ZERO) > 0){
                    temuOrderService.updateAfterSales(result,afterSalesRefund.getPayPrice().abs());
                }
            }
            if (afterSalesRefund.getOrderType().equals("运费回款")){
                temuOrderService.updateFreightRevenue(result,afterSalesRefund.getPayPrice());
            }
            if (afterSalesRefund.getOrderType().equals("运费冲回")){
                temuOrderService.updateFreightRefund(result,afterSalesRefund.getPayPrice().abs());
            }
            subjectNum = subjectNum +1;
        }

        return success("执行完成：共"+num+"条数据,其中成功导入"+subjectNum+"条数据");
    }

    @Log(title = "订单利润导入", businessType = BusinessType.IMPORT)
    @PostMapping("/imporTemuOrderSkuCode")
    @Transactional
    public AjaxResult imporTemuOrderSkuCode(MultipartFile file, boolean updateSupport) throws Exception
    {
        int num = 0;
        int subjectNum = 0;

        ExcelUtil<TemuOrderSkuCode> util = new ExcelUtil<TemuOrderSkuCode>(TemuOrderSkuCode.class);
        List<TemuOrderSkuCode> transaction = util.importExcel(file.getInputStream());
        num = transaction.size();
        for (TemuOrderSkuCode temuOrderSkuCode : transaction){
            temuOrderService.insertTemuOrderSkuCode(temuOrderSkuCode);
            subjectNum = subjectNum +1;
        }
        return success("执行完成：共"+num+"条数据,其中成功导入"+subjectNum+"条数据");
    }


    @Log(title = "银河成本导入", businessType = BusinessType.IMPORT)
    @PostMapping("/importYinHeOrder")
    @Transactional
    public AjaxResult importYinHeOrder(MultipartFile file, boolean updateSupport) throws Exception
    {
        int num = 0;
        int subjectNum = 0;

        ExcelUtil<YinHeOrder> util = new ExcelUtil<YinHeOrder>(YinHeOrder.class);
        List<YinHeOrder> yinHeOrders = util.importExcel(file.getInputStream(),"订单资金详情数据");
        num = yinHeOrders.size();
        for (YinHeOrder yinHeOrder : yinHeOrders){
            String parOrderSn = yinHeOrder.getParOrderSn();
            String mappingEncoding = yinHeOrder.getMappingEncoding();
            BigDecimal orderPrice = yinHeOrder.getOrderPrice();
            if (parOrderSn != null && orderPrice != null){
                orderPrice = orderPrice.multiply(new BigDecimal(7.1)).setScale(2, RoundingMode.HALF_UP);
                BigDecimal lastDigit = orderPrice.remainder(new BigDecimal("10"));//个位数和小数部分
                if (lastDigit.compareTo(new BigDecimal(7.5)) > 0){//比7.5大 个位数 进十位数
                    orderPrice = orderPrice.subtract(lastDigit).add(new BigDecimal(10));
                }
                else if (lastDigit.compareTo(new BigDecimal(2.5))  > 0){//比2.5大 没7.5大 个位数为 5
                    orderPrice = orderPrice.subtract(lastDigit).add(new BigDecimal(5));
                }
                else if (lastDigit.compareTo(new BigDecimal(2.5))  <= 0){//没2.5大 个位数为0
                    orderPrice = orderPrice.subtract(lastDigit);
                }
//                BigDecimal cost = orderPrice;
                temuOrderService.updateCost(parOrderSn,orderPrice,mappingEncoding);
            }
            subjectNum = subjectNum +1;
        }

        return success("执行完成：共"+num+"条数据,其中成功导入"+subjectNum+"条数据");
    }


    /**
     * 修改保存角色
     */
    @PreAuthorize("@ss.hasPermi('temu:temuOrder:updateScope')")
    @Log(title = "修改cost", businessType = BusinessType.UPDATE)
    @PostMapping("/updateScope")
    public AjaxResult updateScope(TemuOrder selOrder)
    {
        if (selOrder.getCost() == null){
            return error("请输入具体数值");
        }
        TemuOrder temuOrder = temuOrderService.getTemuOrder(selOrder);
        temuOrder.setCost(selOrder.getCost());
        Integer num = temuOrderService.saveOrUpdate(temuOrder);
        if (num > 0)
        {
            return success();
        }
        return error("修改失败，请联系管理员");
    }



    /**
     * 修改库存数
     */
//    @PreAuthorize("@ss.hasPermi('temu:temuOrder:updateskuCodeNum')")
    @Log(title = "修改cost", businessType = BusinessType.UPDATE)
    @PostMapping("/updateskuCodeNum")
    public AjaxResult updateskuCodeNum(TemuOrderSkuCode temuOrderSkuCode)
    {
        if (temuOrderSkuCode.getNum() == null){
            return error("请输入具体数值");
        }
        TemuOrderSkuCode uptemuOrderSkuCode = temuOrderService.getTemuOrderSkuCode(temuOrderSkuCode);
        if (uptemuOrderSkuCode == null  || uptemuOrderSkuCode.getId() == null){
            uptemuOrderSkuCode = new TemuOrderSkuCode();
            uptemuOrderSkuCode.setExtCode(temuOrderSkuCode.getExtCode());
            uptemuOrderSkuCode.setOriginalSpecName(temuOrderSkuCode.getOriginalSpecName());
        }
        uptemuOrderSkuCode.setNum(temuOrderSkuCode.getNum());
        Integer num = temuOrderService.saveOrUpdateTemuOrderSkuCode(uptemuOrderSkuCode);
        if (num > 0)
        {
            return success();
        }
        return error("修改失败，请联系管理员");
    }

    /**
     * 修改保存角色
     */
    @PreAuthorize("@ss.hasPermi('temu:temuOrder:updateExtraPrice')")
    @Log(title = "修改cost", businessType = BusinessType.UPDATE)
    @PostMapping("/updateExtraPrice")
    public AjaxResult updateExtraPrice(TemuOrder selOrder)
    {
        if (selOrder.getExtraPrice() == null){
            return error("请输入具体数值");
        }
        TemuOrder temuOrder = temuOrderService.getTemuOrder(selOrder);
        temuOrder.setExtraPrice(selOrder.getExtraPrice());
        Integer num = temuOrderService.saveOrUpdate(temuOrder);
        if (num > 0)
        {
            return success();
        }
        return error("修改失败，请联系管理员");
    }


    /**
     * 获取货号库存详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(temuOrderService.selectTemuOrderSkuCodeById(id));
    }

    /**
     * 新增货号库存
     */
    @Log(title = "货号库存", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TemuOrderSkuCode temuOrderSkuCode)
    {
        return toAjax(temuOrderService.insertTemuOrderSkuCode(temuOrderSkuCode));
    }

    /**
     * 修改货号库存
     */
    @Log(title = "货号库存", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TemuOrderSkuCode temuOrderSkuCode)
    {
        return toAjax(temuOrderService.updateTemuOrderSkuCode(temuOrderSkuCode));
    }

    /**
     * 删除货号库存
     */
    @Log(title = "货号库存", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(temuOrderService.deleteTemuOrderSkuCodeByIds(ids));
    }


}
