package com.ruoyi.common.core.domain.temu;


import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * temu_sale_analysis
 *
 * @author ruoyi
 * @date 2026-01-23
 */
public class TemuSaleAnalysis extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** SKC货号 */
    @Excel(name = "SKC货号")
    private String skcCode;

    /** 颜色/尺码 */
    @Excel(name = "颜色/尺码")
    private String colorSize;

    /** 今日销量 */
    @Excel(name = "今日销量")
    private Integer daySale;

    /** 近七日销量 */
    @Excel(name = "近七日销量")
    private Integer weekSale;

    /** SKC货号 */
    @Excel(name = "SpuId")
    private String SpuId;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updateDate;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setSkcCode(String skcCode)
    {
        this.skcCode = skcCode;
    }

    public String getSkcCode()
    {
        return skcCode;
    }

    public void setColorSize(String colorSize)
    {
        this.colorSize = colorSize;
    }

    public String getColorSize()
    {
        return colorSize;
    }

    public void setDaySale(Integer daySale)
    {
        this.daySale = daySale;
    }

    public Integer getDaySale()
    {
        return daySale;
    }

    public void setWeekSale(Integer weekSale)
    {
        this.weekSale = weekSale;
    }

    public Integer getWeekSale()
    {
        return weekSale;
    }

    public void setUpdateDate(Date updateDate)
    {
        this.updateDate = updateDate;
    }

    public Date getUpdateDate()
    {
        return updateDate;
    }

    public String getSpuId() {
        return SpuId;
    }

    public void setSpuId(String spuId) {
        SpuId = spuId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("skcCode", getSkcCode())
                .append("colorSize", getColorSize())
                .append("daySale", getDaySale())
                .append("weekSale", getWeekSale())
                .append("updateDate", getUpdateDate())
                .append("spuId", getSpuId())
                .toString();
    }
}

