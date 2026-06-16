package com.ruoyi.system.service.Temu.Impl;


import java.util.List;

import com.ruoyi.common.core.domain.temu.TemuTrafficAcceleration;
import com.ruoyi.system.mapper.temu.TemuTrafficAccelerationMapper;
import com.ruoyi.system.service.Temu.TemuTrafficAccelerationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2026-04-11
 */
@Service
public class TemuTrafficAccelerationServiceImpl implements TemuTrafficAccelerationService
{
    @Autowired
    private TemuTrafficAccelerationMapper temuTrafficAccelerationMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public TemuTrafficAcceleration selectTemuTrafficAccelerationById(Long id)
    {
        return temuTrafficAccelerationMapper.selectTemuTrafficAccelerationById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param temuTrafficAcceleration 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TemuTrafficAcceleration> selectTemuTrafficAccelerationList(TemuTrafficAcceleration temuTrafficAcceleration)
    {
        return temuTrafficAccelerationMapper.selectTemuTrafficAccelerationList(temuTrafficAcceleration);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param temuTrafficAcceleration 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertTemuTrafficAcceleration(TemuTrafficAcceleration temuTrafficAcceleration)
    {
        return temuTrafficAccelerationMapper.insertTemuTrafficAcceleration(temuTrafficAcceleration);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param temuTrafficAcceleration 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateTemuTrafficAcceleration(TemuTrafficAcceleration temuTrafficAcceleration)
    {
        return temuTrafficAccelerationMapper.updateTemuTrafficAcceleration(temuTrafficAcceleration);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTemuTrafficAccelerationByIds(Long[] ids)
    {
        return temuTrafficAccelerationMapper.deleteTemuTrafficAccelerationByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTemuTrafficAccelerationById(Long id)
    {
        return temuTrafficAccelerationMapper.deleteTemuTrafficAccelerationById(id);
    }
}
