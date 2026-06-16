package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;

public class TemuSkuCode extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** SKU货号 */
    @Excel(name = "SKU货号", cellType = Excel.ColumnType.NUMERIC)
    private String extCode;

    /** 前缀/规则 */
    @Excel(name = "前缀/规则", cellType = Excel.ColumnType.NUMERIC)
    private String prefix;

    @Excel(name = "衣服成本")
    private BigDecimal cost;

    @Excel(name = "实际成本")
    private BigDecimal realCost;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getExtCode() {
        return extCode;
    }

    public void setExtCode(String extCode) {
        this.extCode = extCode;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public BigDecimal getRealCost() {
        return realCost;
    }

    public void setRealCost(BigDecimal realCost) {
        this.realCost = realCost;
    }


    @Override
    public String toString() {
        return "TemuSkuCode{" +
                "id=" + id +
                ", extCode='" + extCode + '\'' +
                ", prefix='" + prefix + '\'' +
                ", cost=" + cost +
                ", realCost=" + realCost +
                '}';
    }
}
