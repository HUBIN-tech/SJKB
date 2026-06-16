package com.ruoyi.system.service.mes;


import com.ruoyi.common.core.domain.yinHe.GalacticProductDetail;

import java.math.BigInteger;
import java.util.List;

public interface GalacticProductDetailService {
    List<GalacticProductDetail> getGalacticList(GalacticProductDetail galacticProductDetail);

    Integer delGalacticList(BigInteger mallId);

    void saveGalacticProductDetail(GalacticProductDetail galacticProductDetail);
}
