package com.ruoyi.common.core.domain.excel;

import com.ruoyi.common.annotation.Excel;

import java.math.BigDecimal;

/**
 * 负责订单的各种运费导入
 */
public class AfterSalesRefund {

    /** PO单号 */
    @Excel(name = "PO单号")
    private String parOrderSn;

    /** 单据号 */
    @Excel(name = "单据号")
    private String orderSn;

    /** 交易类型 */
    @Excel(name = "交易类型")
    private String orderType;

    /** 结算金额 */
    @Excel(name = "结算金额")
    private BigDecimal orderPrice;

    /** 币种 */
    @Excel(name = "币种")
    private String priceType;

    /** 违规单号 */
    @Excel(name = "违规单号")
    private String wgOrderSn;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private String hywgOrderSn;

    /** 支出金额 */
    @Excel(name = "结算金额")
    private BigDecimal payPrice;


    public String getParOrderSn() {
        return parOrderSn;
    }

    public void setParOrderSn(String parOrderSn) {
        this.parOrderSn = parOrderSn;
    }

    public String getOrderSn() {
        return orderSn;
    }

    public void setOrderSn(String orderSn) {
        this.orderSn = orderSn;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public BigDecimal getOrderPrice() {
        return orderPrice;
    }

    public void setOrderPrice(BigDecimal orderPrice) {
        this.orderPrice = orderPrice;
    }

    public String getPriceType() {
        return priceType;
    }

    public void setPriceType(String priceType) {
        this.priceType = priceType;
    }

    public String getWgOrderSn() {
        return wgOrderSn;
    }

    public void setWgOrderSn(String wgOrderSn) {
        this.wgOrderSn = wgOrderSn;
    }

    public String getHywgOrderSn() {
        return hywgOrderSn;
    }

    public void setHywgOrderSn(String hywgOrderSn) {
        this.hywgOrderSn = hywgOrderSn;
    }

    public BigDecimal getPayPrice() {
        return payPrice;
    }

    public void setPayPrice(BigDecimal payPrice) {
        this.payPrice = payPrice;
    }
}
