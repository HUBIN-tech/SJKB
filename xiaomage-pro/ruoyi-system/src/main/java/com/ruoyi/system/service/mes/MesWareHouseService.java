package com.ruoyi.system.service.mes;


import com.ruoyi.common.core.domain.mes.MesWareHouse;
import com.ruoyi.common.core.domain.mes.MesWareHouseLog;

import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2026-04-17
 */
public interface MesWareHouseService
{
    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public MesWareHouse selectMesWareHouseById(Long id);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param mesWareHouse 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<MesWareHouse> selectMesWareHouseList(MesWareHouse mesWareHouse);

    /**
     * 新增【请填写功能名称】
     *
     * @param mesWareHouse 【请填写功能名称】
     * @return 结果
     */
    public int insertMesWareHouse(MesWareHouse mesWareHouse);

    /**
     * 修改【请填写功能名称】
     *
     * @param mesWareHouse 【请填写功能名称】
     * @return 结果
     */
    public int updateMesWareHouse(MesWareHouse mesWareHouse);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteMesWareHouseByIds(Long[] ids);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteMesWareHouseById(Long id);

    void insertMesWareHouseLog(MesWareHouseLog mesWareHouseLog);

    List<MesWareHouseLog> selectMesWareHouseLogList(MesWareHouseLog mesWareHouseLog);
}

