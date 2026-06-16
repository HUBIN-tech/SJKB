package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.temu.TemuSale;
import com.ruoyi.common.core.domain.temu.TemuSaleDetail;
import com.ruoyi.common.core.domain.temu.TemuSpuImg;
import org.apache.ibatis.annotations.Param;

import java.math.BigInteger;
import java.util.List;

public interface TemuMapper {
    Long saveTemuSale(TemuSale temu);

    Integer updateStatus(@Param("status")Integer status,@Param("mallId")BigInteger mallId,@Param("upStatus")Integer upStatus);

    int updateTemuSaleById(TemuSale temu);

    TemuSale getTemuBySkc(@Param("productSkcId")String productSkcId,@Param("mallId")BigInteger mallId);

    TemuSaleDetail getTemuSaleDetailByClassName(@Param("id")Long id,@Param("className")String className);

    Integer saveTemuSaleDetail(TemuSaleDetail temuSaleDetail);

    Integer updateTemuSaleDetail(TemuSaleDetail temuSaleDetail);

    void saveTemuSpuImg(TemuSpuImg temuSpuImg);

    List<TemuSpuImg> getTemuSpuImg(@Param("mallName")String mallName);
}
