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
      <el-form-item label="订单号" prop="parentOrderSn">
        <el-input
          v-model="queryParams.parentOrderSn"
          placeholder="请输入订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="金额" prop="violationPrice">
        <el-input
          v-model="queryParams.violationPrice"
          placeholder="请输入金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否申诉" prop="isAppeal">
        <el-input
          v-model="queryParams.isAppeal"
          placeholder="请输入是否申诉"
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
          v-hasPermi="['system:appeals:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="appealsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="编号" align="center" prop="id" /> -->
      <el-table-column label="店铺" align="center" prop="mallName" />
      <el-table-column label="订单号" align="center" prop="parentOrderSn" />
      <el-table-column label="违规类型" align="center" prop="violationType" />
      <el-table-column label="金额" align="center" prop="violationPrice" />
      <el-table-column label="申诉原因" align="center" prop="appealReason" />
      <el-table-column label="申诉状态" align="center" prop="appealStage" />
      <el-table-column label="是否申诉" align="center" prop="isAppeal" />
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改罚款信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="订单号" prop="parentOrderSn">
          <el-input v-model="form.parentOrderSn" placeholder="请输入订单号" />
        </el-form-item>
        <el-form-item label="金额" prop="violationPrice">
          <el-input v-model="form.violationPrice" placeholder="请输入金额" />
        </el-form-item>
        <el-form-item label="申诉原因" prop="appealReason">
          <el-input v-model="form.appealReason" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="1申诉失败 0超时未申诉" prop="appealStage">
          <el-input v-model="form.appealStage" placeholder="请输入1申诉失败 0超时未申诉" />
        </el-form-item>
        <el-form-item label="是否申诉" prop="isAppeal">
          <el-input v-model="form.isAppeal" placeholder="请输入是否申诉" />
        </el-form-item>
        <el-form-item label="${comment}" prop="mallId">
          <el-input v-model="form.mallId" placeholder="请输入${comment}" />
        </el-form-item>
        <el-form-item label="${comment}" prop="mallName">
          <el-input v-model="form.mallName" placeholder="请输入${comment}" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listAppeals, getAppeals, delAppeals, addAppeals, updateAppeals } from "@/api/temu/appeals"

export default {
  name: "Appeals",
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
      // 罚款信息表格数据
      appealsList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        parentOrderSn: null,
        violationType: null,
        violationPrice: null,
        appealReason: null,
        appealStage: null,
        isAppeal: null,
        mallId: null,
        mallName: null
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
    /** 查询罚款信息列表 */
    getList() {
      this.loading = true
      listAppeals(this.queryParams).then(response => {
        this.appealsList = response.rows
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
        parentOrderSn: null,
        violationType: null,
        violationPrice: null,
        appealReason: null,
        appealStage: null,
        isAppeal: null,
        mallId: null,
        mallName: null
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
      this.title = "添加罚款信息"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getAppeals(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改罚款信息"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateAppeals(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addAppeals(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除罚款信息编号为"' + ids + '"的数据项？').then(function() {
        return delAppeals(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('temu/appeals/export', {
        ...this.queryParams
      }, `appeals_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
