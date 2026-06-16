package com.ruoyi.system.service.mes.impl;

import com.ruoyi.common.core.domain.excel.ExportData;
import com.ruoyi.common.core.domain.excel.ExportNoPeople;
import com.ruoyi.common.core.domain.temu.TemuSpuPushNum;
import com.ruoyi.system.mapper.mes.TemuSpuPushNumMapper;
import com.ruoyi.system.service.mes.TemuSpuPushNumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.List;

@Service
public class TemuSpuPushNumServiceImpl implements TemuSpuPushNumService {
    @Autowired
    private TemuSpuPushNumMapper temuSpuPushNumMapper;

    @Override
    public Integer saveOrUpdateTemuSpuPushNum(TemuSpuPushNum temuSpuPushNum) {
        return temuSpuPushNumMapper.saveOrUpdateTemuSpuPushNum(temuSpuPushNum);
    }

    @Override
    public List<TemuSpuPushNum> list(TemuSpuPushNum temuSpuPushNum) {
        return temuSpuPushNumMapper.list(temuSpuPushNum);
    }

    @Override
    public TemuSpuPushNum getTemuSpuPushNum(BigInteger mallId, String addDate) {
        return temuSpuPushNumMapper.getTemuSpuPushNum(mallId,addDate);
    }

    @Override
    public Integer updateTemuSpuPushNum(TemuSpuPushNum temuSpuPushNum) {
        return temuSpuPushNumMapper.updateTemuSpuPushNum(temuSpuPushNum);
    }

    @Override
    public List<TemuSpuPushNum> promotionList(TemuSpuPushNum temuSpuPushNum) {
        List<TemuSpuPushNum> result = temuSpuPushNumMapper.promotionList(temuSpuPushNum);
        for (TemuSpuPushNum temuSpuPushNum1 : result) {
            temuSpuPushNum.setMallName(temuSpuPushNum1.getMallName());
            TemuSpuPushNum temuSpuPushNum2 = temuSpuPushNumMapper.getCost(temuSpuPushNum);
            if (temuSpuPushNum2 == null || temuSpuPushNum2.getCost() == null){
                temuSpuPushNum1.setCost(new BigDecimal(0));
                continue;
            }
            temuSpuPushNum1.setCost(temuSpuPushNum2.getCost());
        }
        return result;
    }

    @Override
    public List<ExportNoPeople> exportNoPeople(TemuSpuPushNum temuSpuPushNum) {
        return temuSpuPushNumMapper.exportNoPeople(temuSpuPushNum);
    }

    @Override
    public List<ExportData> exportData(TemuSpuPushNum temuSpuPushNum) {
        return temuSpuPushNumMapper.exportData(temuSpuPushNum);
    }

    @Override
    public List<TemuSpuPushNum> oper(TemuSpuPushNum temuSpuPushNum) {
        return temuSpuPushNumMapper.oper(temuSpuPushNum);
    }

    @Override
    public List<TemuSpuPushNum> selEcharProject(TemuSpuPushNum temuSpuPushNum) {
        return temuSpuPushNumMapper.selEcharProject(temuSpuPushNum);
    }

    @Override
    public List<TemuSpuPushNum> selEcharGroup(TemuSpuPushNum temuSpuPushNum) {
        return temuSpuPushNumMapper.selEcharGroup(temuSpuPushNum);
    }

}
