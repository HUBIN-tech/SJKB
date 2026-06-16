package com.ruoyi.common.core.domain.yinHe;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 op_order
 *
 * @author ruoyi
 * @date 2025-12-25
 */
public class OpOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 店铺 */
    @Excel(name = "店铺")
    private Long mallId;

    /** 店铺名 */
    @Excel(name = "店铺名")
    private String mallName;

    /** 订单号 */
    @Excel(name = "订单号")
    private String parentOrderSn;

    /** 子单号 */
    @Excel(name = "子单号")
    private String orderSn;

    /** SKU货号 */
    @Excel(name = "SKU货号")
    private String skuCode;

    /** 图片 */
    @Excel(name = "图片")
    private String thumbUrl;

    /** 图片 */
    @Excel(name = "生产货号")
    private String skuId;

    /** 图片 */
    @Excel(name = "属性")
    private String spec;

    /** 图片 */
    @Excel(name = "实际发货时间")
    private String producedTime;

    public String getSkuId() {
        return skuId;
    }

    public void setSkuId(String skuId) {
        this.skuId = skuId;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getProducedTime() {
        return producedTime;
    }

    public void setProducedTime(String producedTime) {
        this.producedTime = producedTime;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setMallId(Long mallId)
    {
        this.mallId = mallId;
    }

    public Long getMallId()
    {
        return mallId;
    }

    public void setMallName(String mallName)
    {
        this.mallName = mallName;
    }

    public String getMallName()
    {
        return mallName;
    }

    public void setParentOrderSn(String parentOrderSn)
    {
        this.parentOrderSn = parentOrderSn;
    }

    public String getParentOrderSn()
    {
        return parentOrderSn;
    }

    public void setOrderSn(String orderSn)
    {
        this.orderSn = orderSn;
    }

    public String getOrderSn()
    {
        return orderSn;
    }

    public void setSkuCode(String skuCode)
    {
        this.skuCode = skuCode;
    }

    public String getSkuCode()
    {
        return skuCode;
    }

    public void setThumbUrl(String thumbUrl)
    {
        this.thumbUrl = thumbUrl;
    }

    public String getThumbUrl()
    {
        return thumbUrl;
    }

    @Override
    public String toString() {
        return "OpOrder{" +
                "id=" + id +
                ", mallId=" + mallId +
                ", mallName='" + mallName + '\'' +
                ", parentOrderSn='" + parentOrderSn + '\'' +
                ", orderSn='" + orderSn + '\'' +
                ", skuCode='" + skuCode + '\'' +
                ", thumbUrl='" + thumbUrl + '\'' +
                ", skuId='" + skuId + '\'' +
                ", spec='" + spec + '\'' +
                ", producedTime='" + producedTime + '\'' +
                '}';
    }
}

