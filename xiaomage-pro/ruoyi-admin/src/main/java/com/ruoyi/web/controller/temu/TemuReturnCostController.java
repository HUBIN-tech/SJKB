package com.ruoyi.web.controller.temu;


import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.core.domain.temu.TemuReturnCost;
import com.ruoyi.system.service.Temu.TemuReturnCostService;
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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2026-02-02
 */
@RestController
@RequestMapping("/temuReturnCost")
public class TemuReturnCostController extends BaseController
{
    @Autowired
    private TemuReturnCostService temuReturnCostService;

    /**
     * 查询【请填写功能名称】列表
     */
    @GetMapping("/list")
    public TableDataInfo list(TemuReturnCost temuReturnCost)
    {
        startPage();
        List<TemuReturnCost> list = temuReturnCostService.selectTemuReturnCostList(temuReturnCost);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TemuReturnCost temuReturnCost)
    {
        List<TemuReturnCost> list = temuReturnCostService.selectTemuReturnCostList(temuReturnCost);
        ExcelUtil<TemuReturnCost> util = new ExcelUtil<TemuReturnCost>(TemuReturnCost.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:cost:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(temuReturnCostService.selectTemuReturnCostById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TemuReturnCost temuReturnCost)
    {
        return toAjax(temuReturnCostService.insertTemuReturnCost(temuReturnCost));
    }

    /**
     * 修改【请填写功能名称】
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TemuReturnCost temuReturnCost)
    {
        return toAjax(temuReturnCostService.updateTemuReturnCost(temuReturnCost));
    }

    /**
     * 删除【请填写功能名称】
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(temuReturnCostService.deleteTemuReturnCostByIds(ids));
    }
}

