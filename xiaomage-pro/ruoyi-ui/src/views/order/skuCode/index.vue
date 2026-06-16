<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
<!--      <el-form-item label="账号名" prop="sendWarehouseName">
        <el-input
          v-model="queryParams.sendWarehouseName"
          placeholder="请输入账号"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="店铺名" prop="mallName">
        <el-input
          v-model="queryParams.mallName"
          placeholder="请输入店铺名"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="SKU货号" prop="extCode">
        <el-input
          v-model="queryParams.extCode"
          placeholder="请输入SKU货号"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="颜色/尺码" prop="originalSpecName">
        <el-input
          v-model="queryParams.originalSpecName"
          placeholder="请输入颜色/尺码"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单创建时间">
        <el-date-picker
          v-model="dateRange"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
             <el-button
                type="primary"
                plain
                icon="el-icon-plus"
                size="mini"
                @click="handleAdd"
              >新增</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                type="success"
                plain
                icon="el-icon-edit"
                size="mini"
                :disabled="single"
                @click="handleUpdate"
              >修改</el-button>
            </el-col>
            <el-col :span="1.5">
              <el-button
                type="danger"
                plain
                icon="el-icon-delete"
                size="mini"
                :disabled="multiple"
                @click="handleDelete"
              >删除</el-button>
            </el-col>
<!--            <el-col :span="1.5">
              <el-button
                type="warning"
                plain
                icon="el-icon-download"
                size="mini"
                @click="handleExport"
              >导出</el-button>
            </el-col> -->
       <el-col :span="1.5">
        <el-button type="info" plain icon="el-icon-upload2" size="mini" @click="handleImport" >导入</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" :columns="columns"></right-toolbar>
    </el-row>



    <el-table ref="tables" :row-class-name="tableRowClassName" v-loading="loading" :data="mesSysList" @selection-change="handleSelectionChange" :default-sort="defaultSort" @sort-change="handleSortChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="sku货号" prop="extCode" :show-overflow-tooltip="true"  width="260" />
      <el-table-column label="颜色/尺码" prop="originalSpecName" width="180" />
      <el-table-column label="库存数" prop="productSkuId" width="200"  >
        <template slot-scope="scope">
            <el-input @blur="updateskuCodeNum(scope.$index, scope.row)" v-model="scope.row.productSkuId"></el-input>
          </template>
        </el-table-column>
      <el-table-column label="下单数" prop="orderNum" width="180" />
      <el-table-column label="剩余数" prop="orderNum" :formatter="leaveNum" width="100" />

    </el-table>

    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
          <el-form ref="form" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="SKU货号" prop="extCode">
              <el-input v-model="form.extCode" placeholder="请输入SKU货号" />
            </el-form-item>
            <el-form-item label="数量" prop="num">
              <el-input v-model="form.num" placeholder="请输入数量" />
            </el-form-item>
            <el-form-item label="尺码" prop="originalSpecName">
              <el-input v-model="form.originalSpecName" placeholder="请输入尺码" />
            </el-form-item>
          </el-form>
          <div slot="footer" class="dialog-footer">
            <el-button type="primary" @click="submitForm">确 定</el-button>
            <el-button @click="cancel">取 消</el-button>
          </div>
        </el-dialog>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"/>


    <!-- 用户导入对话框 -->
    <el-dialog :title="upload.title" :visible.sync="upload.open" width="400px" append-to-body>
      <el-upload ref="upload" :limit="1" accept=".xlsx, .xls" :headers="upload.headers" :action="upload.url + '?updateSupport=' + upload.updateSupport" :disabled="upload.isUploading" :on-progress="handleFileUploadProgress" :on-success="handleFileSuccess" :auto-upload="false" drag>
        <i class="el-icon-upload"></i>
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <div class="el-upload__tip text-center" slot="tip">
          <span>仅允许导入xls、xlsx格式文件。</span>
        </div>
      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="upload.open = false">取 消</el-button>
      </div>
    </el-dialog>


  </div>
</template>

<script>
import { addTemuList,list,getTemuSaleDay,updateScope,updateskuCodeNum,getCode, delCode, addCode, updateCode } from "@/api/order/skuCode"
import { getToken } from "@/utils/auth"

export default {
  name: "Server",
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
      // 表格数据
      mesSysList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 是否显示弹出层（数据权限）
      openDataScope: false,
      menuExpand: false,
      menuNodeAll: false,
      deptExpand: true,
      deptNodeAll: false,
      // 日期范围
      dateRange: [],
      // 用户导入参数
      upload: {
        open: false,
        title: "",
        isUploading: false,
        updateSupport: 0,
        headers: { Authorization: "Bearer " + getToken() },
        url: process.env.VUE_APP_BASE_API + "/temu/temuOrder/imporTemuOrderSkuCode"
      },
      dataScopeOptions: [
        {
          value: "1",
          label: "全部数据权限"
        },
        {
          value: "2",
          label: "自定数据权限"
        },
        {
          value: "3",
          label: "本部门数据权限"
        },
        {
          value: "4",
          label: "本部门及以下数据权限"
        },
        {
          value: "5",
          label: "仅本人数据权限"
        }
      ],
      // 菜单列表
      menuOptions: [],
      // 部门列表
      deptOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roleName: undefined,
        roleKey: undefined,
        status: undefined
      },
      // 列信息
      columns: {
      },
      // 表单参数
      form: {},
      defaultProps: {
        children: "children",
        label: "label"
      }
    }
  },
  created() {
    this.getList()
    this.openLoading()
  },
  methods: {
    /** 查询列表信息 */
    getList() {
      this.loading = true
      list(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.mesSysList = response.rows
        this.total = response.total
        this.loading = false
        this.$modal.closeLoading()
      })
    },
    reset() {
      this.form = {
        id: null,
        extCode: null,
        num: null,
        originalSpecName: null
      }
      this.resetForm("form")
    },
     cancel() {
          this.open = false
          this.reset()
        },
    tableRowClassName({ row, rowIndex }) {
      var productSkuId = row.productSkuId;
      if (productSkuId === null) {
         productSkuId = 0;
      }
      var orderNum = row.orderNum;
      if (orderNum === null) {
         orderNum = 0;
      }
      var num = productSkuId - orderNum;
       if (num<5) {
          return "row-red";
       }
       return "";
    },
    leaveNum(row) {
      var productSkuId = row.productSkuId;
      if (productSkuId === null) {
         productSkuId = 0;
      }
      var orderNum = row.orderNum;
      if (orderNum === null) {
         orderNum = 0;
      }
      return productSkuId-orderNum;
    },
    updateScope(index, row) {
      updateScope(row.id,row.cost).then(response => {
        this.$modal.msgSuccess("执行成功")
      })
    },
    updateskuCodeNum(index, row) {
      updateskuCodeNum(row.extCode,row.originalSpecName,row.productSkuId).then(response => {
        this.$modal.msgSuccess("执行成功")
      })
    },
    // 文件上传中处理
    handleFileUploadProgress(event, file, fileList) {
      this.upload.isUploading = true
    },
    // 文件上传成功处理
    handleFileSuccess(response, file, fileList) {
      this.upload.open = false
      this.upload.isUploading = false
      this.$refs.upload.clearFiles()
      this.$alert("<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" + response.msg + "</div>", "导入结果", { dangerouslyUseHTMLString: true })
      this.getList()
    },
    handleImport() {
      this.upload.title = "库存数据导入"
      this.upload.open = true
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
     handleAdd() {
          this.reset()
          this.open = true
          this.title = "添加货号库存"
        },
        /** 修改按钮操作 */
        handleUpdate(row) {
          this.reset()
          const id = row.id || this.ids
          getCode(id).then(response => {
            this.form = response.data
            this.open = true
            this.title = "修改货号库存"
          })
        },
        /** 提交按钮 */
        submitForm() {
          this.$refs["form"].validate(valid => {
            if (valid) {
              if (this.form.id != null) {
                updateCode(this.form).then(response => {
                  this.$modal.msgSuccess("修改成功")
                  this.open = false
                  this.getList()
                })
              } else {
                addCode(this.form).then(response => {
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
          this.$modal.confirm('是否确认删除货号库存编号为"' + ids + '"的数据项？').then(function() {
            return delCode(ids)
          }).then(() => {
            this.getList()
            this.$modal.msgSuccess("删除成功")
          }).catch(() => {})
        },
        /** 导出按钮操作 */
        handleExport() {
          this.download('system/code/export', {
            ...this.queryParams
          }, `code_${new Date().getTime()}.xlsx`)
        },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRange = []
      this.resetForm("queryForm")
      this.queryParams.pageNum = 1
      this.$refs.tables.sort(this.defaultSort.prop, this.defaultSort.order)
    },
    addTemuList(row) {
      const ids = row.id || this.ids
      addTemuList(ids).then(response => {
        this.getList()
        this.$modal.msgSuccess("执行成功")
      })
    },
    getTemuSaleDay(row) {
      const ids = row.id || this.ids
      getTemuSaleDay(ids).then(response => {
        this.getList()
        this.$modal.msgSuccess("执行成功")
      })
    },
    getTemuSaleMonth(row) {
      const ids = row.id || this.ids
      getTemuSaleMonth(ids).then(response => {
        this.getList()
        this.$modal.msgSuccess("执行成功")
      })
    },
    submitFileForm() {
      const file = this.$refs.upload.uploadFiles
      if (!file || file.length === 0 || !file[0].name.toLowerCase().endsWith('.xls') && !file[0].name.toLowerCase().endsWith('.xlsx')) {
        this.$modal.msgError("请选择后缀为 “xls”或“xlsx”的文件。")
        return
      }
      this.$refs.upload.submit()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!=1
      this.multiple = !selection.length
    },
    // 打开加载层
    openLoading() {
      this.$modal.loading("正在加载服务监控数据，请稍候！")
    }
  }
}
</script>
<style>
 .el-table .row-red {
  background-color: #ff9074;
}
</style>
