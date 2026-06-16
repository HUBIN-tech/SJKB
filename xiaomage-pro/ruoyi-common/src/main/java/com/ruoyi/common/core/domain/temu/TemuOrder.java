package com.ruoyi.common.core.domain.temu;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class TemuOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 子账号ID */
    private BigInteger mallId;

    /** 子账号名 */
    @Excel(name = "店铺名")
    private String mallName;

    /** 订单号 */
    @Excel(name = "订单号")
    private String parentOrderSn;

    /** 订单状态 */
    @Excel(name = "订单状态")
    private String parentOrderStatus;

    /** 子单号 */
    @Excel(name = "子单号")
    private String orderSn;

    /** 子单状态 */
    @Excel(name = "子单状态")
    private String orderStatus;

    /** 子单数量 */
    @Excel(name = "子单数量")
    private Integer orderNum;

    /** skuId */
    private String productSkuId;

    /** skcId */
    private String productSkcId;

    /** spuId */
    private String productSpuId;

    /** SKU货号 */
    @Excel(name = "SKU货号")
    private String extCode;

    /** 映射后编码 */
    @Excel(name = "映射后编码")
    private String mappingEncoding;

    /** 运单号 */
    @Excel(name = "运单号")
    private String trackingNumber;

    /** 包裹号 */
    @Excel(name = "包裹号")
    private String packageSn;

    /** 物流商 */
    @Excel(name = "物流商")
    private String companyName;

    /** 发货仓 */
    @Excel(name = "发货仓")
    private String sendWarehouseName;

    /** 订单创建时间 */
    @Excel(name = "订单创建时间",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date parentOrderTimeStr;

    @Excel(name = "订单确认时间",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date parentConfirmTimeStr;

    @Excel(name = "订单待发货时间",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date parentOrderPendingEndTimeStr;

    @Excel(name = "要求最晚发货时间",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date expectShipLatestTimeStr;

    @Excel(name = "实际发货时间",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date parentShippingTimeStr;

    @Excel(name = "预计送达时间",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date expectDeliveryEndTimeStr;

    @Excel(name = "实际签收时间",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date parentReceiptTimeStr;

    @Excel(name = "款式")
    private String styleName;

    private BigDecimal cost;

    @Excel(name = "成本")
    private BigDecimal realCost;

    @Excel(name = "违规金额")
    private BigDecimal violationPrice;

    @Excel(name = "结算-交易收入")
    private BigDecimal transaction;

    @Excel(name = "结算-售后退款")
    private BigDecimal afterSales;

    @Excel(name = "结算-运费收入")
    private BigDecimal freightRevenue;

    @Excel(name = "结算-运费退款")
    private BigDecimal freightRefund;

    @Excel(name = "推广费")
    private BigDecimal promotionPrice;

    @Excel(name = "实际运费")
    private BigDecimal carriagePrice;

    @Excel(name = "退货运费")
    private BigDecimal returnCarriagePrice;

    @Excel(name = "其余费用(场地人工...)")
    private BigDecimal extraPrice;

    @Excel(name = "颜色/尺码")
    private String originalSpecName;

    private String userName;//查询用

    public String getUserName() {
        return userName;
    }

    public BigDecimal getReturnCarriagePrice() {
        return returnCarriagePrice;
    }

    public void setReturnCarriagePrice(BigDecimal returnCarriagePrice) {
        this.returnCarriagePrice = returnCarriagePrice;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public BigDecimal getViolationPrice() {
        return violationPrice;
    }

    public void setViolationPrice(BigDecimal violationPrice) {
        this.violationPrice = violationPrice;
    }

    public String getOriginalSpecName() {
        return originalSpecName;
    }

    public void setOriginalSpecName(String originalSpecName) {
        this.originalSpecName = originalSpecName;
    }

    public BigDecimal getPromotionPrice() {
        return promotionPrice;
    }

    public void setPromotionPrice(BigDecimal promotionPrice) {
        this.promotionPrice = promotionPrice;
    }

    public BigDecimal getCarriagePrice() {
        return carriagePrice;
    }

    public void setCarriagePrice(BigDecimal carriagePrice) {
        this.carriagePrice = carriagePrice;
    }

    public BigDecimal getExtraPrice() {
        return extraPrice;
    }

    public void setExtraPrice(BigDecimal extraPrice) {
        this.extraPrice = extraPrice;
    }

    public BigDecimal getTransaction() {
        return transaction;
    }

    public void setTransaction(BigDecimal transaction) {
        this.transaction = transaction;
    }

    public BigDecimal getAfterSales() {
        return afterSales;
    }

    public void setAfterSales(BigDecimal afterSales) {
        this.afterSales = afterSales;
    }

    public BigDecimal getFreightRevenue() {
        return freightRevenue;
    }

    public void setFreightRevenue(BigDecimal freightRevenue) {
        this.freightRevenue = freightRevenue;
    }

    public BigDecimal getFreightRefund() {
        return freightRefund;
    }

    public void setFreightRefund(BigDecimal freightRefund) {
        this.freightRefund = freightRefund;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigInteger getMallId() {
        return mallId;
    }

    public void setMallId(BigInteger mallId) {
        this.mallId = mallId;
    }

    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public String getParentOrderSn() {
        return parentOrderSn;
    }

    public void setParentOrderSn(String parentOrderSn) {
        this.parentOrderSn = parentOrderSn;
    }

    public String getParentOrderStatus() {
        return parentOrderStatus;
    }

    public void setParentOrderStatus(String parentOrderStatus) {
        this.parentOrderStatus = parentOrderStatus;
    }

    public String getOrderSn() {
        return orderSn;
    }

    public void setOrderSn(String orderSn) {
        this.orderSn = orderSn;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Integer getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(Integer orderNum) {
        this.orderNum = orderNum;
    }

    public String getExtCode() {
        return extCode;
    }

    public void setExtCode(String extCode) {
        this.extCode = extCode;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getPackageSn() {
        return packageSn;
    }

    public void setPackageSn(String packageSn) {
        this.packageSn = packageSn;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getSendWarehouseName() {
        return sendWarehouseName;
    }

    public void setSendWarehouseName(String sendWarehouseName) {
        this.sendWarehouseName = sendWarehouseName;
    }

    public Date getParentOrderTimeStr() {
        return parentOrderTimeStr;
    }

    public void setParentOrderTimeStr(Date parentOrderTimeStr) {
        this.parentOrderTimeStr = parentOrderTimeStr;
    }

    public Date getParentConfirmTimeStr() {
        return parentConfirmTimeStr;
    }

    public void setParentConfirmTimeStr(Date parentConfirmTimeStr) {
        this.parentConfirmTimeStr = parentConfirmTimeStr;
    }

    public Date getParentOrderPendingEndTimeStr() {
        return parentOrderPendingEndTimeStr;
    }

    public void setParentOrderPendingEndTimeStr(Date parentOrderPendingEndTimeStr) {
        this.parentOrderPendingEndTimeStr = parentOrderPendingEndTimeStr;
    }

    public Date getExpectShipLatestTimeStr() {
        return expectShipLatestTimeStr;
    }

    public void setExpectShipLatestTimeStr(Date expectShipLatestTimeStr) {
        this.expectShipLatestTimeStr = expectShipLatestTimeStr;
    }

    public Date getParentShippingTimeStr() {
        return parentShippingTimeStr;
    }

    public void setParentShippingTimeStr(Date parentShippingTimeStr) {
        this.parentShippingTimeStr = parentShippingTimeStr;
    }

    public Date getExpectDeliveryEndTimeStr() {
        return expectDeliveryEndTimeStr;
    }

    public void setExpectDeliveryEndTimeStr(Date expectDeliveryEndTimeStr) {
        this.expectDeliveryEndTimeStr = expectDeliveryEndTimeStr;
    }

    public Date getParentReceiptTimeStr() {
        return parentReceiptTimeStr;
    }

    public void setParentReceiptTimeStr(Date parentReceiptTimeStr) {
        this.parentReceiptTimeStr = parentReceiptTimeStr;
    }

    public String getStyleName() {
        return styleName;
    }

    public void setStyleName(String styleName) {
        this.styleName = styleName;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public BigDecimal getRealCost() {
        return realCost;
    }

    public void setRealCost(BigDecimal realCost) {
        this.realCost = realCost;
    }

    public String getProductSkuId() {
        return productSkuId;
    }

    public void setProductSkuId(String productSkuId) {
        this.productSkuId = productSkuId;
    }

    public String getProductSkcId() {
        return productSkcId;
    }

    public void setProductSkcId(String productSkcId) {
        this.productSkcId = productSkcId;
    }

    public String getProductSpuId() {
        return productSpuId;
    }

    public void setProductSpuId(String productSpuId) {
        this.productSpuId = productSpuId;
    }

    public String getMappingEncoding() {
        return mappingEncoding;
    }

    public void setMappingEncoding(String mappingEncoding) {
        this.mappingEncoding = mappingEncoding;
    }


    @Override
    public String toString() {
        return "TemuOrder{" +
                "id=" + id +
                ", mallId=" + mallId +
                ", mallName='" + mallName + '\'' +
                ", parentOrderSn='" + parentOrderSn + '\'' +
                ", parentOrderStatus='" + parentOrderStatus + '\'' +
                ", orderSn='" + orderSn + '\'' +
                ", orderStatus='" + orderStatus + '\'' +
                ", orderNum=" + orderNum +
                ", productSkuId='" + productSkuId + '\'' +
                ", productSkcId='" + productSkcId + '\'' +
                ", productSpuId='" + productSpuId + '\'' +
                ", extCode='" + extCode + '\'' +
                ", mappingEncoding='" + mappingEncoding + '\'' +
                ", trackingNumber='" + trackingNumber + '\'' +
                ", packageSn='" + packageSn + '\'' +
                ", companyName='" + companyName + '\'' +
                ", sendWarehouseName='" + sendWarehouseName + '\'' +
                ", parentOrderTimeStr=" + parentOrderTimeStr +
                ", parentConfirmTimeStr=" + parentConfirmTimeStr +
                ", parentOrderPendingEndTimeStr=" + parentOrderPendingEndTimeStr +
                ", expectShipLatestTimeStr=" + expectShipLatestTimeStr +
                ", parentShippingTimeStr=" + parentShippingTimeStr +
                ", expectDeliveryEndTimeStr=" + expectDeliveryEndTimeStr +
                ", parentReceiptTimeStr=" + parentReceiptTimeStr +
                ", styleName='" + styleName + '\'' +
                ", cost=" + cost +
                ", realCost=" + realCost +
                ", violationPrice=" + violationPrice +
                ", transaction=" + transaction +
                ", afterSales=" + afterSales +
                ", freightRevenue=" + freightRevenue +
                ", freightRefund=" + freightRefund +
                ", promotionPrice=" + promotionPrice +
                ", carriagePrice=" + carriagePrice +
                ", returnCarriagePrice=" + returnCarriagePrice +
                ", extraPrice=" + extraPrice +
                ", originalSpecName='" + originalSpecName + '\'' +
                ", userName='" + userName + '\'' +
                '}';
    }
}
