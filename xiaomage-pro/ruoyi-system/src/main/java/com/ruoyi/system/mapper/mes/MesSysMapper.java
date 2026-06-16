package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.mes.MesSys;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MesSysMapper {

    int updateMesSysByMallId(MesSys mesSys);

    List<MesSys> selectMesSysList(MesSys mesSys);

    List<MesSys> getMesSysList(@Param("ids")Long[] ids);

    MesSys getMesSys(@Param("id")Long id);

    MesSys selectMesSysByMallName(@Param("mallName")String mallName);

    List<MesSys> selectLeader(MesSys mesSys);

    List<MesSys> selectEmployee(MesSys mesSys);
}
