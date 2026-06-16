package com.ruoyi.system.mapper.temu;


import com.ruoyi.common.core.domain.temu.TemuBatchOrder;

import java.util.List;

/**
 * temu合作仓比对Mapper接口
 *
 * @author ruoyi
 * @date 2026-05-12
 */
public interface TemuBatchOrderMapper
{
    /**
     * 查询temu合作仓比对
     *
     * @param id temu合作仓比对主键
     * @return temu合作仓比对
     */
    public TemuBatchOrder selectTemuBatchOrderById(Long id);

    /**
     * 查询temu合作仓比对列表
     *
     * @param temuBatchOrder temu合作仓比对
     * @return temu合作仓比对集合
     */
    public List<TemuBatchOrder> selectTemuBatchOrderList(TemuBatchOrder temuBatchOrder);

    /**
     * 新增temu合作仓比对
     *
     * @param temuBatchOrder temu合作仓比对
     * @return 结果
     */
    public int insertTemuBatchOrder(TemuBatchOrder temuBatchOrder);

    /**
     * 修改temu合作仓比对
     *
     * @param temuBatchOrder temu合作仓比对
     * @return 结果
     */
    public int updateTemuBatchOrder(TemuBatchOrder temuBatchOrder);

    /**
     * 删除temu合作仓比对
     *
     * @param id temu合作仓比对主键
     * @return 结果
     */
    public int deleteTemuBatchOrderById(Long id);

    /**
     * 批量删除temu合作仓比对
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTemuBatchOrderByIds(Long[] ids);

    void updateBatchOrder(TemuBatchOrder temuBatchOrderUp);
}

