<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="店铺" prop="mallName">
        <el-input
          v-model="queryParams.mallName"
          placeholder="请输入店铺"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="售后单号" prop="parentAfterSalesSn">
        <el-input
          v-model="queryParams.parentAfterSalesSn"
          placeholder="请输入售后单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="售后子单号" prop="afterSalesSn">
        <el-input
          v-model="queryParams.afterSalesSn"
          placeholder="请输入售后子单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单号" prop="parentOrderSn">
        <el-input
          v-model="queryParams.parentOrderSn"
          placeholder="请输入订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="refundList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="售后单号" align="center" prop="parentAfterSalesSn" />
      <el-table-column label="售后单类型" align="center" prop="afterSalesTypeDesc" />
      <el-table-column label="类型描述" align="center" prop="afterSalesTypeRemark" />
      <el-table-column label="属性" align="center" prop="goodsSpec" />
      <el-table-column label="skuid" align="center" prop="productSkuId" />
      <el-table-column label="skcid" align="center" prop="productSkcId" />
      <el-table-column label="spuid" align="center" prop="productSpuId" />
      <el-table-column label="售后子单号" align="center" prop="afterSalesSn" />
      <el-table-column label="退款原因" align="center" prop="afterSalesReasonDesc" />
      <el-table-column label="订单号" align="center" prop="parentOrderSn" />
      <el-table-column label="订单状态" align="center" prop="parentOrderShippingStatusDesc" />
      <el-table-column label="售后来源" align="center" prop="applicantScene" />
      <el-table-column label="请求时间" align="center" prop="beginTime" />
      <el-table-column label="完成时间" align="center" prop="finishTime" />
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

  </div>
</template>

<script>
import { listRefund, getRefund, delRefund, addRefund, updateRefund } from "@/api/temu/refund"

export default {
  name: "Refund",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 【请填写功能名称】表格数据
      refundList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        mallId: null,
        mallName: null,
        parentAfterSalesSn: null,
        afterSalesTypeDesc: null,
        afterSalesTypeRemark: null,
        goodsSpec: null,
        productSkuId: null,
        productSkcId: null,
        productSpuId: null,
        afterSalesSn: null,
        afterSalesReasonDesc: null,
        parentOrderSn: null,
        parentOrderShippingStatusDesc: null,
        applicantScene: null,
        beginTime: null,
        finishTime: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询【请填写功能名称】列表 */
    getList() {
      this.loading = true
      listRefund(this.queryParams).then(response => {
        this.refundList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        mallId: null,
        mallName: null,
        parentAfterSalesSn: null,
        afterSalesTypeDesc: null,
        afterSalesTypeRemark: null,
        goodsSpec: null,
        productSkuId: null,
        productSkcId: null,
        productSpuId: null,
        afterSalesSn: null,
        afterSalesReasonDesc: null,
        parentOrderSn: null,
        parentOrderShippingStatusDesc: null,
        applicantScene: null,
        beginTime: null,
        finishTime: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加【请填写功能名称】"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getRefund(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改【请填写功能名称】"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateRefund(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addRefund(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除【请填写功能名称】编号为"' + ids + '"的数据项？').then(function() {
        return delRefund(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('temu/refund/export', {
        ...this.queryParams
      }, `refund_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
