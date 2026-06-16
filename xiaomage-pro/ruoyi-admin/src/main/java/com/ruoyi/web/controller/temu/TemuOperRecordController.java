package com.ruoyi.web.controller.temu;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.service.mes.TemuOperRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * temu抓取信息的进度
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/temu/temuOperRecord")
public class TemuOperRecordController extends BaseController
{
    @Autowired
    private TemuOperRecordService temuOperRecordService;


    @GetMapping("/list")
    public TableDataInfo list(TemuOperRecord temuOperRecord,Integer userId)
    {
        if (!userId.equals(1)){
            temuOperRecord.setCreateBy(String.valueOf(userId));
        }
        startPage();
        List<TemuOperRecord> list = temuOperRecordService.getTemuOperRecordList(temuOperRecord);
        return getDataTable(list);
    }




}
