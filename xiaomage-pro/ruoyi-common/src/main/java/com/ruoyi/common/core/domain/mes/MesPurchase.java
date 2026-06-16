package com.ruoyi.common.core.domain.mes;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.util.Date;

public class MesPurchase extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期",dateFormat = "yyyy-MM-dd")
    private Date purchaseDate;

    /** 类型 */
    @Excel(name = "类型")
    private String typeName;

    /** 供应商 */
    @Excel(name = "供应商")
    private String supplierName;

    /** 物料 */
    @Excel(name = "物料名称")
    private String materialName;

    /** 规格 */
    @Excel(name = "规格型号")
    private String specsName;

    /** 条数 */
    @Excel(name = "条数")
    private Integer num;

    /** 单位 */
    @Excel(name = "单位")
    private String unitName;

    /** 数量 */
    @Excel(name = "数量")
    private BigDecimal amount;

    /** 单价 */
    @Excel(name = "单价")
    private BigDecimal unitPrice;

    /** 金额 */
    @Excel(name = "金额")
    private BigDecimal price;

    /** 采购员 */
    @Excel(name = "采购员")
    private String purchaseUser;

    /** 接收方 */
    @Excel(name = "接收方")
    private String signUser;

    /** 款号 */
    @Excel(name = "款号")
    private String code;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 项目 */
    @Excel(name = "项目")
    private String project;

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getSpecsName() {
        return specsName;
    }

    public void setSpecsName(String specsName) {
        this.specsName = specsName;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getPurchaseUser() {
        return purchaseUser;
    }

    public void setPurchaseUser(String purchaseUser) {
        this.purchaseUser = purchaseUser;
    }

    public String getSignUser() {
        return signUser;
    }

    public void setSignUser(String signUser) {
        this.signUser = signUser;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String getRemark() {
        return remark;
    }

    @Override
    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "MesPurchase{" +
                "id=" + id +
                ", purchaseDate=" + purchaseDate +
                ", typeName='" + typeName + '\'' +
                ", supplierName='" + supplierName + '\'' +
                ", materialName='" + materialName + '\'' +
                ", specsName='" + specsName + '\'' +
                ", num=" + num +
                ", unitName='" + unitName + '\'' +
                ", amount=" + amount +
                ", unitPrice=" + unitPrice +
                ", price=" + price +
                ", purchaseUser='" + purchaseUser + '\'' +
                ", signUser='" + signUser + '\'' +
                ", code='" + code + '\'' +
                ", remark='" + remark + '\'' +
                ", project='" + project + '\'' +
                '}';
    }
}
