package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.math.BigInteger;

public class TemuTargetAppeals  extends BaseEntity
{
    private static final long serialVersionUID = 1L;


    /** ID */
//    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 子账号名 */
    @Excel(name = "店铺名")
    private String mallName;

    /** 订单号 */
    @Excel(name = "订单号")
    private String parentOrderSn;

    /** 违规类型 */
    @Excel(name = "违规类型")
    private Integer violationType;

    /** 违规金额 */
    @Excel(name = "违规金额")
    private BigDecimal violationPrice;

    private BigInteger mallId;
    /** 申诉原因 */
    @Excel(name = "申诉原因")
    private String appealReason;

    /** 申诉原因 */
    @Excel(name = "申诉状态 1:申诉失败 0:超时未申诉")
    private Integer appealStage;

    /** 是否申诉 */
    @Excel(name = "是否申诉")
    private String isAppeal;


    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public BigInteger getMallId() {
        return mallId;
    }

    public void setMallId(BigInteger mallId) {
        this.mallId = mallId;
    }

    public String getAppealReason() {
        return appealReason;
    }

    public void setAppealReason(String appealReason) {
        this.appealReason = appealReason;
    }

    public Integer getAppealStage() {
        return appealStage;
    }

    public void setAppealStage(Integer appealStage) {
        this.appealStage = appealStage;
    }

    public String getIsAppeal() {
        return isAppeal;
    }

    public void setIsAppeal(String isAppeal) {
        this.isAppeal = isAppeal;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getParentOrderSn() {
        return parentOrderSn;
    }

    public void setParentOrderSn(String parentOrderSn) {
        this.parentOrderSn = parentOrderSn;
    }

    public Integer getViolationType() {
        return violationType;
    }

    public void setViolationType(Integer violationType) {
        this.violationType = violationType;
    }

    public BigDecimal getViolationPrice() {
        return violationPrice;
    }

    public void setViolationPrice(BigDecimal violationPrice) {
        this.violationPrice = violationPrice;
    }

    @Override
    public String toString() {
        return "TemuTargetAppeals{" +
                "id=" + id +
                ", mallName='" + mallName + '\'' +
                ", parentOrderSn='" + parentOrderSn + '\'' +
                ", violationType=" + violationType +
                ", violationPrice=" + violationPrice +
                ", mallId=" + mallId +
                ", appealReason='" + appealReason + '\'' +
                ", appealStage=" + appealStage +
                ", isAppeal='" + isAppeal + '\'' +
                '}';
    }
}
