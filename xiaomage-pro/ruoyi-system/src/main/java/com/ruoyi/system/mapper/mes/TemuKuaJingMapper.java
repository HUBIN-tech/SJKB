package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.temu.TemuAccountPush;

public interface TemuKuaJingMapper {
    TemuAccountPush getTemuAccountPush(TemuAccountPush temuAccount);

    Integer updateTemuAccountPush(TemuAccountPush temuAccountPush);

    Integer saveTemuAccountPush(TemuAccountPush temuAccountPush);
}
