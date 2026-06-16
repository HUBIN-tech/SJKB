package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.mes.MesPurchase;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MesPurchaseMapper {

    List<MesPurchase> getList(MesPurchase mesPurchase);

    int insertMesPurchase(MesPurchase mesPurchase);

    int updateMesPurchase(MesPurchase mesPurchase);

    MesPurchase selectMesPurchaseById(@Param("id") Long id);

    int deleteMesPurchaseByIds(Long[] ids);

    List<MesPurchase> getTypeName();

    List<MesPurchase> getSupplierName();

    List<MesPurchase> getMaterialName(@Param("supplierName") String supplierName);

    List<MesPurchase> getSpecsName(@Param("supplierName") String supplierName);

    List<MesPurchase> getUnitName(@Param("supplierName") String supplierName);

    List<MesPurchase> getProject();
}
