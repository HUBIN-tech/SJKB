package com.ruoyi.system.service.mes;

import com.ruoyi.common.core.domain.excel.ExportData;
import com.ruoyi.common.core.domain.excel.ExportNoPeople;
import com.ruoyi.common.core.domain.temu.TemuSpuPushNum;

import java.math.BigInteger;
import java.util.List;

public interface TemuSpuPushNumService {

    Integer saveOrUpdateTemuSpuPushNum(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> list(TemuSpuPushNum temuSpuPushNum);

    TemuSpuPushNum getTemuSpuPushNum(BigInteger mallId, String addDate);

    Integer updateTemuSpuPushNum(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> promotionList(TemuSpuPushNum temuSpuPushNum);

    List<ExportNoPeople> exportNoPeople(TemuSpuPushNum temuSpuPushNum);

    List<ExportData> exportData(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> oper(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> selEcharProject(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> selEcharGroup(TemuSpuPushNum temuSpuPushNum);
}
