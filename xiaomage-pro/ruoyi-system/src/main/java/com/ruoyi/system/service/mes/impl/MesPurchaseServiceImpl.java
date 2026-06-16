package com.ruoyi.system.service.mes.impl;

import com.ruoyi.common.core.domain.mes.MesPurchase;
import com.ruoyi.system.mapper.mes.MesPurchaseMapper;
import com.ruoyi.system.service.mes.MesPurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.Collections;
import java.util.List;

@Service
public class MesPurchaseServiceImpl  implements MesPurchaseService
{
    @Autowired
    private MesPurchaseMapper mesPurchaseMapper;

    @Override
    public List<MesPurchase> getList(MesPurchase mesPurchase) {
        return mesPurchaseMapper.getList(mesPurchase);
    }

    @Override
    public int insertMesPurchase(MesPurchase mesPurchase) {
        return mesPurchaseMapper.insertMesPurchase(mesPurchase);
    }

    @Override
    public int updateMesPurchase(MesPurchase mesPurchase) {
        return mesPurchaseMapper.updateMesPurchase(mesPurchase);
    }

    @Override
    public MesPurchase selectMesPurchaseById(Long id) {
        return mesPurchaseMapper.selectMesPurchaseById(id);
    }

    @Override
    public int deleteMesPurchaseByIds(Long[] ids) {
        return mesPurchaseMapper.deleteMesPurchaseByIds(ids);
    }

    @Override
    public List<MesPurchase> getTypeName() {
        return mesPurchaseMapper.getTypeName();
    }

    @Override
    public List<MesPurchase> getSupplierName() {
        return mesPurchaseMapper.getSupplierName();
    }

    @Override
    public List<MesPurchase> getMaterialName(String supplierName) {
        return mesPurchaseMapper.getMaterialName(supplierName);
    }

    @Override
    public List<MesPurchase> getSpecsName(String supplierName) {
        return mesPurchaseMapper.getSpecsName(supplierName);
    }

    @Override
    public List<MesPurchase> getUnitName(String supplierName) {
        return mesPurchaseMapper.getUnitName(supplierName);
    }

    @Override
    public List<MesPurchase> getProject() {
        return mesPurchaseMapper.getProject();
    }
}
