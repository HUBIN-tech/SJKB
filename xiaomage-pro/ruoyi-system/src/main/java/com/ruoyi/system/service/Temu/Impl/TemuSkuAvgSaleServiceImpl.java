package com.ruoyi.system.service.Temu.Impl;

import com.ruoyi.common.core.domain.temu.TemuSkuAvgSale;
import com.ruoyi.system.mapper.temu.TemuSkuAvgSaleMapper;
import com.ruoyi.system.service.Temu.TemuSkuAvgSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemuSkuAvgSaleServiceImpl implements TemuSkuAvgSaleService
{
    @Autowired
    private TemuSkuAvgSaleMapper temuSkuAvgSaleMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public TemuSkuAvgSale selectTemuSkuAvgSaleById(Long id)
    {
        return temuSkuAvgSaleMapper.selectTemuSkuAvgSaleById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuSkuAvgSale 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TemuSkuAvgSale> selectTemuSkuAvgSaleList(TemuSkuAvgSale temuSkuAvgSale)
    {
        return temuSkuAvgSaleMapper.selectTemuSkuAvgSaleList(temuSkuAvgSale);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param temuSkuAvgSale 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertTemuSkuAvgSale(TemuSkuAvgSale temuSkuAvgSale)
    {
        return temuSkuAvgSaleMapper.insertTemuSkuAvgSale(temuSkuAvgSale);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param temuSkuAvgSale 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateTemuSkuAvgSale(TemuSkuAvgSale temuSkuAvgSale)
    {
        return temuSkuAvgSaleMapper.updateTemuSkuAvgSale(temuSkuAvgSale);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTemuSkuAvgSaleByIds(Long[] ids)
    {
        return temuSkuAvgSaleMapper.deleteTemuSkuAvgSaleByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTemuSkuAvgSaleById(Long id)
    {
        return temuSkuAvgSaleMapper.deleteTemuSkuAvgSaleById(id);
    }
}
