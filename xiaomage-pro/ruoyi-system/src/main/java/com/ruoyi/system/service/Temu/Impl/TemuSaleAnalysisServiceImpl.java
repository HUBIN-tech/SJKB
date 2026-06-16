package com.ruoyi.system.service.Temu.Impl;


import java.util.List;

import com.ruoyi.common.core.domain.temu.TemuSaleAnalysis;
import com.ruoyi.system.mapper.temu.TemuSaleAnalysisMapper;
import com.ruoyi.system.service.Temu.TemuSaleAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2026-01-23
 */
@Service
public class TemuSaleAnalysisServiceImpl implements TemuSaleAnalysisService
{
    @Autowired
    private TemuSaleAnalysisMapper temuSaleAnalysisMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public TemuSaleAnalysis selectTemuSaleAnalysisById(Long id)
    {
        return temuSaleAnalysisMapper.selectTemuSaleAnalysisById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuSaleAnalysis 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TemuSaleAnalysis> selectTemuSaleAnalysisList(TemuSaleAnalysis temuSaleAnalysis)
    {
        return temuSaleAnalysisMapper.selectTemuSaleAnalysisList(temuSaleAnalysis);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param temuSaleAnalysis 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertTemuSaleAnalysis(TemuSaleAnalysis temuSaleAnalysis)
    {
        return temuSaleAnalysisMapper.insertTemuSaleAnalysis(temuSaleAnalysis);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param temuSaleAnalysis 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateTemuSaleAnalysis(TemuSaleAnalysis temuSaleAnalysis)
    {
        return temuSaleAnalysisMapper.updateTemuSaleAnalysis(temuSaleAnalysis);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTemuSaleAnalysisByIds(Long[] ids)
    {
        return temuSaleAnalysisMapper.deleteTemuSaleAnalysisByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTemuSaleAnalysisById(Long id)
    {
        return temuSaleAnalysisMapper.deleteTemuSaleAnalysisById(id);
    }
}

