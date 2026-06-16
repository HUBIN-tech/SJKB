package com.ruoyi.system.service.mes;

import com.ruoyi.common.core.domain.temu.TemuOperRecord;
import com.ruoyi.common.core.domain.temu.MarketingEnroll;
import com.ruoyi.common.core.domain.yinHe.OpOrder;

import java.util.List;

public interface TemuOperRecordService {
    TemuOperRecord saveOrUpdateTemuOperRecord(TemuOperRecord temuOperRecord);

    List<TemuOperRecord> getTemuOperRecordList(TemuOperRecord temuOperRecord);

    void insertOpOrders(List<OpOrder> insert);

    void insertMarketingEnroll(MarketingEnroll marketingEnroll);
}
