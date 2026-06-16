package com.ruoyi.common.core.domain.temu;


import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 temu_traffic_acceleration
 *
 * @author ruoyi
 * @date 2026-04-11
 */
public class TemuTrafficAcceleration extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 店铺id */
    @Excel(name = "店铺id")
    private BigInteger mallId;

    /** 店铺名 */
    @Excel(name = "店铺名")
    private String mallName;

    /** 货号 */
    @Excel(name = "货号")
    private String extCode;

    /** SPU ID */
    @Excel(name = "SPU ID")
    private BigInteger spuId;

    /** 操作详情 */
    @Excel(name = "操作详情")
    private String statusRemark;

    /** 状态 */
    @Excel(name = "状态")
    private Integer status;

    /** 价格 */
    @Excel(name = "价格")
    private BigDecimal upPrice;

    /** 执行人Id */
    @Excel(name = "执行人Id")
    private String upUser;

    /** 添加日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date addDate;

    public Date getAddDate() {
        return addDate;
    }

    public void setAddDate(Date addDate) {
        this.addDate = addDate;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setMallId(BigInteger mallId)
    {
        this.mallId = mallId;
    }

    public BigInteger getMallId()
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

    public void setExtCode(String extCode)
    {
        this.extCode = extCode;
    }

    public String getExtCode()
    {
        return extCode;
    }

    public void setSpuId(BigInteger spuId)
    {
        this.spuId = spuId;
    }

    public BigInteger getSpuId()
    {
        return spuId;
    }

    public void setStatusRemark(String statusRemark)
    {
        this.statusRemark = statusRemark;
    }

    public String getStatusRemark()
    {
        return statusRemark;
    }

    public void setStatus(Integer status)
    {
        this.status = status;
    }

    public Integer getStatus()
    {
        return status;
    }

    public void setUpPrice(BigDecimal upPrice)
    {
        this.upPrice = upPrice;
    }

    public BigDecimal getUpPrice()
    {
        return upPrice;
    }

    public void setUpUser(String upUser)
    {
        this.upUser = upUser;
    }

    public String getUpUser()
    {
        return upUser;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("mallId", getMallId())
                .append("mallName", getMallName())
                .append("extCode", getExtCode())
                .append("spuId", getSpuId())
                .append("statusRemark", getStatusRemark())
                .append("status", getStatus())
                .append("upPrice", getUpPrice())
                .append("upUser", getUpUser())
                .append("addDate", getAddDate())
                .toString();
    }
}

