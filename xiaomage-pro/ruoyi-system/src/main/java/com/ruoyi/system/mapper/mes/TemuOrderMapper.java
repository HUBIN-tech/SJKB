package com.ruoyi.system.mapper.mes;

import com.ruoyi.common.core.domain.temu.*;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

public interface TemuOrderMapper {
    TemuOrder getTemuOrder(TemuOrder temuOrder);

    Integer saveTemuOrder(TemuOrder temuOrder);

    Integer updateTemuOrder(TemuOrder temuOrder);

    List<TemuOrder> getTemuOrderList(TemuOrder temuOrder);

    Integer updatePromotionPrice(@Param("beginTime")String beginTime,@Param("endTime")String endTime,@Param("avgPrice") BigDecimal avgPrice,@Param("mallId") BigInteger mallId);

    int insertTemuOrders(@Param("temuOrderList")List<TemuOrder> temuOrderList);

    TemuSkuCode getExtCode(@Param("extCode")String extCode);

    Integer savetemuSkuCode(TemuSkuCode temuSkuCode);

    List<TemuOrder> getTemuOrderShopList(TemuOrder temuOrder);

    List<TemuOrder> getSkuCodeList(TemuOrder temuOrder);

    Integer saveOrUpTemuOrder(TemuOrder temuOrder);

    Integer updateViolationPrice(@Param("parentOrderSn")String parentOrderSn,@Param("violationPrice")BigDecimal violationPrice);

    Integer updateFreightRevenue(@Param("parentOrderSn")String parentOrderSn, @Param("freightRevenue")BigDecimal freightRevenue);

    Integer updateFreightRefund(@Param("parentOrderSn")String parentOrderSn, @Param("freightRefund")BigDecimal freightRefund);

    Integer updateAfterSales(@Param("orderSn")String orderSn, @Param("afterSales")BigDecimal afterSales);

    Integer updateTransaction(@Param("orderSn")String orderSn, @Param("transaction")BigDecimal transaction);

    Integer updateCarriagePrice(@Param("parentOrderSn")String parentOrderSn,@Param("carriagePrice")BigDecimal carriagePrice);

    List<TemuOrder> getTemuOrderListByCarr(TemuOrder temuOrder);

    TemuOrderSkuCode getTemuOrderSkuCode(TemuOrderSkuCode temuOrderSkuCode);

    Integer saveTemuOrderSkuCode(TemuOrderSkuCode uptemuOrderSkuCode);

    Integer updateTemuOrderSkuCode(TemuOrderSkuCode uptemuOrderSkuCode);

    TemuTargetAppeals getTemuTargetAppeal(TemuTargetAppeals temuTargetAppeals);

    Integer saveTemuTargetAppeals(TemuTargetAppeals temuTargetAppeals);

    Integer updateTemuTargetAppeals(TemuTargetAppeals temuTargetAppeals);

    @Select("SELECT IFNULL(SUM(violation_price),0) AS violation_price FROM temu_target_appeals WHERE parent_order_sn = #{parentOrderSn}")
    BigDecimal getViolationPrice(@Param("parentOrderSn") String parentOrderSn);

    Integer updateCost(@Param("parentOrderSn")String parOrderSn,@Param("cost")BigDecimal cost,@Param("mappingEncoding")String mappingEncoding);

    List<TemuOrder> getTemuOrderList01(TemuOrder temuOrder);

    void updateRealCost(@Param("parentOrderSn")String parOrderSn);

    TemuOrder totalNum(TemuOrder temuOrder);

    List<TemuOrderUpload> getTemuOrderUploadList(TemuOrder temuOrder);


    /**
     * 查询货号库存
     *
     * @param id 货号库存主键
     * @return 货号库存
     */
    public TemuOrderSkuCode selectTemuOrderSkuCodeById(Long id);


    /**
     * 新增货号库存
     *
     * @param temuOrderSkuCode 货号库存
     * @return 结果
     */
    public int insertTemuOrderSkuCode(TemuOrderSkuCode temuOrderSkuCode);

    /**
     * 删除货号库存
     *
     * @param id 货号库存主键
     * @return 结果
     */
    public int deleteTemuOrderSkuCodeById(Long id);

    /**
     * 批量删除货号库存
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTemuOrderSkuCodeByIds(Long[] ids);

    List<TemuOrder> getTemuSpuId(@Param("beginTime")String beginTime,@Param("endTime")String endTime,@Param("mallId")BigInteger mallId);
}
