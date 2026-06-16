package com.ruoyi.system.mapper.temu;

import com.ruoyi.common.core.domain.temu.TemuSkuAvgSale;

import java.util.List;

public interface TemuSkuAvgSaleMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public TemuSkuAvgSale selectTemuSkuAvgSaleById(Long id);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuSkuAvgSale 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TemuSkuAvgSale> selectTemuSkuAvgSaleList(TemuSkuAvgSale temuSkuAvgSale);

    /**
     * 新增【请填写功能名称】
     *
     * @param temuSkuAvgSale 【请填写功能名称】
     * @return 结果
     */
    public int insertTemuSkuAvgSale(TemuSkuAvgSale temuSkuAvgSale);

    /**
     * 修改【请填写功能名称】
     *
     * @param temuSkuAvgSale 【请填写功能名称】
     * @return 结果
     */
    public int updateTemuSkuAvgSale(TemuSkuAvgSale temuSkuAvgSale);

    /**
     * 删除【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTemuSkuAvgSaleById(Long id);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTemuSkuAvgSaleByIds(Long[] ids);
}
