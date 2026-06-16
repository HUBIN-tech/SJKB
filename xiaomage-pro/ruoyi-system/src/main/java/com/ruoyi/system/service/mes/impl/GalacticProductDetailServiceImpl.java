package com.ruoyi.system.service.mes.impl;


import com.ruoyi.common.core.domain.yinHe.GalacticProductDetail;
import com.ruoyi.system.mapper.mes.GalacticProductDetailMapper;
import com.ruoyi.system.service.mes.GalacticProductDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.List;

@Service
public class GalacticProductDetailServiceImpl implements GalacticProductDetailService {

    @Autowired
    private GalacticProductDetailMapper galacticProductDetailMapper;

    @Override
    public List<GalacticProductDetail> getGalacticList(GalacticProductDetail galacticProductDetail) {
        return galacticProductDetailMapper.getGalacticList(galacticProductDetail);
    }

    @Override
    public Integer delGalacticList(BigInteger mallId) {
        return galacticProductDetailMapper.delGalacticList(mallId);
    }

    @Override
    public void saveGalacticProductDetail(GalacticProductDetail galacticProductDetail) {
         galacticProductDetailMapper.saveGalacticProductDetail(galacticProductDetail);
    }
}
