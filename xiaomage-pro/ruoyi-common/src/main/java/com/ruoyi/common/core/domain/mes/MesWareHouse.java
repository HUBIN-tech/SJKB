package com.ruoyi.common.core.domain.mes;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
public class MesWareHouse extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 扎码--唯一二维码 */
    private String packCode;

    /** 项目 */
    @Excel(name = "项目")
    private String houseProject;

    /** skc */
    @Excel(name = "skc")
    private String skc;

    /** 商品编码 */
    @Excel(name = "商品编码")
    private String productCode;

    /** 颜色 */
    @Excel(name = "颜色")
    private String color;

    /** 类型 （上衣 裤子） */
    @Excel(name = "类型")
    private String productType;

    /** 实际库存 */
    @Excel(name = "实际库存")
    private Long num;

    /** 初始数量 */
    private Long addNum;

    /** 出库数 */
    @Excel(name = "已出库数量")
    private Long outNum;

    /** 仓库名称 */
    @Excel(name = "仓库名称")
    private String houseName;

    /** 库位名称 */
    @Excel(name = "库位名称")
    private String locationName;

    /** 库位编码 */
//    @Excel(name = "库位编码")
    private String locationCode;

    /** 尺码 */
//    @Excel(name = "尺码")
    private String size;

    /** 状态 0有效 1已扫码出库 2作废 */
//    @Excel(name = "状态 0有效 1已扫码出库 2作废")
    private Integer ifGet;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setPackCode(String packCode)
    {
        this.packCode = packCode;
    }

    public String getPackCode()
    {
        return packCode;
    }

    public void setHouseProject(String houseProject)
    {
        this.houseProject = houseProject;
    }

    public String getHouseProject()
    {
        return houseProject;
    }

    public void setSkc(String skc)
    {
        this.skc = skc;
    }

    public String getSkc()
    {
        return skc;
    }

    public void setProductCode(String productCode)
    {
        this.productCode = productCode;
    }

    public String getProductCode()
    {
        return productCode;
    }

    public void setColor(String color)
    {
        this.color = color;
    }

    public String getColor()
    {
        return color;
    }

    public void setProductType(String productType)
    {
        this.productType = productType;
    }

    public String getProductType()
    {
        return productType;
    }

    public void setNum(Long num)
    {
        this.num = num;
    }

    public Long getNum()
    {
        return num;
    }

    public void setAddNum(Long addNum)
    {
        this.addNum = addNum;
    }

    public Long getAddNum()
    {
        return addNum;
    }

    public void setOutNum(Long outNum)
    {
        this.outNum = outNum;
    }

    public Long getOutNum()
    {
        return outNum;
    }

    public void setHouseName(String houseName)
    {
        this.houseName = houseName;
    }

    public String getHouseName()
    {
        return houseName;
    }

    public void setLocationName(String locationName)
    {
        this.locationName = locationName;
    }

    public String getLocationName()
    {
        return locationName;
    }

    public void setLocationCode(String locationCode)
    {
        this.locationCode = locationCode;
    }

    public String getLocationCode()
    {
        return locationCode;
    }

    public void setSize(String size)
    {
        this.size = size;
    }

    public String getSize()
    {
        return size;
    }

    public void setIfGet(Integer ifGet)
    {
        this.ifGet = ifGet;
    }

    public Integer getIfGet()
    {
        return ifGet;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("packCode", getPackCode())
                .append("houseProject", getHouseProject())
                .append("skc", getSkc())
                .append("productCode", getProductCode())
                .append("color", getColor())
                .append("productType", getProductType())
                .append("num", getNum())
                .append("addNum", getAddNum())
                .append("outNum", getOutNum())
                .append("houseName", getHouseName())
                .append("locationName", getLocationName())
                .append("locationCode", getLocationCode())
                .append("size", getSize())
                .append("ifGet", getIfGet())
                .toString();
    }
}
