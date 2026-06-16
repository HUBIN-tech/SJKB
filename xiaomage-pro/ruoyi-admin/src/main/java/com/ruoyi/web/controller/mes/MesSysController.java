package com.ruoyi.web.controller.mes;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.mes.MesSys;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.service.mes.MesSysService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/mes/sys")
public class MesSysController extends BaseController
{
    @Autowired
    private MesSysService mesSysService;

    @GetMapping("/selectLeader")
    public TableDataInfo selectLeader(MesSys mesSys)
    {
        List<MesSys> list = mesSysService.selectLeader(mesSys);
        return getDataTable(list);
    }

    @GetMapping("/selectEmployee")
    public TableDataInfo selectEmployee(MesSys mesSys,String adSpendIncrRate)
    {
        mesSys.setLeader(adSpendIncrRate);
        List<MesSys> list = mesSysService.selectEmployee(mesSys);
        return getDataTable(list);
    }




}
