package com.ruoyi.system.service.mes;


import com.ruoyi.system.domain.mes.MesWorkOrder;

import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2025-12-29
 */
public interface MesWorkOrderService
{
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public MesWorkOrder selectMesWorkOrderById(Long id);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param mesWorkOrder 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<MesWorkOrder> selectMesWorkOrderList(MesWorkOrder mesWorkOrder);

    /**
     * 新增【请填写功能名称】
     *
     * @param mesWorkOrder 【请填写功能名称】
     * @return 结果
     */
    public int insertMesWorkOrder(MesWorkOrder mesWorkOrder);

    /**
     * 修改【请填写功能名称】
     *
     * @param mesWorkOrder 【请填写功能名称】
     * @return 结果
     */
    public int updateMesWorkOrder(MesWorkOrder mesWorkOrder);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteMesWorkOrderByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteMesWorkOrderById(Long id);
}
