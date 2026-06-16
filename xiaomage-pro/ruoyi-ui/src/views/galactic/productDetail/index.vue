<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="账号" prop="mallName">
        <el-input
          v-model="queryParams.mallName"
          placeholder="请输入账号"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" :columns="columns"></right-toolbar>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport">导出</el-button>
      </el-col>
    </el-row>





    <el-table ref="tables" height="500" v-loading="loading" :data="mesSysList" @selection-change="handleSelectionChange" :default-sort="defaultSort" @sort-change="handleSortChange" >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="产品编码" prop="productCode" width="220" align="center" />
      <el-table-column label="款号编码" prop="styleCode" width="150" align="center" />
      <el-table-column label="颜色编码" prop="colorCode" width="150" align="center" />
      <el-table-column label="尺码" prop="sizeCode" width="150" align="center" />
      <el-table-column label="重量" prop="weight" width="150" align="center" />
      <el-table-column label="尺寸" prop="size" width="150" align="center" />
      <el-table-column label="库存数量" prop="stockNum" width="150" align="center" />
    </el-table>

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
import { list } from "@/api/galactic/productDetail"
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
        url: process.env.VUE_APP_BASE_API + "/mes/purchase/importData"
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
      //面料列表
      typeOptions: [],
      projectOptions: [],
      //供应商列表
      supplierOptions: [],
      //物料列表
      materialOptions: [],
      //规格列表
      specsOptions: [],
      //单位列表
      unitOptions: [],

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
    updatePrice(){
      var price = this.form.unitPrice
      var amount = this.form.amount
      if(price != null && amount != null){
       this.form.price = (price*amount).toFixed(2);
      }
    },
    updateSupplierName(){
      if(this.form.supplierName != null){
        updateSupplierName(this.form.supplierName).then(response => {
          this.materialOptions = response.materialNames
          this.specsOptions = response.specsNames
          this.unitOptions = response.unitNames
        })
      }

    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "新增采购明细"
      getPurchase().then(response => {
        this.typeOptions = response.typeNames
        this.projectOptions = response.project
        this.supplierOptions = response.supplierNames
        this.materialOptions = response.materialNames
        this.specsOptions = response.specsNames
        this.unitOptions = response.unitNames
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getPurchase(id).then(response => {
        this.typeOptions = response.typeNames
        this.projectOptions = response.project
        this.supplierOptions = response.supplierNames
        this.materialOptions = response.materialNames
        this.specsOptions = response.specsNames
        this.unitOptions = response.unitNames
        this.form = response.data
        this.open = true
        this.title = "修改采购明细"
      })
    },
    reset() {
      this.form = {
        id:undefined,
        purchaseDate: undefined,
        typeName: undefined,
        supplierName: undefined,
        materialName: undefined,
        specsName: undefined,
        num: undefined,
        unitName: undefined,
        amount: undefined,
        unitPrice: undefined,
        price: undefined,
        purchaseUser: undefined,
        signUser: undefined,
        code: undefined,
        remark: undefined
      }
      this.resetForm("form")
    },
    handleSortChange({ column, prop, order }) {
      this.queryParams.orderByColumn = prop
      this.queryParams.isAsc = order
      this.getList()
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
      this.upload.title = "采购数据导入"
      this.upload.open = true
    },
    handleDelete(row) {
      const ids = row.ids || this.ids
      this.$modal.confirm('是否确认删除编号为"' + ids + '"的数据项？').then(function() {
        return delUser(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.dateRange = []
      this.resetForm("queryForm")
      this.queryParams.pageNum = 1
      this.$refs.tables.sort(this.defaultSort.prop, this.defaultSort.order)
    },
    submitFileForm() {
      const file = this.$refs.upload.uploadFiles
      if (!file || file.length === 0 || !file[0].name.toLowerCase().endsWith('.xls') && !file[0].name.toLowerCase().endsWith('.xlsx')) {
        this.$modal.msgError("请选择后缀为 “xls”或“xlsx”的文件。")
        return
      }
      this.$refs.upload.submit()
    },
    /** 提交按钮 */
    submitForm: function() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != undefined) {
            updatePurchase(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addPurchase(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!=1
      this.multiple = !selection.length
    },
    handleExport() {

      this.download('/galactic/productDetail/export', {
        ...this.queryParams
      }, `role_${new Date().getTime()}.xlsx`)
    },
    // 打开加载层
    openLoading() {
      this.$modal.loading("正在加载服务监控数据，请稍候！")
    }
  }
}
</script>
