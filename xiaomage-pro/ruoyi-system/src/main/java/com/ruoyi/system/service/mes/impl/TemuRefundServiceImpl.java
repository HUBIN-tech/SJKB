package com.ruoyi.system.service.mes.impl;

import com.ruoyi.common.core.domain.temu.TemuRefund;
import com.ruoyi.system.mapper.mes.TemuRefundMapper;
import com.ruoyi.system.service.mes.TemuRefundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemuRefundServiceImpl  implements TemuRefundService
{
    @Autowired
    private TemuRefundMapper temuRefundMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public TemuRefund selectTemuRefundById(Long id)
    {
        return temuRefundMapper.selectTemuRefundById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuRefund 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TemuRefund> selectTemuRefundList(TemuRefund temuRefund)
    {
        return temuRefundMapper.selectTemuRefundList(temuRefund);
    }

    public int insertTemuRefund(TemuRefund temuRefund)
    {
        return temuRefundMapper.insertTemuRefund(temuRefund);
    }

}
