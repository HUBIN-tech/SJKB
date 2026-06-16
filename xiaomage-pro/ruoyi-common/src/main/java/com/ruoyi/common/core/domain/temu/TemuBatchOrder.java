package com.ruoyi.common.core.domain.temu;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigInteger;
import java.util.Date;

/**
 * temu合作仓比对对象 temu_batch_order
 *
 * @author 哇哈哈
 * @date 2026-05-12
 */
public class TemuBatchOrder extends BaseEntity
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

    /** 订单号 */
    @Excel(name = "订单号")
    private String parentOrderSn;

    /** 批次订单号 */
    @Excel(name = "批次订单号")
    private String batchOrderNo;

    /** 是否存在 */
    @Excel(name = "是否存在")
    private String ifHave;

    /** 订单创建时间 */
    @Excel(name = "订单创建时间")
    private String createDate;

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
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

    public void setParentOrderSn(String parentOrderSn)
    {
        this.parentOrderSn = parentOrderSn;
    }

    public String getParentOrderSn()
    {
        return parentOrderSn;
    }

    public void setBatchOrderNo(String batchOrderNo)
    {
        this.batchOrderNo = batchOrderNo;
    }

    public String getBatchOrderNo()
    {
        return batchOrderNo;
    }

    public void setIfHave(String ifHave)
    {
        this.ifHave = ifHave;
    }

    public String getIfHave()
    {
        return ifHave;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("mallId", getMallId())
                .append("mallName", getMallName())
                .append("mallId", getMallId())
                .append("createDate", getCreateDate())
                .append("batchOrderNo", getBatchOrderNo())
                .append("ifHave", getIfHave())
                .toString();
    }
}

