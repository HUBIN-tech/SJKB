package com.ruoyi.system.mapper.mes;


import com.ruoyi.common.core.domain.temu.TemuSale;
import com.ruoyi.common.core.domain.temu.TemuSaleResult;

import java.util.List;

public interface TemuSaleMapper {
    List<TemuSaleResult> getTemuSales(TemuSale temuSale);
}
