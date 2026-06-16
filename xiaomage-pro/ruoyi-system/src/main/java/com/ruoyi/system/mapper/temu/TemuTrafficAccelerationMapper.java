package com.ruoyi.system.mapper.temu;


import com.ruoyi.common.core.domain.temu.TemuTrafficAcceleration;

import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 *
 * @author ruoyi
 * @date 2026-04-11
 */
public interface TemuTrafficAccelerationMapper
{
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public TemuTrafficAcceleration selectTemuTrafficAccelerationById(Long id);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuTrafficAcceleration 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TemuTrafficAcceleration> selectTemuTrafficAccelerationList(TemuTrafficAcceleration temuTrafficAcceleration);

    /**
     * 新增【请填写功能名称】
     *
     * @param temuTrafficAcceleration 【请填写功能名称】
     * @return 结果
     */
    public int insertTemuTrafficAcceleration(TemuTrafficAcceleration temuTrafficAcceleration);

    /**
     * 修改【请填写功能名称】
     *
     * @param temuTrafficAcceleration 【请填写功能名称】
     * @return 结果
     */
    public int updateTemuTrafficAcceleration(TemuTrafficAcceleration temuTrafficAcceleration);

    /**
     * 删除【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTemuTrafficAccelerationById(Long id);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTemuTrafficAccelerationByIds(Long[] ids);
}
