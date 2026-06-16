package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.yinHe.GalacticProductDetail;
import org.apache.ibatis.annotations.Param;

import java.math.BigInteger;
import java.util.List;

public interface GalacticProductDetailMapper {

    List<GalacticProductDetail> getGalacticList(GalacticProductDetail galacticProductDetail);

    Integer delGalacticList(@Param("mallId")BigInteger mallId);

    void saveGalacticProductDetail(GalacticProductDetail galacticProductDetail);

}
