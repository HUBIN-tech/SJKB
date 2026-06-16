package com.ruoyi.system.service.mes.impl;

import com.ruoyi.common.core.domain.temu.TemuSaleProfit;
import com.ruoyi.system.mapper.mes.TemuUsMapper;
import com.ruoyi.system.service.mes.TemuUsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TemuUsServiceImpl implements TemuUsService{

    @Autowired
    private TemuUsMapper temuUsMapper;

    @Override
    public TemuSaleProfit getTemuSaleProfit(TemuSaleProfit saleProfit) {
        return temuUsMapper.getTemuSaleProfit(saleProfit);
    }

    @Override
    public Integer saveOrUpdate(TemuSaleProfit temuSaleProfit) {
        if (temuSaleProfit.getId()!=null){
            return temuUsMapper.updateTemuSaleProfit(temuSaleProfit);
        }
        return temuUsMapper.saveTemuSaleProfit(temuSaleProfit);

    }
}
