package com.ruoyi.web.controller.temu;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.temu.TemuTargetAppeals;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.mes.MesSysService;
import com.ruoyi.system.service.mes.TemuTargetAppealsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/temu/appeals")
public class TemuTargetAppealsController extends BaseController {

    @Autowired
    private MesSysService mesSysService;
    @Autowired
    private TemuTargetAppealsService temuTargetAppealsService;


    /**
     * 查询罚款信息列表
     */
    @GetMapping("/list")
    public TableDataInfo list(TemuTargetAppeals temuTargetAppeals)
    {
        startPage();
        List<TemuTargetAppeals> list = temuTargetAppealsService.selectTemuTargetAppealsList(temuTargetAppeals);
        return getDataTable(list);
    }

    /**
     * 导出罚款信息列表
     */
    @Log(title = "罚款信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TemuTargetAppeals temuTargetAppeals)
    {
        List<TemuTargetAppeals> list = temuTargetAppealsService.selectTemuTargetAppealsList(temuTargetAppeals);
        ExcelUtil<TemuTargetAppeals> util = new ExcelUtil<TemuTargetAppeals>(TemuTargetAppeals.class);
        util.exportExcel(response, list, "罚款信息数据");
    }

}
