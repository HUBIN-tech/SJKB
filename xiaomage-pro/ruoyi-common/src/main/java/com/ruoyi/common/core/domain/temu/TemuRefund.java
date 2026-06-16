package com.ruoyi.common.core.domain.temu;


import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigInteger;

/**
 * 【请填写功能名称】对象 temu_refund
 *
 * @author ruoyi
 * @date 2025-12-12
 */
public class TemuRefund extends BaseEntity
{
    private static final long serialVersionUID = 1L;


    private Long id;

    private BigInteger mallId;

    private String mallName;

    /** 售后单号 */
    @Excel(name = "售后单号")
    private String parentAfterSalesSn;

    /** 售后单类型 */
    @Excel(name = "售后单类型")
    private String afterSalesTypeDesc;

    /** 类型描述 */
    @Excel(name = "类型描述")
    private String afterSalesTypeRemark;

    /** 属性 */
    @Excel(name = "属性")
    private String goodsSpec;

    /** skuid */
    @Excel(name = "skuId")
    private String productSkuId;

    /** skcid */
    @Excel(name = "skcId")
    private String productSkcId;

    /** spuid */
    @Excel(name = "spuId")
    private String productSpuId;

    /** 售后子单号 */
    @Excel(name = "售后子单号")
    private String afterSalesSn;

    /** 退款原因 */
    @Excel(name = "退款原因")
    private String afterSalesReasonDesc;

    /** 退款描述 */
    @Excel(name = "退款描述")
    private String buyerComment;

    /** 订单号 */
    @Excel(name = "订单号")
    private String parentOrderSn;

    /** 订单状态 */
    @Excel(name = "订单状态")
    private String parentOrderShippingStatusDesc;

    /** 售后来源 */
    @Excel(name = "售后来源")
    private String applicantScene;

    /** 请求时间 */
    @Excel(name = "请求时间")
    private String beginTime;

    /** 完成时间 */
    @Excel(name = "完成时间")
    private String finishTime;

    @Excel(name = "附件")
    private String img1;

    @Excel(name = "附件2")
    private String img2;

    @Excel(name = "附件3")
    private String img3;

    public String getImg1() {
        return img1;
    }

    public void setImg1(String img1) {
        this.img1 = img1;
    }

    public String getImg2() {
        return img2;
    }

    public void setImg2(String img2) {
        this.img2 = img2;
    }

    public String getImg3() {
        return img3;
    }

    public void setImg3(String img3) {
        this.img3 = img3;
    }


    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setMallId(BigInteger mallId)
    {
        this.mallId = mallId;
    }

    public BigInteger getMallId()
    {
        return mallId;
    }

    public void setMallName(String mallName)
    {
        this.mallName = mallName;
    }

    public String getMallName()
    {
        return mallName;
    }

    public void setParentAfterSalesSn(String parentAfterSalesSn)
    {
        this.parentAfterSalesSn = parentAfterSalesSn;
    }

    public String getParentAfterSalesSn()
    {
        return parentAfterSalesSn;
    }

    public void setAfterSalesTypeDesc(String afterSalesTypeDesc)
    {
        this.afterSalesTypeDesc = afterSalesTypeDesc;
    }

    public String getAfterSalesTypeDesc()
    {
        return afterSalesTypeDesc;
    }

    public void setAfterSalesTypeRemark(String afterSalesTypeRemark)
    {
        this.afterSalesTypeRemark = afterSalesTypeRemark;
    }

    public String getAfterSalesTypeRemark()
    {
        return afterSalesTypeRemark;
    }

    public void setGoodsSpec(String goodsSpec)
    {
        this.goodsSpec = goodsSpec;
    }

    public String getGoodsSpec()
    {
        return goodsSpec;
    }

    public void setProductSkuId(String productSkuId)
    {
        this.productSkuId = productSkuId;
    }

    public String getProductSkuId()
    {
        return productSkuId;
    }

    public void setProductSkcId(String productSkcId)
    {
        this.productSkcId = productSkcId;
    }

    public String getProductSkcId()
    {
        return productSkcId;
    }

    public void setProductSpuId(String productSpuId)
    {
        this.productSpuId = productSpuId;
    }

    public String getProductSpuId()
    {
        return productSpuId;
    }

    public void setAfterSalesSn(String afterSalesSn)
    {
        this.afterSalesSn = afterSalesSn;
    }

    public String getAfterSalesSn()
    {
        return afterSalesSn;
    }

    public void setAfterSalesReasonDesc(String afterSalesReasonDesc)
    {
        this.afterSalesReasonDesc = afterSalesReasonDesc;
    }

    public String getAfterSalesReasonDesc()
    {
        return afterSalesReasonDesc;
    }

    public void setParentOrderSn(String parentOrderSn)
    {
        this.parentOrderSn = parentOrderSn;
    }

    public String getParentOrderSn()
    {
        return parentOrderSn;
    }

    public void setParentOrderShippingStatusDesc(String parentOrderShippingStatusDesc)
    {
        this.parentOrderShippingStatusDesc = parentOrderShippingStatusDesc;
    }

    public String getParentOrderShippingStatusDesc()
    {
        return parentOrderShippingStatusDesc;
    }

    public void setApplicantScene(String applicantScene)
    {
        this.applicantScene = applicantScene;
    }

    public String getApplicantScene()
    {
        return applicantScene;
    }

    public void setBeginTime(String beginTime)
    {
        this.beginTime = beginTime;
    }

    public String getBeginTime()
    {
        return beginTime;
    }

    public void setFinishTime(String finishTime)
    {
        this.finishTime = finishTime;
    }

    public String getFinishTime()
    {
        return finishTime;
    }


    public String getBuyerComment() {
        return buyerComment;
    }

    public void setBuyerComment(String buyerComment) {
        this.buyerComment = buyerComment;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("mallId", getMallId())
                .append("mallName", getMallName())
                .append("parentAfterSalesSn", getParentAfterSalesSn())
                .append("afterSalesTypeDesc", getAfterSalesTypeDesc())
                .append("afterSalesTypeRemark", getAfterSalesTypeRemark())
                .append("goodsSpec", getGoodsSpec())
                .append("productSkuId", getProductSkuId())
                .append("productSkcId", getProductSkcId())
                .append("productSpuId", getProductSpuId())
                .append("afterSalesSn", getAfterSalesSn())
                .append("afterSalesReasonDesc", getAfterSalesReasonDesc())
                .append("parentOrderSn", getParentOrderSn())
                .append("parentOrderShippingStatusDesc", getParentOrderShippingStatusDesc())
                .append("applicantScene", getApplicantScene())
                .append("beginTime", getBeginTime())
                .append("finishTime", getFinishTime())
                .append("buyerComment", getBuyerComment())
                .toString();
    }
}
