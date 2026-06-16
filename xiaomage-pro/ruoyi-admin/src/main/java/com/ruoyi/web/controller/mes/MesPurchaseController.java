package com.ruoyi.web.controller.mes;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.mes.MesPurchase;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.mes.MesPurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * temu采购明细表有关的接口
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/mes/purchase")
public class MesPurchaseController  extends BaseController
{

    @Autowired
    private MesPurchaseService mesPurchaseService;

//    @PreAuthorize("@ss.hasPermi('mes:purchase:list')")
    @GetMapping("/list")
    public TableDataInfo list(MesPurchase mesPurchase)
    {
        startPage();
        List<MesPurchase> list = mesPurchaseService.getList(mesPurchase);
        return getDataTable(list);
    }

    /**
     * 新增采购明细
     */
    @Log(title = "采购", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody MesPurchase mesPurchase)
    {
        mesPurchase.setPurchaseUser(getUsername());
        return toAjax(mesPurchaseService.insertMesPurchase(mesPurchase));
    }

    /**
     * 修改采购明细
     */
    @Log(title = "采购", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody MesPurchase mesPurchase)
    {
        return toAjax(mesPurchaseService.updateMesPurchase(mesPurchase));
    }

    /**
     * 根据用户编号获取详细信息
     */
    @GetMapping(value = { "/", "/{id}" })
    public AjaxResult getInfo(@PathVariable(value = "id", required = false) Long id)
    {
        AjaxResult ajax = AjaxResult.success();
        if (StringUtils.isNotNull(id))
        {
            MesPurchase mesPurchase = mesPurchaseService.selectMesPurchaseById(id);
            ajax.put(AjaxResult.DATA_TAG, mesPurchase);
            ajax.put("typeName", mesPurchase.getTypeName());
            ajax.put("supplierName", mesPurchase.getSupplierName());
            ajax.put("materialName", mesPurchase.getMaterialName());
            ajax.put("specsName", mesPurchase.getSpecsName());
            ajax.put("unitName", mesPurchase.getUnitName());
        }
        //只是单页面  需不需要再加表待定
        List<MesPurchase> typeName = mesPurchaseService.getTypeName();
        List<MesPurchase> project = mesPurchaseService.getProject();
        List<MesPurchase> supplierName = mesPurchaseService.getSupplierName();
        List<MesPurchase> materialName = mesPurchaseService.getMaterialName(null);
        List<MesPurchase> specsName = mesPurchaseService.getSpecsName(null);
        List<MesPurchase> unitName = mesPurchaseService.getUnitName(null);
        ajax.put("project", project);
        ajax.put("typeNames", typeName);
        ajax.put("supplierNames", supplierName);
        ajax.put("materialNames", materialName);
        ajax.put("specsNames", specsName);
        ajax.put("unitNames", unitName);
        return ajax;
    }

    /**
     * 根据用户编号获取详细信息
     */
    @PostMapping("/updateSupplierName")
    public AjaxResult updateSupplierName(String supplierName)
    {
        AjaxResult ajax = AjaxResult.success();
        List<MesPurchase> materialName = mesPurchaseService.getMaterialName(supplierName);
        List<MesPurchase> specsName = mesPurchaseService.getSpecsName(supplierName);
        List<MesPurchase> unitName = mesPurchaseService.getUnitName(supplierName);
        ajax.put("materialNames", materialName);
        ajax.put("specsNames", specsName);
        ajax.put("unitNames", unitName);
        return ajax;
    }

    /**
     * 删除采购明细
     */
    @Log(title = "采购", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesPurchaseService.deleteMesPurchaseByIds(ids));
    }

    @Log(title = "导出采购信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MesPurchase mesPurchase)
    {
        List<MesPurchase> list = mesPurchaseService.getList(mesPurchase);
        ExcelUtil<MesPurchase> util = new ExcelUtil<MesPurchase>(MesPurchase.class);
        util.exportExcel(response, list, "采购信息");
    }

    @Log(title = "用户管理", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesPurchase> util = new ExcelUtil<MesPurchase>(MesPurchase.class);
        List<MesPurchase> userList = util.importExcel(file.getInputStream());
        for (MesPurchase mesPurchase : userList) {
            mesPurchaseService.insertMesPurchase(mesPurchase);
        }
        return success("导入完成");
    }


}
