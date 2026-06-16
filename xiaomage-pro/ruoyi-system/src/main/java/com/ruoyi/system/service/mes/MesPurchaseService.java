package com.ruoyi.system.service.mes;

import com.ruoyi.common.core.domain.mes.MesPurchase;

import java.util.List;

public interface MesPurchaseService {
    List<MesPurchase> getList(MesPurchase mesPurchase);

    int insertMesPurchase(MesPurchase mesPurchase);

    int updateMesPurchase(MesPurchase mesPurchase);

    MesPurchase selectMesPurchaseById(Long id);

    int deleteMesPurchaseByIds(Long[] ids);

    List<MesPurchase> getTypeName();

    List<MesPurchase> getSupplierName();

    List<MesPurchase> getMaterialName(String supplierName);

    List<MesPurchase> getSpecsName(String supplierName);

    List<MesPurchase> getUnitName(String supplierName);

    List<MesPurchase> getProject();
}
