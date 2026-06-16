package com.ruoyi.system.service.mes;

import com.ruoyi.common.core.domain.temu.TemuAccountPush;

public interface TemuKuaJingService {
    TemuAccountPush getTemuAccountPush(TemuAccountPush temuAccount);

    Integer saveOrUpDateTemuAccountPush(TemuAccountPush temuAccountPush);
}
