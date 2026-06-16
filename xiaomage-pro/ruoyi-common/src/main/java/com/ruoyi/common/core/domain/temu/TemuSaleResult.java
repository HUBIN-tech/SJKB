package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class TemuSaleResult extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 子账号名 */
    @Excel(name = "店铺名")
    private String mallName;

    /** 修改时间 */
    @Excel(name = "更新时间")
    private String updateDate;

    /** 子账号名 */
    @Excel(name = "SKC")
    private String productSkcId;

    /** 子账号名 */
    @Excel(name = "SPU")
    private String productId;

    /** 子账号名 */
    @Excel(name = "SKC货号")
    private String skcExtCode;


    /** 颜色 + 尺码 */
    @Excel(name = "颜色")
    private String className;

    /** 尺码颜色的SKU ID */
    @Excel(name = "颜色skc")
    private String productSkuId;

    /** 尺码颜色的SKU货号 */
    @Excel(name = "颜色skc货号")
    private String skuExtCode;

    /** 今日销售数据 */
    @Excel(name = "今日销售数据")
    private Integer todaySaleVolume;

    /** 近7天销售数据 */
    @Excel(name = "近7天销售数据")
    private Integer lastSevenDaysSaleVolume;

    /** 近30天销售数据 */
    @Excel(name = "近30天销售数据")
    private Integer lastThirtyDaysSaleVolume;

    /** 已创建备货单待发货库存 */
    @Excel(name = "已创建备货单待发货库存")
    private Integer waitDeliveryInventoryNum;

    /** 仓内可用库存 */
    @Excel(name = "仓内可用库存")
    private Integer wareHouseInventoryNum;

    /** 已发货库存 */
    @Excel(name = "已发货库存")
    private Integer waitReceiveNum;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public String getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }

    public String getProductSkcId() {
        return productSkcId;
    }

    public void setProductSkcId(String productSkcId) {
        this.productSkcId = productSkcId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getSkcExtCode() {
        return skcExtCode;
    }

    public void setSkcExtCode(String skcExtCode) {
        this.skcExtCode = skcExtCode;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getProductSkuId() {
        return productSkuId;
    }

    public void setProductSkuId(String productSkuId) {
        this.productSkuId = productSkuId;
    }

    public String getSkuExtCode() {
        return skuExtCode;
    }

    public void setSkuExtCode(String skuExtCode) {
        this.skuExtCode = skuExtCode;
    }

    public Integer getTodaySaleVolume() {
        return todaySaleVolume;
    }

    public void setTodaySaleVolume(Integer todaySaleVolume) {
        this.todaySaleVolume = todaySaleVolume;
    }

    public Integer getLastSevenDaysSaleVolume() {
        return lastSevenDaysSaleVolume;
    }

    public void setLastSevenDaysSaleVolume(Integer lastSevenDaysSaleVolume) {
        this.lastSevenDaysSaleVolume = lastSevenDaysSaleVolume;
    }

    public Integer getLastThirtyDaysSaleVolume() {
        return lastThirtyDaysSaleVolume;
    }

    public void setLastThirtyDaysSaleVolume(Integer lastThirtyDaysSaleVolume) {
        this.lastThirtyDaysSaleVolume = lastThirtyDaysSaleVolume;
    }

    public Integer getWaitDeliveryInventoryNum() {
        return waitDeliveryInventoryNum;
    }

    public void setWaitDeliveryInventoryNum(Integer waitDeliveryInventoryNum) {
        this.waitDeliveryInventoryNum = waitDeliveryInventoryNum;
    }

    public Integer getWareHouseInventoryNum() {
        return wareHouseInventoryNum;
    }

    public void setWareHouseInventoryNum(Integer wareHouseInventoryNum) {
        this.wareHouseInventoryNum = wareHouseInventoryNum;
    }

    public Integer getWaitReceiveNum() {
        return waitReceiveNum;
    }

    public void setWaitReceiveNum(Integer waitReceiveNum) {
        this.waitReceiveNum = waitReceiveNum;
    }

    @Override
    public String toString() {
        return "TemuSaleResult{" +
                "id=" + id +
                ", mallName='" + mallName + '\'' +
                ", updateDate='" + updateDate + '\'' +
                ", productSkcId='" + productSkcId + '\'' +
                ", productId='" + productId + '\'' +
                ", skcExtCode='" + skcExtCode + '\'' +
                ", className='" + className + '\'' +
                ", productSkuId='" + productSkuId + '\'' +
                ", skuExtCode='" + skuExtCode + '\'' +
                ", todaySaleVolume=" + todaySaleVolume +
                ", lastSevenDaysSaleVolume=" + lastSevenDaysSaleVolume +
                ", lastThirtyDaysSaleVolume=" + lastThirtyDaysSaleVolume +
                ", waitDeliveryInventoryNum=" + waitDeliveryInventoryNum +
                ", wareHouseInventoryNum=" + wareHouseInventoryNum +
                ", waitReceiveNum=" + waitReceiveNum +
                '}';
    }
}
