package com.ruoyi.common.core.domain.temu;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.Date;

public class TemuOperRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;


    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 店铺名称 */
    @Excel(name = "修改时间")
    private String mallName;

    /** 数据条数 */
    @Excel(name = "数据条数")
    private Integer dataNum;

    /** 完成数量 */
    @Excel(name = "完成数量")
    private Integer completeNum;

    /** 状态 0 处理中  1 已完成  2处理异常 */
    @Excel(name = "状态")
    private Integer status;

    /** 完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date completeTime;


    /** 标题 */
    @Excel(name = "标题")
    private String title;


    /** 内容 */
    @Excel(name = "内容")
    private String content;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public Integer getDataNum() {
        return dataNum;
    }

    public void setDataNum(Integer dataNum) {
        this.dataNum = dataNum;
    }

    public Integer getCompleteNum() {
        return completeNum;
    }

    public void setCompleteNum(Integer completeNum) {
        this.completeNum = completeNum;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCompleteTime() {
        return completeTime;
    }

    public void setCompleteTime(Date completeTime) {
        this.completeTime = completeTime;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "TemuOperRecord{" +
                "id=" + id +
                ", mallName='" + mallName + '\'' +
                ", dataNum=" + dataNum +
                ", completeNum=" + completeNum +
                ", status=" + status +
                ", completeTime=" + completeTime +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}
