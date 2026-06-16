package com.ruoyi.system.service.mes;


import com.ruoyi.common.core.domain.excel.MesPalletUpload;
import com.ruoyi.common.core.domain.mes.MesPallet;
import com.ruoyi.common.core.domain.mes.MesPalletDetail;

import java.util.List;

/**
 * 货盘记录Service接口
 *
 * @author ruoyi
 * @date 2025-12-31
 */
public interface MesPalletService
{
    /**
     * 查询货盘记录
     *
     * @param id 货盘记录主键
     * @return 货盘记录
     */
    public MesPallet selectMesPalletById(Long id);

    /**
     * 查询货盘记录列表
     *
     * @param mesPallet 货盘记录
     * @return 货盘记录集合
     */
    public List<MesPalletUpload> selectMesPalletList(MesPallet mesPallet);

    /**
     * 新增货盘记录
     *
     * @param mesPallet 货盘记录
     * @return 结果
     */
    public int insertMesPallet(MesPallet mesPallet);

    /**
     * 修改货盘记录
     *
     * @param mesPallet 货盘记录
     * @return 结果
     */
    public int updateMesPallet(MesPallet mesPallet);

    /**
     * 批量删除货盘记录
     *
     * @param ids 需要删除的货盘记录主键集合
     * @return 结果
     */
    public int deleteMesPalletByIds(Long[] ids);

    /**
     * 删除货盘记录信息
     *
     * @param id 货盘记录主键
     * @return 结果
     */
    public int deleteMesPalletById(Long id);

    public int addOrOpdateMesPallet(MesPallet mesPallet);

    int addOrOpdateMesPalletDetail(MesPalletDetail mesPalletDetail);

    List<MesPallet> getIndex(MesPallet mesPallet);

    MesPalletUpload selectMesPalletUploadBySkuCode(String id);

    MesPalletUpload selectMesPalletUploadBySkuCodeSize(String skuCode, String size);
}

