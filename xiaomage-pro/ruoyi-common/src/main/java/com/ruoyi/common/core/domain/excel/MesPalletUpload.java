package com.ruoyi.common.core.domain.excel;


import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 货盘记录对象 mes_pallet
 *
 * @author ruoyi
 * @date 2025-12-31
 */
public class MesPalletUpload extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 货号 */
    @Excel(name = "货号")
    private String skuCode;

    /** 工厂品名 */
    @Excel(name = "工厂品名")
    private String factoryName;

    /** 胚衣成本 */
    @Excel(name = "胚衣成本")
    private BigDecimal embryoCost;

    /** 单面印花 */
    @Excel(name = "单面印花")
    private BigDecimal onePrintingCost;

    /** 双面印花 */
    @Excel(name = "双面印花")
    private BigDecimal twoPrintingCost;

    /** 图片 */
    @Excel(name = "图片",cellType = Excel.ColumnType.IMAGE)
    private String img;

    /** 颜色 */
    @Excel(name = "颜色")
    private String color;

    /** 面料信息 */
    @Excel(name = "面料信息")
    private String fabricDatail;

    /** 面料成分 */
    @Excel(name = "面料成份")
    private String component;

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

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getGramWeight() {
        return gramWeight;
    }

    public void setGramWeight(String gramWeight) {
        this.gramWeight = gramWeight;
    }

    public Integer getInventoryNum() {
        return inventoryNum;
    }

    public void setInventoryNum(Integer inventoryNum) {
        this.inventoryNum = inventoryNum;
    }

    public String getMappingEncoding() {
        return mappingEncoding;
    }

    public void setMappingEncoding(String mappingEncoding) {
        this.mappingEncoding = mappingEncoding;
    }

    public void setSkuCode(String skuCode)
    {
        this.skuCode = skuCode;
    }

    public String getSkuCode()
    {
        return skuCode;
    }

    public void setFactoryName(String factoryName)
    {
        this.factoryName = factoryName;
    }

    public String getFactoryName()
    {
        return factoryName;
    }

    public void setEmbryoCost(BigDecimal embryoCost)
    {
        this.embryoCost = embryoCost;
    }

    public BigDecimal getEmbryoCost()
    {
        return embryoCost;
    }

    public void setOnePrintingCost(BigDecimal onePrintingCost)
    {
        this.onePrintingCost = onePrintingCost;
    }

    public BigDecimal getOnePrintingCost()
    {
        return onePrintingCost;
    }

    public void setTwoPrintingCost(BigDecimal twoPrintingCost)
    {
        this.twoPrintingCost = twoPrintingCost;
    }

    public BigDecimal getTwoPrintingCost()
    {
        return twoPrintingCost;
    }

    public void setImg(String img)
    {
        this.img = img;
    }

    public String getImg()
    {
        return img;
    }

    public void setColor(String color)
    {
        this.color = color;
    }

    public String getColor()
    {
        return color;
    }

    public void setFabricDatail(String fabricDatail)
    {
        this.fabricDatail = fabricDatail;
    }

    public String getFabricDatail()
    {
        return fabricDatail;
    }

    public void setComponent(String component)
    {
        this.component = component;
    }

    public String getComponent()
    {
        return component;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("skuCode", getSkuCode())
                .append("factoryName", getFactoryName())
                .append("embryoCost", getEmbryoCost())
                .append("onePrintingCost", getOnePrintingCost())
                .append("twoPrintingCost", getTwoPrintingCost())
                .append("img", getImg())
                .append("color", getColor())
                .append("fabricDatail", getFabricDatail())
                .append("component", getComponent())
                .append("size", getSize())
                .append("gramWeight", getGramWeight())
                .append("inventoryNum", getInventoryNum())
                .append("mappingEncoding", getMappingEncoding())
                .append("type", getType())
                .toString();
    }
}
