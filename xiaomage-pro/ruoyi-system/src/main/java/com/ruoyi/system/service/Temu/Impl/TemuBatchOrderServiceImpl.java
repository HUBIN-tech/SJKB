package com.ruoyi.system.service.Temu.Impl;


import java.util.List;

import com.ruoyi.common.core.domain.temu.TemuBatchOrder;
import com.ruoyi.system.mapper.temu.TemuBatchOrderMapper;
import com.ruoyi.system.service.Temu.TemuBatchOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * temu合作仓比对Service业务层处理
 *
 * @author ruoyi
 * @date 2026-05-12
 */
@Service
public class TemuBatchOrderServiceImpl implements TemuBatchOrderService
{
    @Autowired
    private TemuBatchOrderMapper temuBatchOrderMapper;

    /**
     * 查询temu合作仓比对
     *
     * @param id temu合作仓比对主键
     * @return temu合作仓比对
     */
    @Override
    public TemuBatchOrder selectTemuBatchOrderById(Long id)
    {
        return temuBatchOrderMapper.selectTemuBatchOrderById(id);
    }

    /**
     * 查询temu合作仓比对列表
     *
     * @param temuBatchOrder temu合作仓比对
     * @return temu合作仓比对
     */
    @Override
    public List<TemuBatchOrder> selectTemuBatchOrderList(TemuBatchOrder temuBatchOrder)
    {
        return temuBatchOrderMapper.selectTemuBatchOrderList(temuBatchOrder);
    }

    /**
     * 新增temu合作仓比对
     *
     * @param temuBatchOrder temu合作仓比对
     * @return 结果
     */
    @Override
    public int insertTemuBatchOrder(TemuBatchOrder temuBatchOrder)
    {
        return temuBatchOrderMapper.insertTemuBatchOrder(temuBatchOrder);
    }

    /**
     * 修改temu合作仓比对
     *
     * @param temuBatchOrder temu合作仓比对
     * @return 结果
     */
    @Override
    public int updateTemuBatchOrder(TemuBatchOrder temuBatchOrder)
    {
        return temuBatchOrderMapper.updateTemuBatchOrder(temuBatchOrder);
    }

    /**
     * 批量删除temu合作仓比对
     *
     * @param ids 需要删除的temu合作仓比对主键
     * @return 结果
     */
    @Override
    public int deleteTemuBatchOrderByIds(Long[] ids)
    {
        return temuBatchOrderMapper.deleteTemuBatchOrderByIds(ids);
    }

    /**
     * 删除temu合作仓比对信息
     *
     * @param id temu合作仓比对主键
     * @return 结果
     */
    @Override
    public int deleteTemuBatchOrderById(Long id)
    {
        return temuBatchOrderMapper.deleteTemuBatchOrderById(id);
    }

    @Override
    public void updateBatchOrder(TemuBatchOrder temuBatchOrderUp) {
        temuBatchOrderMapper.updateBatchOrder(temuBatchOrderUp);
    }
}

