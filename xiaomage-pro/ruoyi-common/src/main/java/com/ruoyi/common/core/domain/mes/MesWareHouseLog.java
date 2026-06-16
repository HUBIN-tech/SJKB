package com.ruoyi.common.core.domain.mes;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 mes_ware_house_log
 *
 * @author ruoyi
 * @date 2026-04-27
 */
public class MesWareHouseLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 扎码 */
//    @Excel(name = "扎码")
    private String packCode;

    /** 操作人 */
    @Excel(name = "操作人")
    private String userName;

    /** 状态 0盘点 1入库 2出库 3新增数据 */
    @Excel(name = "操作")
    private String status;

    /** 数量 */
    @Excel(name = "数量")
    private Long num;

    /** 原始数量 */
//    @Excel(name = "原始数量")
    private Long beforeNum;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updateDate;

    /** 项目 */
    @Excel(name = "项目")
    private String houseProject;

    /** 仓库id */
//    @Excel(name = "仓库id")
    private Long wareHouseId;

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

    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getUserName()
    {
        return userName;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    public void setNum(Long num)
    {
        this.num = num;
    }

    public Long getNum()
    {
        return num;
    }

    public void setBeforeNum(Long beforeNum)
    {
        this.beforeNum = beforeNum;
    }

    public Long getBeforeNum()
    {
        return beforeNum;
    }

    public void setUpdateDate(Date updateDate)
    {
        this.updateDate = updateDate;
    }

    public Date getUpdateDate()
    {
        return updateDate;
    }

    public void setHouseProject(String houseProject)
    {
        this.houseProject = houseProject;
    }

    public String getHouseProject()
    {
        return houseProject;
    }

    public void setWareHouseId(Long wareHouseId)
    {
        this.wareHouseId = wareHouseId;
    }

    public Long getWareHouseId()
    {
        return wareHouseId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("packCode", getPackCode())
                .append("userName", getUserName())
                .append("status", getStatus())
                .append("num", getNum())
                .append("beforeNum", getBeforeNum())
                .append("updateDate", getUpdateDate())
                .append("houseProject", getHouseProject())
                .append("wareHouseId", getWareHouseId())
                .toString();
    }
}

