package com.ruoyi.system.service.mes;


import com.ruoyi.common.core.domain.mes.MesSys;

import java.util.List;

public interface MesSysService {
    public int updateMesSysByMallId(MesSys mesSys);

    List<MesSys> selectMesSysList(MesSys mesSys);

    List<MesSys> getMesSysList(Long[] ids);

    MesSys getMesSys(Long id);

    MesSys selectMesSysByMallName(String mallName);

    List<MesSys> selectLeader(MesSys mesSys);

    List<MesSys> selectEmployee(MesSys mesSys);
}
