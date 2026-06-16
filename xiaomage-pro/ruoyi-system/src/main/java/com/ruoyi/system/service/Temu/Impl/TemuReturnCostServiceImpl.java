package com.ruoyi.system.service.Temu.Impl;


import java.util.List;

import com.ruoyi.common.core.domain.temu.TemuReturnCost;
import com.ruoyi.system.mapper.temu.TemuReturnCostMapper;
import com.ruoyi.system.service.Temu.TemuReturnCostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2026-02-02
 */
@Service
public class TemuReturnCostServiceImpl implements TemuReturnCostService
{
    @Autowired
    private TemuReturnCostMapper temuReturnCostMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public TemuReturnCost selectTemuReturnCostById(Long id)
    {
        return temuReturnCostMapper.selectTemuReturnCostById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuReturnCost 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TemuReturnCost> selectTemuReturnCostList(TemuReturnCost temuReturnCost)
    {
        return temuReturnCostMapper.selectTemuReturnCostList(temuReturnCost);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param temuReturnCost 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertTemuReturnCost(TemuReturnCost temuReturnCost)
    {
        return temuReturnCostMapper.insertTemuReturnCost(temuReturnCost);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param temuReturnCost 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateTemuReturnCost(TemuReturnCost temuReturnCost)
    {
        return temuReturnCostMapper.updateTemuReturnCost(temuReturnCost);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTemuReturnCostByIds(Long[] ids)
    {
        return temuReturnCostMapper.deleteTemuReturnCostByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTemuReturnCostById(Long id)
    {
        return temuReturnCostMapper.deleteTemuReturnCostById(id);
    }
}

