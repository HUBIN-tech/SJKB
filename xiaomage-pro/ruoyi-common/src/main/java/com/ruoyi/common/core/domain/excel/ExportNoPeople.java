package com.ruoyi.common.core.domain.excel;

import com.ruoyi.common.annotation.Excel;


public class ExportNoPeople {

    @Excel(name = "主体")
    private String sysName;


    @Excel(name = "店铺")
    private String mallName;

    @Excel(name = "店铺")
    private String mallId;

    @Excel(name = "组长")
    private String leader;

    @Excel(name = "组员")
    private String employee;

    @Excel(name = "是否抓取上新")
    private String ifAdd;

    @Excel(name = "是否抓取广告")
    private String IfPoster;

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

    public String getIfAdd() {
        return ifAdd;
    }

    public void setIfAdd(String ifAdd) {
        this.ifAdd = ifAdd;
    }

    public String getIfPoster() {
        return IfPoster;
    }

    public void setIfPoster(String ifPoster) {
        IfPoster = ifPoster;
    }

    public String getMallId() {
        return mallId;
    }

    public void setMallId(String mallId) {
        this.mallId = mallId;
    }

    public String getEmployee() {
        return employee;
    }

    public void setEmployee(String employee) {
        this.employee = employee;
    }
}
