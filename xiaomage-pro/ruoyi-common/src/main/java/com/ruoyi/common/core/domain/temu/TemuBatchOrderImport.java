package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigInteger;

/**
 * temu合作仓比对对象 temu_batch_order
 *
 * @author 哇哈哈
 * @date 2026-05-12
 */
public class TemuBatchOrderImport extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单号 */
    @Excel(name = "PO号")
    private String parentOrderSn;

    /** 批次订单号 */
    @Excel(name = "参考号")
    private String batchOrderNo;


    public String getParentOrderSn() {
        return parentOrderSn;
    }

    public void setParentOrderSn(String parentOrderSn) {
        this.parentOrderSn = parentOrderSn;
    }

    public String getBatchOrderNo() {
        return batchOrderNo;
    }

    public void setBatchOrderNo(String batchOrderNo) {
        this.batchOrderNo = batchOrderNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("parentOrderSn", getParentOrderSn())
                .append("batchOrderNo", getBatchOrderNo())
                .toString();
    }
}

