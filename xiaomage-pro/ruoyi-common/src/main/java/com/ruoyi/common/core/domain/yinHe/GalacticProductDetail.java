package com.ruoyi.common.core.domain.yinHe;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigInteger;


public class GalacticProductDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 产品编码 */
    @Excel(name = "产品编码")
    private String productCode;

    /** 款号编码 */
    @Excel(name = "款号编码")
    private String styleCode;

    /** 颜色编码 */
    @Excel(name = "颜色编码")
    private String colorCode;

    /** 尺码 */
    @Excel(name = "尺码")
    private String sizeCode;

    /** 重量 */
    @Excel(name = "重量")
    private String weight;

    /** 尺寸 */
    @Excel(name = "尺寸")
    private String size;

    /** 库存数量 */
    @Excel(name = "库存数量")
    private Integer stockNum;

    private BigInteger mallId;

    private String mallName;

    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public BigInteger getMallId() {
        return mallId;
    }

    public void setMallId(BigInteger mallId) {
        this.mallId = mallId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getStyleCode() {
        return styleCode;
    }

    public void setStyleCode(String styleCode) {
        this.styleCode = styleCode;
    }

    public String getColorCode() {
        return colorCode;
    }

    public void setColorCode(String colorCode) {
        this.colorCode = colorCode;
    }

    public String getSizeCode() {
        return sizeCode;
    }

    public void setSizeCode(String sizeCode) {
        this.sizeCode = sizeCode;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Integer getStockNum() {
        return stockNum;
    }

    public void setStockNum(Integer stockNum) {
        this.stockNum = stockNum;
    }

    @Override
    public String toString() {
        return "GalacticProductDetail{" +
                "id=" + id +
                ", productCode='" + productCode + '\'' +
                ", styleCode='" + styleCode + '\'' +
                ", colorCode='" + colorCode + '\'' +
                ", sizeCode='" + sizeCode + '\'' +
                ", weight='" + weight + '\'' +
                ", size='" + size + '\'' +
                ", stockNum=" + stockNum +
                ", mallId=" + mallId +
                ", mallName='" + mallName + '\'' +
                '}';
    }
}
