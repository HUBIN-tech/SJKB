package com.ruoyi.system.service.mes.impl;

import com.ruoyi.common.core.domain.temu.TemuSale;
import com.ruoyi.common.core.domain.temu.TemuSaleResult;
import com.ruoyi.system.mapper.mes.TemuSaleMapper;
import com.ruoyi.system.service.mes.TemuSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemuSaleServiceImpl implements TemuSaleService {
    @Autowired
    private TemuSaleMapper temuSaleMapper;

    @Override
    public List<TemuSaleResult> selectTemuSaleDetail(TemuSale temuSale) {
        return temuSaleMapper.getTemuSales(temuSale);
    }
}
