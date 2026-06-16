package com.ruoyi.system.service.mes;

import com.ruoyi.common.core.domain.temu.TemuSaleProfit;

public interface TemuUsService {
    TemuSaleProfit getTemuSaleProfit(TemuSaleProfit saleProfit);

    Integer saveOrUpdate(TemuSaleProfit temuSaleProfit);
}
