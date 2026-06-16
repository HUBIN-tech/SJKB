package com.ruoyi.web.controller.temu;


import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.excel.ExportData;
import com.ruoyi.common.core.domain.excel.ExportNoPeople;
import com.ruoyi.common.core.domain.temu.TemuSpuPushNum;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.mes.TemuSpuPushNumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * temu上新生命周期页面相关
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/temu/temuSpuPush")
public class TemuSpuPushController extends BaseController {

    @Autowired
    private TemuSpuPushNumService temuSpuPushNumService;

    @Autowired
    private ISysDeptService sysDeptService;

    @PreAuthorize("@ss.hasPermi('monitor:temu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TemuSpuPushNum temuSpuPushNum) {

        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            temuSpuPushNum.setAdSpendIncrRate(sysDept.getLeader());
        }
        if (sysDept.getParentName().contains("合作商")){
            temuSpuPushNum.setAllOrderPayIncrRate(sysDept.getDeptName());
        }
        startPage();
        List<TemuSpuPushNum> list = temuSpuPushNumService.list(temuSpuPushNum);
        return getDataTable(list);
    }

    /**
     * 推流列表
     * @param temuSpuPushNum
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temu:advertList')")
    @GetMapping("/advertList")
    public TableDataInfo advertList(TemuSpuPushNum temuSpuPushNum) {
        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            temuSpuPushNum.setAdSpendIncrRate(sysDept.getLeader());
        }
        if (sysDept.getParentName().contains("合作商")){
            temuSpuPushNum.setAllOrderPayIncrRate(sysDept.getDeptName());
        }
        startPage();
        List<TemuSpuPushNum> list = temuSpuPushNumService.promotionList(temuSpuPushNum);
        return getDataTable(list);
    }

    /**
     * 运营数据看板 --- 领导查看权限
     * @param temuSpuPushNum
     * @return
     */
    @PreAuthorize("@ss.hasPermi('monitor:temu:oper')")
    @GetMapping("/oper")
    public TableDataInfo oper(TemuSpuPushNum temuSpuPushNum) {

        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getParentName().contains("合作商")){
            temuSpuPushNum.setAllOrderPayIncrRate(sysDept.getDeptName());
        }
        if (sysDept.getDeptName().contains("运营")){
            temuSpuPushNum.setAdSpendIncrRate(sysDept.getLeader());
        }
        startPage();
        List<TemuSpuPushNum> list = temuSpuPushNumService.oper(temuSpuPushNum);
        return getDataTable(list);
    }

    @Log(title = "运营数据看板", businessType = BusinessType.EXPORT)
    @PostMapping("/exportOper")
    public void exportOper(HttpServletResponse response, TemuSpuPushNum temuSpuPushNum)
    {
        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getParentName().contains("合作商")){
            temuSpuPushNum.setAllOrderPayIncrRate(sysDept.getDeptName());
        }
        if (sysDept.getDeptName().contains("运营")){
            temuSpuPushNum.setAdSpendIncrRate(sysDept.getLeader());
        }
        List<TemuSpuPushNum> list = temuSpuPushNumService.oper(temuSpuPushNum);;
        ExcelUtil<TemuSpuPushNum> util = new ExcelUtil<TemuSpuPushNum>(TemuSpuPushNum.class);
        util.exportExcel(response, list, "运营数据");
    }



    @Log(title = "导出销售信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TemuSpuPushNum temuSpuPushNum)
    {
        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getDeptName().contains("运营")){
            temuSpuPushNum.setAdSpendIncrRate(sysDept.getLeader());
        }
        List<TemuSpuPushNum> list = temuSpuPushNumService.list(temuSpuPushNum);;
        ExcelUtil<TemuSpuPushNum> util = new ExcelUtil<TemuSpuPushNum>(TemuSpuPushNum.class);
        util.exportExcel(response, list, "销售信息");
    }

    @Log(title = "导出未操作信息", businessType = BusinessType.EXPORT)
    @PostMapping("/exportNoPeople")
    public void exportNoPeople(HttpServletResponse response, TemuSpuPushNum temuSpuPushNum)
    {
        List<ExportNoPeople> list = temuSpuPushNumService.exportNoPeople(temuSpuPushNum);;
        ExcelUtil<ExportNoPeople> util = new ExcelUtil<ExportNoPeople>(ExportNoPeople.class);
        util.exportExcel(response, list, "未操作信息");
    }

    @Log(title = "导出每日播报", businessType = BusinessType.EXPORT)
    @PostMapping("/exportData")
    public void exportData(HttpServletResponse response, TemuSpuPushNum temuSpuPushNum)
    {
        List<ExportData> list = temuSpuPushNumService.exportData(temuSpuPushNum);;
        ExcelUtil<ExportData> util = new ExcelUtil<ExportData>(ExportData.class);
        util.exportExcel(response, list, "每日播报");
    }

    /**
     * 运营数据看板 --- 项目图表
     * @param temuSpuPushNum
     * @return
     */
    @GetMapping("/selEcharProject")
    public Map<String,Object> selEcharProject(TemuSpuPushNum temuSpuPushNum,String beginDate,String endDate) {

        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getParentName().contains("合作商")){
            temuSpuPushNum.setAllOrderPayIncrRate(sysDept.getDeptName());
        }
        if (sysDept.getDeptName().contains("运营")){
            temuSpuPushNum.setAdSpendIncrRate(sysDept.getLeader());
        }
        List<TemuSpuPushNum> TemuSpuPushNumList = temuSpuPushNumService.selEcharProject(temuSpuPushNum);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        int days = (int) getdays(beginDate,endDate);

            List<String> dataArrayList = new ArrayList<>();
            for (TemuSpuPushNum list: TemuSpuPushNumList){
                String date = sdf.format(list.getAddDate());
                if (!dataArrayList.contains(date)) {
                    dataArrayList.add(date);
                }

            }
            String[] dataArr = dataArrayList.toArray(new String[0]);
            Map<String,Object> convertToEchartsData = convertToEchartsData(TemuSpuPushNumList,dataArr.length);
            Map<String,Object> map = new HashMap<>();
            map.put("series",convertToEchartsData.get("dataList"));
            map.put("dataArr",dataArr);
            map.put("titleArr",convertToEchartsData.get("titleArr"));
            return map;
    }


    /**
     * 运营数据看板 --- 小组图表
     * @param temuSpuPushNum
     * @return
     */
    @GetMapping("/selEcharGroup")
    public Map<String,Object> selEcharGroup(TemuSpuPushNum temuSpuPushNum,String beginDate,String endDate) {

        SysDept sysDept = sysDeptService.selectDeptById(getDeptId());
        if (sysDept.getParentName().contains("合作商")){
            temuSpuPushNum.setAllOrderPayIncrRate(sysDept.getDeptName());
        }
        if (sysDept.getDeptName().contains("运营")){
            temuSpuPushNum.setAdSpendIncrRate(sysDept.getLeader());
        }
        List<TemuSpuPushNum> TemuSpuPushNumList = temuSpuPushNumService.selEcharGroup(temuSpuPushNum);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        int days = (int) getdays(beginDate,endDate);

        List<String> dataArrayList = new ArrayList<>();
        for (TemuSpuPushNum list: TemuSpuPushNumList){
            String date = sdf.format(list.getAddDate());
            if (!dataArrayList.contains(date)) {
                dataArrayList.add(date);
            }

        }
        String[] dataArr = dataArrayList.toArray(new String[0]);
        Map<String,Object> convertToEchartsData = convertToEchartsData(TemuSpuPushNumList,dataArr.length);
        Map<String,Object> map = new HashMap<>();
        map.put("series",convertToEchartsData.get("dataList"));
        map.put("dataArr",dataArr);
        map.put("titleArr",convertToEchartsData.get("titleArr"));
        return map;
    }

    public static Map<String,Object> convertToEchartsData(List<TemuSpuPushNum> temuSpuPushNumLists,int sise) {
        List<Map<String,Object>> dataList = new ArrayList<>();
        Map<String,Object> map = new HashMap<>();
        List<String> titleList = new ArrayList<>();
        Map<String, List<Integer>> groupMap = temuSpuPushNumLists.stream()
                .collect(
                        Collectors.groupingBy(
                                TemuSpuPushNum::getAdSpendIncrRate,
                                Collectors.mapping(TemuSpuPushNum::getAllGoodsNum, Collectors.toList())
                        )
                );
        for (Map.Entry<String, List<Integer>> entry : groupMap.entrySet()) {
            if (entry.getValue().size() >= sise){
                if (!titleList.contains(entry.getKey())) {
                    titleList.add(entry.getKey());
                }
                Map<String,Object> serieMap = new HashMap<>();
                serieMap.put("name",entry.getKey());
                serieMap.put("data",entry.getValue());
                dataList.add(serieMap);
            }
        }
        String[] titleArr = titleList.toArray(new String[0]);
        map.put("dataList",dataList);
        map.put("titleArr",titleArr);
        return map;
    }

    //获取时间差
    public long getdays(String beginDate,String endDate){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        // 解析字符串日期
        Date start = null;
        Date end = null;
        try {
            start = sdf.parse(beginDate);
            end = sdf.parse(endDate);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        long msDiff = end.getTime() - start.getTime();
        long days = msDiff / (1000 * 60 * 60 * 24);
        return days;
    }

}
