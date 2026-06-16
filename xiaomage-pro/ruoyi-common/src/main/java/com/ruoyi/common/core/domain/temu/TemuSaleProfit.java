package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * temu 利润报表
 */
public class TemuSaleProfit extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 总花费 */
    @Excel(name = "总花费")
    private BigDecimal adSpendAll;

    /** 销售额 */
    @Excel(name = "销售额")
    private BigDecimal orderPayAmtAll;

    /** 销售件数 */
    @Excel(name = "销售件数")
    private Long goodsNum;

    /** 退款金额 */
    @Excel(name = "退款金额")
    private BigDecimal amount;

    /** 创建日期 */
    @Excel(name = "创建时间")
    private Date createDate;

    /** 子账号ID */
    @Excel(name = "子账号ID")
    private BigInteger mallId;

    /** 子账号名 */
    @Excel(name = "子账号名")
    private String mallName;

    /** 状态 */
    @Excel(name = "默认使用", readConverterExp = "0=正常,1=异常")
    private Integer status;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getAdSpendAll() {
        return adSpendAll;
    }

    public void setAdSpendAll(BigDecimal adSpendAll) {
        this.adSpendAll = adSpendAll;
    }

    public BigDecimal getOrderPayAmtAll() {
        return orderPayAmtAll;
    }

    public void setOrderPayAmtAll(BigDecimal orderPayAmtAll) {
        this.orderPayAmtAll = orderPayAmtAll;
    }

    public Long getGoodsNum() {
        return goodsNum;
    }

    public void setGoodsNum(Long goodsNum) {
        this.goodsNum = goodsNum;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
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

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "TemuSaleProfit{" +
                "id=" + id +
                ", adSpendAll=" + adSpendAll +
                ", orderPayAmtAll=" + orderPayAmtAll +
                ", goodsNum=" + goodsNum +
                ", amount=" + amount +
                ", createDate=" + createDate +
                ", mallId=" + mallId +
                ", mallName='" + mallName + '\'' +
                ", status=" + status +
                '}';
    }
}
