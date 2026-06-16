package com.ruoyi.common.core.domain.temu;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class TemuSkuAvgSale extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    private Long id;

    /**
     * SKU货号
     */
    @Excel(name = "SKU货号")
    private String skuCode;

    /**
     * spuId
     */
    @Excel(name = "spuId")
    private String spuId;

    /**
     * 平均销售额
     */
    @Excel(name = "平均销售额")
    private BigDecimal avgSale;

    /**
     * 日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date addDate;

    /**
     * 店铺id
     */
    @Excel(name = "店铺id")
    private BigInteger mallId;

    /**
     * 店铺名称
     */
    @Excel(name = "店铺名称")
    private String mallName;

    @Excel(name = "数量")
    private Integer num;

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setSkuCode(String skuCode) {
        this.skuCode = skuCode;
    }

    public String getSkuCode() {
        return skuCode;
    }

    public void setSpuId(String spuId) {
        this.spuId = spuId;
    }

    public String getSpuId() {
        return spuId;
    }

    public void setAvgSale(BigDecimal avgSale) {
        this.avgSale = avgSale;
    }

    public BigDecimal getAvgSale() {
        return avgSale;
    }

    public void setAddDate(Date addDate) {
        this.addDate = addDate;
    }

    public Date getAddDate() {
        return addDate;
    }

    public void setMallId(BigInteger mallId) {
        this.mallId = mallId;
    }

    public BigInteger getMallId() {
        return mallId;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public String getMallName() {
        return mallName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("skuCode", getSkuCode())
                .append("spuId", getSpuId())
                .append("avgSale", getAvgSale())
                .append("addDate", getAddDate())
                .append("mallId", getMallId())
                .append("mallName", getMallName())
                .append("num", getNum())
                .toString();
    }
}