package com.ruoyi.common.core.domain.mes;


import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 mes_pallet_detail
 *
 * @author ruoyi
 * @date 2026-01-02
 */
public class MesPalletDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 尺码 */
    @Excel(name = "尺码")
    private String size;

    /** 克重 */
    @Excel(name = "克重")
    private String gramWeight;

    /** 库存 */
    @Excel(name = "库存")
    private Integer inventoryNum;

    /** 映射编码 */
    @Excel(name = "映射编码")
    private String mappingEncoding;

    private Long palletId;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setSize(String size)
    {
        this.size = size;
    }

    public String getSize()
    {
        return size;
    }

    public void setGramWeight(String gramWeight)
    {
        this.gramWeight = gramWeight;
    }

    public String getGramWeight()
    {
        return gramWeight;
    }

    public void setInventoryNum(Integer inventoryNum)
    {
        this.inventoryNum = inventoryNum;
    }

    public Integer getInventoryNum()
    {
        return inventoryNum;
    }

    public void setMappingEncoding(String mappingEncoding)
    {
        this.mappingEncoding = mappingEncoding;
    }

    public String getMappingEncoding()
    {
        return mappingEncoding;
    }

    public void setPalletId(Long palletId)
    {
        this.palletId = palletId;
    }

    public Long getPalletId()
    {
        return palletId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("size", getSize())
                .append("gramWeight", getGramWeight())
                .append("inventoryNum", getInventoryNum())
                .append("mappingEncoding", getMappingEncoding())
                .append("palletId", getPalletId())
                .toString();
    }
}

