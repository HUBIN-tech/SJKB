package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * temu 资金提现记录
 */
public class TemuAccountPush
{
    private static final long serialVersionUID = 1L;
    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 创建日期 */
    @Excel(name = "创建时间")
    private Date createDate;

    /** 所属店铺id */
    @Excel(name = "所属店铺id")
    private BigInteger mallId;

    /** 所属店铺名称 */
    @Excel(name = "所属店铺名称")
    private String mallName;

    /** 资金账户 */
    @Excel(name = "资金账户")
    private String fundAccount;

    /** 创建时间 */
    @Excel(name = "创建时间")
    private String createTime;

    /** 0受理中 3 受理成功 */
    @Excel(name = "提现状态")
    private Integer statusCode;

    /** 受理成功时间 */
    @Excel(name = "受理成功时间")
    private Date statusDate;

    /** 发生金额 */
    @Excel(name = "发生金额")
    private BigDecimal price;

    /** 暂定唯一标识 */
    @Excel(name = "暂定唯一标识")
    private String withdrawOrderId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getFundAccount() {
        return fundAccount;
    }

    public void setFundAccount(String fundAccount) {
        this.fundAccount = fundAccount;
    }


    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public Date getStatusDate() {
        return statusDate;
    }

    public void setStatusDate(Date statusDate) {
        this.statusDate = statusDate;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getWithdrawOrderId() {
        return withdrawOrderId;
    }

    public void setWithdrawOrderId(String withdrawOrderId) {
        this.withdrawOrderId = withdrawOrderId;
    }

    @Override
    public String toString() {
        return "TemuAccountPush{" +
                "id=" + id +
                ", createDate=" + createDate +
                ", mallId=" + mallId +
                ", mallName='" + mallName + '\'' +
                ", fundAccount='" + fundAccount + '\'' +
                ", createTime='" + createTime + '\'' +
                ", statusCode=" + statusCode +
                ", statusDate=" + statusDate +
                ", price=" + price +
                ", withdrawOrderId='" + withdrawOrderId + '\'' +
                '}';
    }
}
