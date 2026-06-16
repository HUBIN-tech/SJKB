package com.ruoyi.system.service.mes.impl;

import com.ruoyi.common.core.domain.mes.MesSys;
import com.ruoyi.system.mapper.mes.MesSysMapper;
import com.ruoyi.system.service.mes.MesSysService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class MesSysServiceImpl implements MesSysService
{
    @Autowired
    private MesSysMapper mesSysMapper;


    @Override
    public int updateMesSysByMallId(MesSys mesSys) {
        int result = mesSysMapper.updateMesSysByMallId(mesSys);
        return result;
    }

    @Override
    public List<MesSys> selectMesSysList(MesSys mesSys) {
        List<MesSys> result = mesSysMapper.selectMesSysList(mesSys);
        return result;
    }

    @Override
    public List<MesSys> getMesSysList(Long[] ids) {
        List<MesSys> result = mesSysMapper.getMesSysList(ids);
        return result;
    }

    @Override
    public MesSys getMesSys(Long id) {
        return mesSysMapper.getMesSys(id);
    }

    @Override
    public MesSys selectMesSysByMallName(String mallName) {
        return mesSysMapper.selectMesSysByMallName(mallName);
    }

    @Override
    public List<MesSys> selectLeader(MesSys mesSys) {
        return mesSysMapper.selectLeader(mesSys);
    }

    @Override
    public List<MesSys> selectEmployee(MesSys mesSys) {
        return mesSysMapper.selectEmployee(mesSys);
    }
}
