package com.ruoyi.common.core.domain.temu;


import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 marketing_enroll
 *
 * @author ruoyi
 * @date 2026-03-13
 */
public class MarketingEnroll extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 角色ID */
    private Long id;

    /** 店铺 */
    @Excel(name = "店铺")
    private String mallName;

    /** 货号 */
    @Excel(name = "货号")
    private String extCode;


    /** 货号 */
    @Excel(name = "货号")
    private String skc;

    /** 日常申报价 */
    @Excel(name = "日常申报价")
    private String dailyPrice;

    /** 活动申报价 */
    @Excel(name = "活动申报价")
    private String activityPrice;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }


    public void setSkc(String skc)
    {
        this.skc = skc;
    }

    public String getSkc()
    {
        return skc;
    }

    public void setExtCode(String extCode)
    {
        this.extCode = extCode;
    }

    public String getExtCode()
    {
        return extCode;
    }

    public void setMallName(String mallName)
    {
        this.mallName = mallName;
    }

    public String getMallName()
    {
        return mallName;
    }

    public void setDailyPrice(String dailyPrice)
    {
        this.dailyPrice = dailyPrice;
    }

    public String getDailyPrice()
    {
        return dailyPrice;
    }

    public void setActivityPrice(String activityPrice)
    {
        this.activityPrice = activityPrice;
    }

    public String getActivityPrice()
    {
        return activityPrice;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("mallName", getMallName())
                .append("skc", getSkc())
                .append("extCode", getExtCode())
                .append("dailyPrice", getDailyPrice())
                .append("activityPrice", getActivityPrice())
                .toString();
    }
}
