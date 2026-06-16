package com.ruoyi.system.service.Temu;


import com.ruoyi.common.core.domain.temu.TemuReturnCost;

import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2026-02-02
 */
public interface TemuReturnCostService
{
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public TemuReturnCost selectTemuReturnCostById(Long id);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuReturnCost 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TemuReturnCost> selectTemuReturnCostList(TemuReturnCost temuReturnCost);

    /**
     * 新增【请填写功能名称】
     *
     * @param temuReturnCost 【请填写功能名称】
     * @return 结果
     */
    public int insertTemuReturnCost(TemuReturnCost temuReturnCost);

    /**
     * 修改【请填写功能名称】
     *
     * @param temuReturnCost 【请填写功能名称】
     * @return 结果
     */
    public int updateTemuReturnCost(TemuReturnCost temuReturnCost);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteTemuReturnCostByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTemuReturnCostById(Long id);
}

