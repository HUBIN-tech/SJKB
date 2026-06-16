package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.temu.TemuSaleProfit;

public interface TemuUsMapper {
    TemuSaleProfit getTemuSaleProfit(TemuSaleProfit saleProfit);

    Integer updateTemuSaleProfit(TemuSaleProfit temuSaleProfit);

    Integer saveTemuSaleProfit(TemuSaleProfit temuSaleProfit);
}
