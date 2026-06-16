package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.excel.ExportData;
import com.ruoyi.common.core.domain.excel.ExportNoPeople;
import com.ruoyi.common.core.domain.temu.TemuSpuPushNum;
import org.apache.ibatis.annotations.Param;

import java.math.BigInteger;
import java.util.List;

public interface TemuSpuPushNumMapper {
    Integer saveOrUpdateTemuSpuPushNum(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> list(TemuSpuPushNum temuSpuPushNum);

    TemuSpuPushNum getTemuSpuPushNum(@Param("mallId")BigInteger mallId,@Param("addDate")String addDate);

    Integer updateTemuSpuPushNum(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> promotionList(TemuSpuPushNum temuSpuPushNum);

    TemuSpuPushNum getCost(TemuSpuPushNum temuSpuPushNum);

    List<ExportNoPeople> exportNoPeople(TemuSpuPushNum temuSpuPushNum);

    List<ExportData> exportData(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> oper(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> selEcharProject(TemuSpuPushNum temuSpuPushNum);

    List<TemuSpuPushNum> selEcharGroup(TemuSpuPushNum temuSpuPushNum);
}
