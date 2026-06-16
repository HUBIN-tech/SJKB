package com.ruoyi.common.core.domain.mes;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigInteger;

/**
 * 存放各账号token
 */
public class MesSys extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 修改时间 */
    @Excel(name = "修改时间")
    private String updateDate;

    /** 主账号ID */
    @Excel(name = "主账号ID")
    private BigInteger userId;

    /** 账号名 */
    @Excel(name = "账号名")
    private String sysName;

    /** 各账号的token */
    @Excel(name = "val")
    private String val;

    /** 子账号ID */
    @Excel(name = "子账号ID")
    private BigInteger mallId;

    /** 子账号名 */
    @Excel(name = "子账号名")
    private String mallName;

    /** 用户性别 */
    @Excel(name = "默认使用", readConverterExp = "0=正在使用,1=未使用")
    private Integer mallStatus;

    /** 美国的修改时间 */
    @Excel(name = "修改时间")
    private String usUpdateDate;

    /** 美国的账号的token */
    @Excel(name = "val")
    private String usVal;

    /** 美国的修改时间 */
    @Excel(name = "修改时间")
    private String kjUpdateDate;

    /** 美国的账号的token */
    @Excel(name = "val")
    private String kjVal;



    /** 美国的修改时间 */
    @Excel(name = "修改时间")
    private String agentsellerUsUpdateDate;

    /** 美国的账号的token */
    @Excel(name = "val")
    private String agentsellerUsVal;

    /** 组长 */
    @Excel(name = "组长")
    private String leader;

    /** 员工 */
    @Excel(name = "员工")
    private String employee;

    /** 项目 */
    @Excel(name = "项目")
    private String project;

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public String getLeader() {
        return leader;
    }

    public void setLeader(String leader) {
        this.leader = leader;
    }

    public String getEmployee() {
        return employee;
    }

    public void setEmployee(String employee) {
        this.employee = employee;
    }

    public String getAgentsellerUsUpdateDate() {
        return agentsellerUsUpdateDate;
    }

    public void setAgentsellerUsUpdateDate(String agentsellerUsUpdateDate) {
        this.agentsellerUsUpdateDate = agentsellerUsUpdateDate;
    }

    public String getAgentsellerUsVal() {
        return agentsellerUsVal;
    }

    public void setAgentsellerUsVal(String agentsellerUsVal) {
        this.agentsellerUsVal = agentsellerUsVal;
    }

    public String getKjUpdateDate() {
        return kjUpdateDate;
    }

    public void setKjUpdateDate(String kjUpdateDate) {
        this.kjUpdateDate = kjUpdateDate;
    }

    public String getKjVal() {
        return kjVal;
    }

    public void setKjVal(String kjVal) {
        this.kjVal = kjVal;
    }

    public MesSys()
    {

    }
    public MesSys(Long id)
    {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }

    public BigInteger getUserId() {
        return userId;
    }

    public void setUserId(BigInteger userId) {
        this.userId = userId;
    }

    public String getSysName() {
        return sysName;
    }

    public void setSysName(String sysName) {
        this.sysName = sysName;
    }

    public String getVal() {
        return val;
    }

    public void setVal(String val) {
        this.val = val;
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

    public Integer getMallStatus() {
        return mallStatus;
    }

    public void setMallStatus(Integer mallStatus) {
        this.mallStatus = mallStatus;
    }

    public String getUsUpdateDate() {
        return usUpdateDate;
    }

    public void setUsUpdateDate(String usUpdateDate) {
        this.usUpdateDate = usUpdateDate;
    }

    public String getUsVal() {
        return usVal;
    }

    public void setUsVal(String usVal) {
        this.usVal = usVal;
    }

    @Override
    public String toString() {
        return "MesSys{" +
                "id=" + id +
                ", updateDate='" + updateDate + '\'' +
                ", userId=" + userId +
                ", sysName='" + sysName + '\'' +
                ", val='" + val + '\'' +
                ", mallId=" + mallId +
                ", mallName='" + mallName + '\'' +
                ", mallStatus=" + mallStatus +
                ", usUpdateDate='" + usUpdateDate + '\'' +
                ", usVal='" + usVal + '\'' +
                ", kjUpdateDate='" + kjUpdateDate + '\'' +
                ", kjVal='" + kjVal + '\'' +
                ", agentsellerUsUpdateDate='" + agentsellerUsUpdateDate + '\'' +
                ", agentsellerUsVal='" + agentsellerUsVal + '\'' +
                ", leader='" + leader + '\'' +
                ", employee='" + employee + '\'' +
                '}';
    }
}
