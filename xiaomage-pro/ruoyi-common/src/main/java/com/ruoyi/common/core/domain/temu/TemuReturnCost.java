package com.ruoyi.common.core.domain.temu;


import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigInteger;

/**
 * 【请填写功能名称】对象 temu_return_cost
 *
 * @author ruoyi
 * @date 2026-02-02
 */
public class TemuReturnCost extends BaseEntity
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

    /** 账务id */
    @Excel(name = "账务id")
    private String reconciliationId;

    /** 运单号 */
    @Excel(name = "运单号")
    private String wayBillSn;

    /** PO单号 */
    @Excel(name = "PO单号")
    private String parentOrderSn;

    /** 账单类型 */
    @Excel(name = "账单类型")
    private String deductTypeDesc;

    /** 金额 */
    @Excel(name = "金额")
    private String totalCharge;

    /** 币种 */
    @Excel(name = "币种")
    private String sellerCurrency;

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

    public void setReconciliationId(String reconciliationId)
    {
        this.reconciliationId = reconciliationId;
    }

    public String getReconciliationId()
    {
        return reconciliationId;
    }

    public void setWayBillSn(String wayBillSn)
    {
        this.wayBillSn = wayBillSn;
    }

    public String getWayBillSn()
    {
        return wayBillSn;
    }

    public void setParentOrderSn(String parentOrderSn)
    {
        this.parentOrderSn = parentOrderSn;
    }

    public String getParentOrderSn()
    {
        return parentOrderSn;
    }

    public void setDeductTypeDesc(String deductTypeDesc)
    {
        this.deductTypeDesc = deductTypeDesc;
    }

    public String getDeductTypeDesc()
    {
        return deductTypeDesc;
    }

    public void setTotalCharge(String totalCharge)
    {
        this.totalCharge = totalCharge;
    }

    public String getTotalCharge()
    {
        return totalCharge;
    }

    public void setSellerCurrency(String sellerCurrency)
    {
        this.sellerCurrency = sellerCurrency;
    }

    public String getSellerCurrency()
    {
        return sellerCurrency;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("mallId", getMallId())
                .append("mallName", getMallName())
                .append("reconciliationId", getReconciliationId())
                .append("wayBillSn", getWayBillSn())
                .append("parentOrderSn", getParentOrderSn())
                .append("deductTypeDesc", getDeductTypeDesc())
                .append("totalCharge", getTotalCharge())
                .append("sellerCurrency", getSellerCurrency())
                .toString();
    }
}
