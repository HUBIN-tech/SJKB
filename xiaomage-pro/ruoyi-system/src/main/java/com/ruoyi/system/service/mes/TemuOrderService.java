package com.ruoyi.system.service.mes;

import com.ruoyi.common.core.domain.mes.*;
import com.ruoyi.common.core.domain.temu.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

public interface TemuOrderService
{
    TemuOrder getTemuOrder(TemuOrder temuOrder);

    Integer saveOrUpdate(TemuOrder temuOrder);

    List<TemuOrder> getTemuOrderList(TemuOrder temuOrder);

    Integer updatePromotionPrice(String beginTime,String endTime, BigDecimal avgPrice, BigInteger mallId);

    void insertTemuOrders(List<TemuOrder> insert);

    void updateTemuOrders(List<TemuOrder> update);

    TemuSkuCode getExtCode(String extCode);

    List<TemuOrder> getTemuOrderShopList(TemuOrder temuOrder);

    List<TemuOrder> getSkuCodeList(TemuOrder temuOrder);

    void updateTemuOrder(TemuOrder temuOrder);

    void updateViolationPrice(String parentOrderSn, BigDecimal violationPrice);

    void updateTransaction(String orderSn, BigDecimal transaction);

    void updateAfterSales(String orderSn, BigDecimal afterSales);

    void updateFreightRevenue(String parentOrderSn, BigDecimal freightRevenue);

    void updateFreightRefund(String parentOrderSn, BigDecimal freightRefund);

    void updateCarriagePrice(String parentOrderSn, BigDecimal carriagePrice);

    List<TemuOrder> getTemuOrderListByCarr(TemuOrder temuOrder);

    TemuOrderSkuCode getTemuOrderSkuCode(TemuOrderSkuCode temuOrderSkuCode);

    Integer saveOrUpdateTemuOrderSkuCode(TemuOrderSkuCode uptemuOrderSkuCode);

    BigDecimal  saveOrUpdatetemuTargetAppeals(TemuTargetAppeals temuTargetAppeals);

    void updateCost(String parOrderSn, BigDecimal cost,String mappingEncoding);

    List<TemuOrder> getTemuOrderList01(TemuOrder temuOrder);

    TemuOrder totalNum(TemuOrder temuOrder);

    List<TemuOrderUpload> getTemuOrderUploadList(TemuOrder temuOrder);


    public TemuOrderSkuCode selectTemuOrderSkuCodeById(Long id);

    /**
     * 新增货号库存
     *
     * @param temuOrderSkuCode 货号库存
     * @return 结果
     */
    public int insertTemuOrderSkuCode(TemuOrderSkuCode temuOrderSkuCode);

    /**
     * 修改货号库存
     *
     * @param temuOrderSkuCode 货号库存
     * @return 结果
     */
    public int updateTemuOrderSkuCode(TemuOrderSkuCode temuOrderSkuCode);

    /**
     * 批量删除货号库存
     *
     * @param ids 需要删除的货号库存主键集合
     * @return 结果
     */
    public int deleteTemuOrderSkuCodeByIds(Long[] ids);

    /**
     * 删除货号库存信息
     *
     * @param id 货号库存主键
     * @return 结果
     */
    public int deleteTemuOrderSkuCodeById(Long id);

    List<TemuOrder> getTemuSpuId(String beginTime, String endTime, MesSys mesSys);
}
