package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.domain.temu.MarketingEnroll;
import com.ruoyi.common.core.domain.yinHe.OpOrder;

import java.util.List;

public interface TemuOperRecordMapper {

    Integer saveTemuOperRecord(TemuOperRecord temuOperRecord);

    Integer updateTemuOperRecord(TemuOperRecord temuOperRecord);

    TemuOperRecord getTemuOperRecord(Long id);

    List<TemuOperRecord> getTemuOperRecordList(TemuOperRecord temuOperRecord);

    void saveOrUpOpOrder(OpOrder opOrder);

    void insertMarketingEnroll(MarketingEnroll marketingEnroll);
}
