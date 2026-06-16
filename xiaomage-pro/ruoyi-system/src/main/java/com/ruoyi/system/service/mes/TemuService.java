package com.ruoyi.system.service.mes;

import com.ruoyi.common.core.domain.temu.TemuSale;
import com.ruoyi.common.core.domain.temu.TemuSaleDetail;
import com.ruoyi.common.core.domain.temu.TemuSpuImg;

import java.math.BigInteger;
import java.util.List;

public interface TemuService {
    Integer updateStatus(Integer status, BigInteger mallId,Integer upStatus);

    TemuSale getTemuBySkc(String productSkcId, BigInteger mallId);

    TemuSaleDetail getTemuSaleDetailByClassName(Long id, String className);

    Integer saveOrUpdateTemuSaleDetail(TemuSaleDetail temuSaleDetail);

    int updateTemuSaleById(TemuSale temu);

    Long saveTemuSale(TemuSale temu);

    void saveTemuSpuImg(List<TemuSpuImg> temuSpuImg);

    List<TemuSpuImg> getTemuSpuImg(String mallName);
}
