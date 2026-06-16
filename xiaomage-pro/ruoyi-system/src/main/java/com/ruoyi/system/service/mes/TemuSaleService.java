package com.ruoyi.system.service.mes;

import com.ruoyi.common.core.domain.temu.TemuSale;
import com.ruoyi.common.core.domain.temu.TemuSaleResult;

import java.util.List;

public interface TemuSaleService {


    List<TemuSaleResult> selectTemuSaleDetail(TemuSale temuSale);
}
