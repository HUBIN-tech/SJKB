package com.ruoyi.web.controller.temu;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.temu.TemuSale;
import com.ruoyi.common.core.domain.temu.TemuSaleResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.mes.TemuSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * temu平台有关的接口
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/temu/sale")
public class TemuSaleController extends BaseController {

    @Autowired
    private TemuSaleService temuSaleService;

    @GetMapping("/list")
    public TableDataInfo list(TemuSale temuSale) {
        startPage();
        List<TemuSaleResult> list = temuSaleService.selectTemuSaleDetail(temuSale);
        return getDataTable(list);
    }

    @Log(title = "导出销售信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response,TemuSale temuSale)
    {
        List<TemuSaleResult> list = temuSaleService.selectTemuSaleDetail(temuSale);
        ExcelUtil<TemuSaleResult> util = new ExcelUtil<TemuSaleResult>(TemuSaleResult.class);
        util.exportExcel(response, list, "销售信息");
    }


}
