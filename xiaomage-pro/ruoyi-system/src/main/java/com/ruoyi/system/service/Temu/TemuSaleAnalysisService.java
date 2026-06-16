package com.ruoyi.system.service.Temu;


import com.ruoyi.common.core.domain.temu.TemuSaleAnalysis;

import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2026-01-23
 */
public interface TemuSaleAnalysisService
{
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public TemuSaleAnalysis selectTemuSaleAnalysisById(Long id);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuSaleAnalysis 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TemuSaleAnalysis> selectTemuSaleAnalysisList(TemuSaleAnalysis temuSaleAnalysis);

    /**
     * 新增【请填写功能名称】
     *
     * @param temuSaleAnalysis 【请填写功能名称】
     * @return 结果
     */
    public int insertTemuSaleAnalysis(TemuSaleAnalysis temuSaleAnalysis);

    /**
     * 修改【请填写功能名称】
     *
     * @param temuSaleAnalysis 【请填写功能名称】
     * @return 结果
     */
    public int updateTemuSaleAnalysis(TemuSaleAnalysis temuSaleAnalysis);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteTemuSaleAnalysisByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTemuSaleAnalysisById(Long id);
}

