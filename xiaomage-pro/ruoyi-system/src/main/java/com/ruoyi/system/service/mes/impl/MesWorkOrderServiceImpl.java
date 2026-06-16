package com.ruoyi.system.service.mes.impl;


import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.domain.mes.MesWorkOrder;
import com.ruoyi.system.mapper.mes.MesWorkOrderMapper;
import com.ruoyi.system.service.mes.MesWorkOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-29
 */
@Service
public class MesWorkOrderServiceImpl implements MesWorkOrderService
{
    @Autowired
    private MesWorkOrderMapper mesWorkOrderMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public MesWorkOrder selectMesWorkOrderById(Long id)
    {
        return mesWorkOrderMapper.selectMesWorkOrderById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param mesWorkOrder 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<MesWorkOrder> selectMesWorkOrderList(MesWorkOrder mesWorkOrder)
    {
        return mesWorkOrderMapper.selectMesWorkOrderList(mesWorkOrder);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param mesWorkOrder 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertMesWorkOrder(MesWorkOrder mesWorkOrder)
    {
        mesWorkOrder.setCreateTime(DateUtils.getNowDate());
        return mesWorkOrderMapper.insertMesWorkOrder(mesWorkOrder);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param mesWorkOrder 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateMesWorkOrder(MesWorkOrder mesWorkOrder)
    {
        return mesWorkOrderMapper.updateMesWorkOrder(mesWorkOrder);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteMesWorkOrderByIds(Long[] ids)
    {
        return mesWorkOrderMapper.deleteMesWorkOrderByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteMesWorkOrderById(Long id)
    {
        return mesWorkOrderMapper.deleteMesWorkOrderById(id);
    }
}
