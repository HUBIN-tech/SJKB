package com.ruoyi.common.core.domain.excel;

import com.ruoyi.common.annotation.Excel;

import java.math.BigDecimal;

/**
 * 负责银河平台的订单导出逻辑
 */
public class YinHeOrder {
    /** 订单号 */
    @Excel(name = "订单号")
    private String parOrderSn;

    /** 实际总收费 */
    @Excel(name = "商品总价")
    private BigDecimal orderPrice;

    /** 实际总收费 */
    @Excel(name = "映射后编码")
    private String mappingEncoding;

    public String getParOrderSn() {
        return parOrderSn;
    }

    public void setParOrderSn(String parOrderSn) {
        this.parOrderSn = parOrderSn;
    }

    public BigDecimal getOrderPrice() {
        return orderPrice;
    }

    public void setOrderPrice(BigDecimal orderPrice) {
        this.orderPrice = orderPrice;
    }

    public String getMappingEncoding() {
        return mappingEncoding;
    }

    public void setMappingEncoding(String mappingEncoding) {
        this.mappingEncoding = mappingEncoding;
    }
}
