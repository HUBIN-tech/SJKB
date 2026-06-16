package com.ruoyi.system.service.mes.impl;


import com.ruoyi.common.core.domain.temu.TemuAccountPush;
import com.ruoyi.system.mapper.mes.TemuKuaJingMapper;
import com.ruoyi.system.service.mes.TemuKuaJingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TemuKuaJingServiceImpl implements TemuKuaJingService
{
    @Autowired
    private TemuKuaJingMapper  temuKuaJingMapper;

    @Override
    public TemuAccountPush getTemuAccountPush(TemuAccountPush temuAccount) {
        return temuKuaJingMapper.getTemuAccountPush(temuAccount);
    }

    @Override
    public Integer saveOrUpDateTemuAccountPush(TemuAccountPush temuAccountPush) {
        if (temuAccountPush.getId()!=null){
            return temuKuaJingMapper.updateTemuAccountPush(temuAccountPush);
        }
        return temuKuaJingMapper.saveTemuAccountPush(temuAccountPush);

    }
}
