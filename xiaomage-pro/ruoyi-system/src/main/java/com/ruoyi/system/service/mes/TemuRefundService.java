package com.ruoyi.system.service.mes;
import com.ruoyi.common.core.domain.temu.TemuRefund;

import java.util.List;

public interface TemuRefundService {

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public TemuRefund selectTemuRefundById(Long id);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuRefund 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TemuRefund> selectTemuRefundList(TemuRefund temuRefund);

    public int insertTemuRefund(TemuRefund temuRefund);
}
