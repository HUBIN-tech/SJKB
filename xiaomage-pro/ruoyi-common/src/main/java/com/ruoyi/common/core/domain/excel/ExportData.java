package com.ruoyi.common.core.domain.excel;

import com.ruoyi.common.annotation.Excel;

import java.math.BigDecimal;

public class ExportData {

    @Excel(name = "项目")
    private String project;

    @Excel(name = "主体")
    private String sysName;

    @Excel(name = "店铺")
    private String mallName;

    @Excel(name = "组长")
    private String leader;

    @Excel(name = "运营")
    private String employee;

    @Excel(name = "上新数")
    private Integer totalNum;

    /** 已发布到站点数量 */
    @Excel(name = "加站数")
    private Integer publishNum;

    @Excel(name = "销售件数")
    private Integer allGoodsNum;

    @Excel(name = "销售额")
    private BigDecimal allOrderPayAmtAll;

    @Excel(name = "广告费")
    private BigDecimal adSpend;

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public String getEmployee() {
        return employee;
    }

    public void setEmployee(String employee) {
        this.employee = employee;
    }

    public String getSysName() {
        return sysName;
    }

    public void setSysName(String sysName) {
        this.sysName = sysName;
    }

    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public String getLeader() {
        return leader;
    }

    public void setLeader(String leader) {
        this.leader = leader;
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

    public Integer getAllGoodsNum() {
        return allGoodsNum;
    }

    public void setAllGoodsNum(Integer allGoodsNum) {
        this.allGoodsNum = allGoodsNum;
    }

    public BigDecimal getAllOrderPayAmtAll() {
        return allOrderPayAmtAll;
    }

    public void setAllOrderPayAmtAll(BigDecimal allOrderPayAmtAll) {
        this.allOrderPayAmtAll = allOrderPayAmtAll;
    }

    public BigDecimal getAdSpend() {
        return adSpend;
    }

    public void setAdSpend(BigDecimal adSpend) {
        this.adSpend = adSpend;
    }
}
