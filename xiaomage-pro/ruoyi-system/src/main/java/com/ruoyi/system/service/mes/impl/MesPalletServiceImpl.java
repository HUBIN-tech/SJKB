package com.ruoyi.system.service.mes.impl;


import java.util.Collections;
import java.util.List;

import com.ruoyi.common.core.domain.excel.MesPalletUpload;
import com.ruoyi.common.core.domain.mes.MesPallet;
import com.ruoyi.common.core.domain.mes.MesPalletDetail;
import com.ruoyi.system.mapper.mes.MesPalletMapper;
import com.ruoyi.system.service.mes.MesPalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 货盘记录Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-31
 */
@Service
public class MesPalletServiceImpl implements MesPalletService
{
    @Autowired
    private MesPalletMapper mesPalletMapper;

    /**
     * 查询货盘记录
     *
     * @param id 货盘记录主键
     * @return 货盘记录
     */
    @Override
    public MesPallet selectMesPalletById(Long id)
    {
        return mesPalletMapper.selectMesPalletById(id);
    }

    /**
     * 查询货盘记录列表
     *
     * @param mesPallet 货盘记录
     * @return 货盘记录
     */
    @Override
    public List<MesPalletUpload> selectMesPalletList(MesPallet mesPallet)
    {
        return mesPalletMapper.selectMesPalletList(mesPallet);
    }

    /**
     * 新增货盘记录
     *
     * @param mesPallet 货盘记录
     * @return 结果
     */
    @Override
    public int insertMesPallet(MesPallet mesPallet)
    {
        return mesPalletMapper.insertMesPallet(mesPallet);
    }

    /**
     * 修改货盘记录
     *
     * @param mesPallet 货盘记录
     * @return 结果
     */
    @Override
    public int updateMesPallet(MesPallet mesPallet)
    {
        return mesPalletMapper.updateMesPallet(mesPallet);
    }

    /**
     * 批量删除货盘记录
     *
     * @param ids 需要删除的货盘记录主键
     * @return 结果
     */
    @Override
    public int deleteMesPalletByIds(Long[] ids)
    {
        return mesPalletMapper.deleteMesPalletByIds(ids);
    }

    /**
     * 删除货盘记录信息
     *
     * @param id 货盘记录主键
     * @return 结果
     */
    @Override
    public int deleteMesPalletById(Long id)
    {
        return mesPalletMapper.deleteMesPalletById(id);
    }

    @Override
    public int addOrOpdateMesPallet(MesPallet mesPallet) {
        mesPalletMapper.addOrOpdateMesPallet(mesPallet);
        MesPallet mesPallets = mesPalletMapper.getMesPallet(mesPallet);
        return mesPallets.getId().intValue();
    }

    @Override
    public int addOrOpdateMesPalletDetail(MesPalletDetail mesPalletDetail) {
        return mesPalletMapper.addOrOpdateMesPalletDetail(mesPalletDetail);
    }

    @Override
    public List<MesPallet> getIndex(MesPallet mesPallet) {
        return mesPalletMapper.getIndex(mesPallet);
    }

    @Override
    public MesPalletUpload selectMesPalletUploadBySkuCode(String  skuCode) {
        return mesPalletMapper.selectMesPalletUploadBySkuCode(skuCode);
    }

    @Override
    public MesPalletUpload selectMesPalletUploadBySkuCodeSize(String skuCode, String size) {
        return mesPalletMapper.selectMesPalletUploadBySkuCodeSize(skuCode,size);
    }
}

