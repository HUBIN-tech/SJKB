package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class TemuOrderSkuCode extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** SKU货号 */
    @Excel(name = "SKU货号")
    private String extCode;

    /** 数量 */
    @Excel(name = "数量")
    private Integer num;

    /** 数量 */
    @Excel(name = "尺码")
    private String originalSpecName;

    public String getOriginalSpecName() {
        return originalSpecName;
    }

    public void setOriginalSpecName(String originalSpecName) {
        this.originalSpecName = originalSpecName;
    }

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

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return "TemuOrderSkuCode{" +
                "id=" + id +
                ", extCode='" + extCode + '\'' +
                ", num=" + num +
                ", originalSpecName='" + originalSpecName + '\'' +
                '}';
    }
}
