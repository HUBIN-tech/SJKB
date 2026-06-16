package com.ruoyi.system.domain.mes;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * mes_work_order
 *
 * @author ruoyi
 * @date 2025-12-29
 */
public class MesWorkOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** Id */
    private Long id;

    /** 快递单号 */
    @Excel(name = "规格属性")
    private String shipmentNo;

    /** 订单号 */
    @Excel(name = "订单号")
    private String orderNo;

    /** 货号 */
    @Excel(name = "货号")
    private String codeNo;

    /** 映射编码 */
    @Excel(name = "映射编码")
    private String mappingCode;

    /** 图片 */
    @Excel(name = "图片")
    private String img;

    /** 指定人 */
    @Excel(name = "指定人")
    private String assigner;

    /** 状态 */
    @Excel(name = "状态")
    private Integer status;

    /** 问题反馈 */
    @Excel(name = "问题反馈")
    private String problem;

    /** 完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date finshTime;

    /** 完成时间 */
    @Excel(name = "店铺")
    private String mallName;

    private String childId;

    public String getChildId() {
        return childId;
    }

    public void setChildId(String childId) {
        this.childId = childId;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setShipmentNo(String shipmentNo)
    {
        this.shipmentNo = shipmentNo;
    }

    public String getShipmentNo()
    {
        return shipmentNo;
    }

    public void setOrderNo(String orderNo)
    {
        this.orderNo = orderNo;
    }

    public String getOrderNo()
    {
        return orderNo;
    }

    public void setCodeNo(String codeNo)
    {
        this.codeNo = codeNo;
    }

    public String getCodeNo()
    {
        return codeNo;
    }

    public void setMappingCode(String mappingCode)
    {
        this.mappingCode = mappingCode;
    }

    public String getMappingCode()
    {
        return mappingCode;
    }

    public void setImg(String img)
    {
        this.img = img;
    }

    public String getImg()
    {
        return img;
    }

    public void setAssigner(String assigner)
    {
        this.assigner = assigner;
    }

    public String getAssigner()
    {
        return assigner;
    }

    public void setStatus(Integer status)
    {
        this.status = status;
    }

    public Integer getStatus()
    {
        return status;
    }

    public void setProblem(String problem)
    {
        this.problem = problem;
    }

    public String getProblem()
    {
        return problem;
    }

    public void setFinshTime(Date finshTime)
    {
        this.finshTime = finshTime;
    }

    public Date getFinshTime()
    {
        return finshTime;
    }

    public void setMallName(String mallName)
    {
        this.mallName = mallName;
    }

    public String getMallName()
    {
        return mallName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("shipmentNo", getShipmentNo())
                .append("orderNo", getOrderNo())
                .append("codeNo", getCodeNo())
                .append("mappingCode", getMappingCode())
                .append("img", getImg())
                .append("remark", getRemark())
                .append("assigner", getAssigner())
                .append("status", getStatus())
                .append("problem", getProblem())
                .append("createTime", getCreateTime())
                .append("finshTime", getFinshTime())
                .append("mallName", getMallName())
                .append("childId", getChildId())
                .toString();
    }
}
