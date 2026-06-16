package com.ruoyi.common.core.domain.temu;

import com.ruoyi.common.annotation.Excel;

public class TemuSpuImg {
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "序号", cellType = Excel.ColumnType.NUMERIC)
    private Long id;

    /** 主题 */
    @Excel(name = "主题")
    private String sysName;

    /** 店铺 */
    @Excel(name = "店铺")
    private String mallName;

    /** 颜色 + 尺码 */
    @Excel(name = "颜色+尺码")
    private String className;

    /** 图片地址 */
    @Excel(name = "图片地址")
    private String previewImgUrl;

    /** spu */
    @Excel(name = "spu")
    private String spu;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getPreviewImgUrl() {
        return previewImgUrl;
    }

    public void setPreviewImgUrl(String previewImgUrl) {
        this.previewImgUrl = previewImgUrl;
    }

    public String getSpu() {
        return spu;
    }

    public void setSpu(String spu) {
        this.spu = spu;
    }
}
