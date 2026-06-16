package com.ruoyi.system.service.mes.impl;


import java.util.Collections;
import java.util.List;

import com.ruoyi.common.core.domain.mes.MesWareHouse;
import com.ruoyi.common.core.domain.mes.MesWareHouseLog;
import com.ruoyi.system.mapper.mes.MesWareHouseMapper;
import com.ruoyi.system.service.mes.MesWareHouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2026-04-17
 */
@Service
public class MesWareHouseServiceImpl implements MesWareHouseService
{
    @Autowired
    private MesWareHouseMapper mesWareHouseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public MesWareHouse selectMesWareHouseById(Long id)
    {
        return mesWareHouseMapper.selectMesWareHouseById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param mesWareHouse 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<MesWareHouse> selectMesWareHouseList(MesWareHouse mesWareHouse)
    {
        return mesWareHouseMapper.selectMesWareHouseList(mesWareHouse);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param mesWareHouse 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertMesWareHouse(MesWareHouse mesWareHouse)
    {
        return mesWareHouseMapper.insertMesWareHouse(mesWareHouse);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param mesWareHouse 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateMesWareHouse(MesWareHouse mesWareHouse)
    {
        return mesWareHouseMapper.updateMesWareHouse(mesWareHouse);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteMesWareHouseByIds(Long[] ids)
    {
        return mesWareHouseMapper.deleteMesWareHouseByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteMesWareHouseById(Long id)
    {
        return mesWareHouseMapper.deleteMesWareHouseById(id);
    }

    @Override
    public void insertMesWareHouseLog(MesWareHouseLog mesWareHouseLog) {
        mesWareHouseMapper.insertMesWareHouseLog(mesWareHouseLog);
    }

    @Override
    public List<MesWareHouseLog> selectMesWareHouseLogList(MesWareHouseLog mesWareHouseLog) {
        return mesWareHouseMapper.selectMesWareHouseLogList(mesWareHouseLog);
    }
}

