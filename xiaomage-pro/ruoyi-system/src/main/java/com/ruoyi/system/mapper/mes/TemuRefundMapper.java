package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.temu.TemuRefund;

import java.util.List;

public interface TemuRefundMapper {

    public TemuRefund selectTemuRefundById(Long id);


    public List<TemuRefund> selectTemuRefundList(TemuRefund temuRefund);

    int insertTemuRefund(TemuRefund temuRefund);
}
