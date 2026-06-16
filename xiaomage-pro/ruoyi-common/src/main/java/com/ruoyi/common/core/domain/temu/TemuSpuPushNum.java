package com.ruoyi.common.core.domain.temu;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * 上新生命周期数
 */
public class TemuSpuPushNum  extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 子账号ID */
    private BigInteger mallId;

    /** 子账号名 */
    @Excel(name = "店铺")
    private String mallName;

    /** 全部数量 */
    @Excel(name = "上新数")
    private Integer totalNum;

    /** 已发布到站点数量 */
    @Excel(name = "加站数")
    private Integer publishNum;

    @Excel(name = "日期",dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date addDate;

    /** 每笔成交花费 */
    @Excel(name = "广告费")
    private BigDecimal transactionCost;

    /** 总花费 */
    @Excel(name = "总广告费")
    private BigDecimal adSpend;

    /** 单件销售额 */
    @Excel(name = "单价")
    private BigDecimal orderNumPrice;

    /** 销售额 */
    @Excel(name = "销售额")
    private BigDecimal orderPayAmtAll;

    /** 全店销售额 */
    @Excel(name = "全店销售额")
    private BigDecimal allOrderPayAmtAll;

    /** 件数 */
    @Excel(name = "销售件数")
    private Integer goodsNum;

    /** 件数 */
    @Excel(name = "全店销售件数")
    private Integer allGoodsNum;

    /** 点击量 */
    @Excel(name = "点击量")
    private Integer clkCntAll;

    /** 点击量 */
    @Excel(name = "全店点击量")
    private Integer allClkCntAll;

    /** 曝光量 */
    @Excel(name = "曝光量")
    private Integer imprCntAll;

    /** 曝光量 */
    @Excel(name = "全店曝光量")
    private Integer allImprCntAll;


    /** 每笔成交花费-环比 */
    private String transactionCostIncrRate;

    /** 总花费-环比 */
    private String adSpendIncrRate;

    /** 销售额-环比 */
    private String orderPayIncrRate;


    /** 全店销售额环比 */
    private String allOrderPayIncrRate;

    /** 总成本 */
    private BigDecimal cost;

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public BigDecimal getOrderNumPrice() {
        return orderNumPrice;
    }

    public void setOrderNumPrice(BigDecimal orderNumPrice) {
        this.orderNumPrice = orderNumPrice;
    }

    public BigDecimal getAllOrderPayAmtAll() {
        return allOrderPayAmtAll;
    }

    public void setAllOrderPayAmtAll(BigDecimal allOrderPayAmtAll) {
        this.allOrderPayAmtAll = allOrderPayAmtAll;
    }

    public String getAllOrderPayIncrRate() {
        return allOrderPayIncrRate;
    }

    public void setAllOrderPayIncrRate(String allOrderPayIncrRate) {
        this.allOrderPayIncrRate = allOrderPayIncrRate;
    }

    public Integer getAllGoodsNum() {
        return allGoodsNum;
    }

    public void setAllGoodsNum(Integer allGoodsNum) {
        this.allGoodsNum = allGoodsNum;
    }

    public Integer getAllClkCntAll() {
        return allClkCntAll;
    }

    public void setAllClkCntAll(Integer allClkCntAll) {
        this.allClkCntAll = allClkCntAll;
    }

    public Integer getAllImprCntAll() {
        return allImprCntAll;
    }

    public void setAllImprCntAll(Integer allImprCntAll) {
        this.allImprCntAll = allImprCntAll;
    }

    public BigDecimal getTransactionCost() {
        return transactionCost;
    }

    public void setTransactionCost(BigDecimal transactionCost) {
        this.transactionCost = transactionCost;
    }

    public String getTransactionCostIncrRate() {
        return transactionCostIncrRate;
    }

    public void setTransactionCostIncrRate(String transactionCostIncrRate) {
        this.transactionCostIncrRate = transactionCostIncrRate;
    }

    public String getAdSpendIncrRate() {
        return adSpendIncrRate;
    }

    public void setAdSpendIncrRate(String adSpendIncrRate) {
        this.adSpendIncrRate = adSpendIncrRate;
    }

    public String getOrderPayIncrRate() {
        return orderPayIncrRate;
    }

    public void setOrderPayIncrRate(String orderPayIncrRate) {
        this.orderPayIncrRate = orderPayIncrRate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigInteger getMallId() {
        return mallId;
    }

    public void setMallId(BigInteger mallId) {
        this.mallId = mallId;
    }

    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public Integer getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Integer totalNum) {
        this.totalNum = totalNum;
    }

    public Integer getPublishNum() {
        return publishNum;
    }

    public void setPublishNum(Integer publishNum) {
        this.publishNum = publishNum;
    }

    public Date getAddDate() {
        return addDate;
    }

    public void setAddDate(Date addDate) {
        this.addDate = addDate;
    }

    public BigDecimal getAdSpend() {
        return adSpend;
    }

    public void setAdSpend(BigDecimal adSpend) {
        this.adSpend = adSpend;
    }

    public BigDecimal getOrderPayAmtAll() {
        return orderPayAmtAll;
    }

    public void setOrderPayAmtAll(BigDecimal orderPayAmtAll) {
        this.orderPayAmtAll = orderPayAmtAll;
    }

    public Integer getGoodsNum() {
        return goodsNum;
    }

    public void setGoodsNum(Integer goodsNum) {
        this.goodsNum = goodsNum;
    }

    public Integer getClkCntAll() {
        return clkCntAll;
    }

    public void setClkCntAll(Integer clkCntAll) {
        this.clkCntAll = clkCntAll;
    }

    public Integer getImprCntAll() {
        return imprCntAll;
    }

    public void setImprCntAll(Integer imprCntAll) {
        this.imprCntAll = imprCntAll;
    }

    @Override
    public String toString() {
        return "TemuSpuPushNum{" +
                "id=" + id +
                ", mallId=" + mallId +
                ", mallName='" + mallName + '\'' +
                ", totalNum=" + totalNum +
                ", publishNum=" + publishNum +
                ", addDate=" + addDate +
                ", transactionCost=" + transactionCost +
                ", adSpend=" + adSpend +
                ", orderNumPrice=" + orderNumPrice +
                ", orderPayAmtAll=" + orderPayAmtAll +
                ", allOrderPayAmtAll=" + allOrderPayAmtAll +
                ", goodsNum=" + goodsNum +
                ", allGoodsNum=" + allGoodsNum +
                ", clkCntAll=" + clkCntAll +
                ", allClkCntAll=" + allClkCntAll +
                ", imprCntAll=" + imprCntAll +
                ", allImprCntAll=" + allImprCntAll +
                ", transactionCostIncrRate='" + transactionCostIncrRate + '\'' +
                ", adSpendIncrRate='" + adSpendIncrRate + '\'' +
                ", orderPayIncrRate='" + orderPayIncrRate + '\'' +
                ", allOrderPayIncrRate='" + allOrderPayIncrRate + '\'' +
                ", cost=" + cost +
                '}';
    }
}
