package com.ruoyi.system.service.mes.impl;

import com.ruoyi.common.core.domain.temu.TemuTargetAppeals;
import com.ruoyi.system.mapper.mes.TemuTargetAppealsMapper;
import com.ruoyi.system.service.mes.TemuTargetAppealsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemuTargetAppealsServiceImpl implements TemuTargetAppealsService {
    @Autowired
    private TemuTargetAppealsMapper temuTargetAppealsMapper;

    /**
     * 查询罚款信息列表
     *
     * @param temuTargetAppeals 罚款信息
     * @return 罚款信息
     */
    @Override
    public List<TemuTargetAppeals> selectTemuTargetAppealsList(TemuTargetAppeals temuTargetAppeals) {
        return temuTargetAppealsMapper.selectTemuTargetAppealsList(temuTargetAppeals);
    }
}
