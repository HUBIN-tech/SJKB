package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigInteger;

public class TemuSale extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 修改时间 */
    @Excel(name = "修改时间")
    private String updateDate;

    /** 主账号ID */
    @Excel(name = "状态0异常/作废  1进行中  2正常 ")
    private Integer status;

    /** 子账号ID */
    @Excel(name = "子账号ID")
    private BigInteger mallId;

    /** 子账号名 */
    @Excel(name = "子账号名")
    private String mallName;

    /** 子账号名 */
    @Excel(name = "子账号名")
    private String productSkcId;

    /** 子账号名 */
    @Excel(name = "子账号名")
    private String productId;

    /** 子账号名 */
    @Excel(name = "子账号名")
    private String skcExtCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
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

    public String getProductSkcId() {
        return productSkcId;
    }

    public void setProductSkcId(String productSkcId) {
        this.productSkcId = productSkcId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getSkcExtCode() {
        return skcExtCode;
    }

    public void setSkcExtCode(String skcExtCode) {
        this.skcExtCode = skcExtCode;
    }


    @Override
    public String toString() {
        return "TemuSale{" +
                "id=" + id +
                ", updateDate='" + updateDate + '\'' +
                ", status=" + status +
                ", mallId=" + mallId +
                ", mallName='" + mallName + '\'' +
                ", productSkcId='" + productSkcId + '\'' +
                ", productId='" + productId + '\'' +
                ", skcExtCode='" + skcExtCode + '\'' +
                '}';
    }
}
