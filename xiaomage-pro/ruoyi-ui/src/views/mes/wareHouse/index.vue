<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <!-- <el-form-item label="扎码--唯一二维码" prop="packCode">
        <el-input
          v-model="queryParams.packCode"
          placeholder="请输入扎码--唯一二维码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="项目" prop="houseProject">
        <el-input
          v-model="queryParams.houseProject"
          placeholder="请输入项目"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="skc" prop="skc">
        <el-input
          v-model="queryParams.skc"
          placeholder="请输入skc"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="颜色" prop="color">
        <el-input
          v-model="queryParams.color"
          placeholder="请输入颜色"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="类型" prop="productType">
        <el-input
          v-model="queryParams.productType"
          placeholder="请输入类型"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="仓库名称" prop="houseName">
        <el-input
          v-model="queryParams.houseName"
          placeholder="请输入仓库名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="库位名称" prop="locationName">
        <el-input
          v-model="queryParams.locationName"
          placeholder="请输入库位名称"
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
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
        >新增库存</el-button>
      </el-col>
      <!-- <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
        >盘点</el-button>
      </el-col> -->
<!--      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="outHouse"
        >出库</el-button>
      </el-col> -->
<!--      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:house:remove']"
        >删除</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-button
          type="info"
          plain
          icon="el-icon-upload"
          size="mini"
          @click="importHouse"
        >导入库存</el-button>
      </el-col>
     <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
        >导出库存明细</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="houseList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
    <!--  <el-table-column label="${comment}" align="center" prop="id" /> -->
      <el-table-column label="项目" align="center" prop="houseProject" />
      <!-- <el-table-column label="扎码" align="center" prop="packCode" /> -->
      <el-table-column label="skc" align="center" prop="skc" />
      <el-table-column label="商品编码" align="center" prop="productCode" />
      <el-table-column label="颜色" align="center" prop="color" />
      <!-- <el-table-column label="尺码" align="center" prop="size" /> -->
     <el-table-column label="类型 " align="center" prop="productType" />
      <el-table-column label="库存数" align="center" prop="num" />
     <!-- <el-table-column label="初始数量" align="center" prop="addNum" /> -->
     <!-- <el-table-column label="出库数" align="center" prop="outNum" /> -->
     <el-table-column label="仓库名称" align="center" prop="houseName" />
      <el-table-column label="库位" align="center" prop="locationName" />
      <!-- <el-table-column label="库位编码" align="center" prop="locationCode" /> -->
<!--      <el-table-column label="状态 0有效 1已扫码出库 2作废" align="center" prop="ifGet" /> -->
     <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="inHouse(scope.row)"
          >入库</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="outHouse(scope.row)"
          >出库</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改【请填写功能名称】对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="项目" prop="houseProject">
          <el-input v-model="form.houseProject" placeholder="请输入项目" />
        </el-form-item>
        <el-form-item label="skc" prop="skc">
          <el-input v-model="form.skc" placeholder="请输入skc" />
        </el-form-item>
        <el-form-item label="商品编码" prop="productCode">
          <el-input v-model="form.productCode" placeholder="请输入商品编码" />
        </el-form-item>
        <el-form-item label="颜色" prop="color">
          <el-input v-model="form.color" placeholder="请输入颜色" />
        </el-form-item>
        <el-form-item label="类型" prop="productType">
          <el-input v-model="form.productType" placeholder="请输入类型" />
        </el-form-item>
        <el-form-item label="数量" prop="num">
          <el-input v-model="form.num" placeholder="请输入实际库存" />
        </el-form-item>
        <el-form-item label="仓库名称" prop="houseName">
          <el-input v-model="form.houseName" placeholder="请输入仓库名称" />
        </el-form-item>
        <el-form-item label="库位名称" prop="locationName">
          <el-input v-model="form.locationName" placeholder="请输入库位名称" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>


    <el-dialog :title="title" :visible.sync="outOpen" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="项目" prop="houseProject">
          <el-input readonly v-model="form.houseProject" placeholder="请输入项目" />
        </el-form-item>
        <el-form-item label="skc" prop="skc">
          <el-input readonly v-model="form.skc" placeholder="请输入skc" />
        </el-form-item>
       <el-form-item label="商品编码" prop="productCode">
          <el-input v-model="form.productCode" placeholder="请输入商品编码" />
        </el-form-item>
        <el-form-item label="库存数" prop="num">
          <el-input readonly v-model="form.num" placeholder="请输入实际库存" />
        </el-form-item>
        <el-form-item label="出库数" prop="addNum">
          <el-input v-model="form.addNum" placeholder="请输入实际库存" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="outHouseSub">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>


    <el-dialog :title="title" :visible.sync="inOpen" width="500px" append-to-body>
          <el-form ref="form" :model="form" :rules="rules" label-width="80px">
            <el-form-item label="项目" prop="houseProject">
              <el-input readonly v-model="form.houseProject" placeholder="请输入项目" />
            </el-form-item>
            <el-form-item label="skc" prop="skc">
              <el-input readonly v-model="form.skc" placeholder="请输入skc" />
            </el-form-item>
            <el-form-item label="商品编码" prop="productCode">
               <el-input v-model="form.productCode" placeholder="请输入商品编码" />
             </el-form-item>
            <el-form-item label="库存数" prop="num">
              <el-input readonly v-model="form.num" placeholder="请输入实际库存" />
            </el-form-item>
            <el-form-item label="入库数" prop="addNum">
              <el-input v-model="form.addNum" placeholder="请输入实际库存" />
            </el-form-item>
          </el-form>
          <div slot="footer" class="dialog-footer">
            <el-button type="primary" @click="inHouseSub">确 定</el-button>
            <el-button @click="cancel">取 消</el-button>
          </div>
        </el-dialog>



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
import { listHouse, getHouse, delHouse, addHouse, updateHouse, outHouseNum,inHouseNum } from "@/api/temu/wareHouse"
import { getToken } from "@/utils/auth"

export default {
  name: "House",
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
      upload: {
        open: false,
        title: "",
        isUploading: false,
        updateSupport: 0,
        headers: { Authorization: "Bearer " + getToken() },
        url: process.env.VUE_APP_BASE_API + "/mes/house/importData"
      },
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 【请填写功能名称】表格数据
      houseList: [],
      // 弹出层标题
      title: "",
      outOpen: false,
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        packCode: null,
        houseProject: null,
        skc: null,
        productCode: null,
        color: null,
        productType: null,
        num: null,
        addNum: null,
        outNum: null,
        houseName: null,
        locationName: null,
        locationCode: null,
        size: null,
        ifGet: null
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
      listHouse(this.queryParams).then(response => {
        this.houseList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.outOpen = false
      this.inOpen = false
      this.reset()
    },
    // 文件上传成功处理
    handleFileSuccess(response, file, fileList) {
      this.upload.open = false
      this.upload.isUploading = false
      this.$refs.upload.clearFiles()
      this.$alert("<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" + response.msg + "</div>", "导入结果", { dangerouslyUseHTMLString: true })
      this.getList()
    },
    // 文件上传中处理
    handleFileUploadProgress(event, file, fileList) {
      this.upload.isUploading = true
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        packCode: null,
        houseProject: null,
        skc: null,
        productCode: null,
        color: null,
        productType: null,
        num: null,
        addNum: null,
        outNum: null,
        houseName: null,
        locationName: null,
        locationCode: null,
        size: null,
        ifGet: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 打开导入表弹窗 */
    importHouse() {
      this.upload.title = "成衣数据导入"
      this.upload.open = true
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
      this.title = "添加库存信息"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getHouse(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改库存信息"
      })
    },
    outHouse(row){
      this.reset()
      const id = row.id || this.ids
      getHouse(id).then(response => {
        this.form = response.data
        this.form.addNum = 0;
        this.outOpen = true
        this.title = "成衣出库"
      })
    },
    inHouse(row){
      this.reset()
      const id = row.id || this.ids
      getHouse(id).then(response => {
        this.form = response.data
        this.form.addNum = 0;
        this.inOpen = true
        this.title = "成衣入库"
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
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateHouse(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addHouse(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    outHouseSub() {
      var outNum = this.form.addNum;
      var num = this.form.num;
      if(num < outNum){
         this.$modal.msgError("出库数不能大于库存数")
      }else{
        outHouseNum(this.form).then(response => {
          this.$modal.msgSuccess("修改成功")
          this.outOpen = false
          this.getList()
        })
      }
    },
    inHouseSub(){
      var outNum = this.form.addNum;
      var num = this.form.num;
      inHouseNum(this.form).then(response => {
        this.$modal.msgSuccess("修改成功")
        this.inOpen = false
        this.getList()
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除编号为"' + ids + '"的库存信息？').then(function() {
        return delHouse(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('mes/house/export', {
        ...this.queryParams
      }, `house_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
