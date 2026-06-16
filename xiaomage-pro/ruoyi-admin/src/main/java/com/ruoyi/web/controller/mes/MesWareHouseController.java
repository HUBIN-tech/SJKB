package com.ruoyi.web.controller.mes;


import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.core.domain.mes.MesWareHouse;
import com.ruoyi.common.core.domain.mes.MesWareHouseLog;
import com.ruoyi.system.service.mes.MesWareHouseService;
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
import org.springframework.web.multipart.MultipartFile;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2026-04-17
 */
@RestController
@RequestMapping("/mes/house")
public class MesWareHouseController extends BaseController
{
    @Autowired
    private MesWareHouseService mesWareHouseService;

    /**
     * 查询【请填写功能名称】列表
     */
    @GetMapping("/list")
    public TableDataInfo list(MesWareHouse mesWareHouse)
    {
        startPage();
        List<MesWareHouse> list = mesWareHouseService.selectMesWareHouseList(mesWareHouse);
        return getDataTable(list);
    }

    @GetMapping("/loglist")
    public TableDataInfo loglist(MesWareHouseLog mesWareHouseLog)
    {
        startPage();
        List<MesWareHouseLog> list = mesWareHouseService.selectMesWareHouseLogList(mesWareHouseLog);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MesWareHouse mesWareHouse)
    {
        List<MesWareHouse> list = mesWareHouseService.selectMesWareHouseList(mesWareHouse);
        ExcelUtil<MesWareHouse> util = new ExcelUtil<MesWareHouse>(MesWareHouse.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }


    /**
     * 导出【请填写功能名称】列表
     */
    @Log(title = "导出库存日志", businessType = BusinessType.EXPORT)
    @PostMapping("/exportLog")
    public void exportLog(HttpServletResponse response, MesWareHouseLog mesWareHouseLog)
    {
        List<MesWareHouseLog> list = mesWareHouseService.selectMesWareHouseLogList(mesWareHouseLog);
        ExcelUtil<MesWareHouseLog> util = new ExcelUtil<MesWareHouseLog>(MesWareHouseLog.class);
        util.exportExcel(response, list, "导出仓库操作记录日志");
    }


    /**
     * 获取【请填写功能名称】详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mesWareHouseService.selectMesWareHouseById(id));
    }

    /**
     * 修改【请填写功能名称】
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesWareHouse mesWareHouse)
    {
        MesWareHouseLog mesWareHouseLog = new MesWareHouseLog();
        mesWareHouseLog.setWareHouseId(mesWareHouse.getId());
        mesWareHouseLog.setUserName(getUsername());
        mesWareHouseLog.setStatus(String.valueOf(0));
        mesWareHouseLog.setNum(mesWareHouse.getNum());
        mesWareHouseLog.setUpdateDate(new Date());
        mesWareHouseLog.setHouseProject(mesWareHouse.getHouseProject());
        mesWareHouseService.insertMesWareHouseLog(mesWareHouseLog);
        return toAjax(mesWareHouseService.updateMesWareHouse(mesWareHouse));
    }

    @Log(title = "导入库存", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesWareHouse> util = new ExcelUtil<MesWareHouse>(MesWareHouse.class);
        List<MesWareHouse> userList = util.importExcel(file.getInputStream());
        for (MesWareHouse mesWareHouse : userList) {
            mesWareHouseService.insertMesWareHouse(mesWareHouse);
        }
        return success("导入完成");
    }



    /**
     * 新增【请填写功能名称】
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesWareHouse mesWareHouse)
    {
        MesWareHouseLog mesWareHouseLog = new MesWareHouseLog();
        mesWareHouseLog.setWareHouseId(mesWareHouse.getId());
        mesWareHouseLog.setUserName(getUsername());
        mesWareHouseLog.setStatus(String.valueOf(3));
        mesWareHouseLog.setNum(mesWareHouse.getNum());
        mesWareHouseLog.setUpdateDate(new Date());
        mesWareHouseLog.setHouseProject(mesWareHouse.getHouseProject());
        mesWareHouseService.insertMesWareHouseLog(mesWareHouseLog);
        return toAjax(mesWareHouseService.insertMesWareHouse(mesWareHouse));
    }

    /**
     * 成衣出库信息
     */
    @PostMapping("/outHouseNum")
    public AjaxResult outHouseNum(@RequestBody MesWareHouse mesWareHouse)
    {
        Long outNum = mesWareHouse.getOutNum();
        if (outNum == null)outNum = 0L;
        mesWareHouse.setNum(mesWareHouse.getNum() - mesWareHouse.getAddNum());
        mesWareHouse.setOutNum(outNum + mesWareHouse.getAddNum());

        MesWareHouseLog mesWareHouseLog = new MesWareHouseLog();
        mesWareHouseLog.setWareHouseId(mesWareHouse.getId());
        mesWareHouseLog.setUserName(getUsername());
        mesWareHouseLog.setStatus(String.valueOf(2));
        mesWareHouseLog.setNum(mesWareHouse.getAddNum());
        mesWareHouseLog.setUpdateDate(new Date());
        mesWareHouseLog.setHouseProject(mesWareHouse.getHouseProject());
        mesWareHouseService.insertMesWareHouseLog(mesWareHouseLog);

        return toAjax(mesWareHouseService.updateMesWareHouse(mesWareHouse));
    }


    /**
     * 成衣入库信息
     */
    @PostMapping("/inHouseNum")
    public AjaxResult inHouseNum(@RequestBody MesWareHouse mesWareHouse)
    {
        mesWareHouse.setNum(mesWareHouse.getNum() + mesWareHouse.getAddNum());

        MesWareHouseLog mesWareHouseLog = new MesWareHouseLog();
        mesWareHouseLog.setWareHouseId(mesWareHouse.getId());
        mesWareHouseLog.setUserName(getUsername());
        mesWareHouseLog.setStatus(String.valueOf(1));
        mesWareHouseLog.setNum(mesWareHouse.getAddNum());
        mesWareHouseLog.setUpdateDate(new Date());
        mesWareHouseLog.setHouseProject(mesWareHouse.getHouseProject());
        mesWareHouseService.insertMesWareHouseLog(mesWareHouseLog);

        return toAjax(mesWareHouseService.updateMesWareHouse(mesWareHouse));
    }

    /**
     * 删除【请填写功能名称】
     */
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesWareHouseService.deleteMesWareHouseByIds(ids));
    }
}

