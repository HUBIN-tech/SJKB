package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;

public class TemuOrderUpload {

    @Excel(name = "店铺名")
    private String mallName;

    /** skcId */
    @Excel(name = "skc")
    private String productSkcId;

    @Excel(name = "订单数量",cellType = Excel.ColumnType.NUMERIC)
    private Integer orderStatus;

    /** 子单数量 */
    @Excel(name = "总下单数",cellType = Excel.ColumnType.NUMERIC)
    private Integer orderNum;



}
