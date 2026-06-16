<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="货号" prop="skuCode">
        <el-input
          v-model="queryParams.skuCode"
          placeholder="请输入货号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="品名" prop="factoryName">
        <el-input
          v-model="queryParams.factoryName"
          placeholder="请输入工厂品名"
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
      <el-col :span="1.5">
        <el-button type="info" plain icon="el-icon-upload2" size="mini" @click="handleImport">导入</el-button>
      </el-col>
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

    <el-table v-loading="loading" :data="palletList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="编号" align="center" prop="id" />
      <el-table-column label="类型" align="center" prop="type" />
      <el-table-column label="货号" align="center" prop="skuCode" />
      <el-table-column label="工厂品名" align="center" prop="factoryName" />
      <el-table-column label="胚衣成本" align="center" prop="embryoCost" />
      <el-table-column label="单面印花" align="center" prop="onePrintingCost" />
      <el-table-column label="双面印花" align="center" prop="twoPrintingCost" />
      <!-- <el-table-column label="图片" align="center" prop="img" /> -->
      <el-table-column label="图片">
        <template slot-scope="scope">
          <img :src="scope.row.img" @click="handleZoom(scope.row.img)" style="width: 50px; height: 50px;">
        </template>
      </el-table-column>
      <el-table-column label="颜色" align="center" prop="color" />
      <el-table-column label="面料信息" align="center" prop="fabricDatail" />
      <el-table-column label="面料成份" align="center" prop="component" />
      <el-table-column label="尺码" align="center" prop="size" />
      <el-table-column label="克重" align="center" prop="gramWeight" />
      <el-table-column label="库存" align="center" prop="inventoryNum" />
      <el-table-column label="映射编码" align="center" prop="mappingEncoding" />
      <!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:pallet:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:pallet:remove']"
          >删除</el-button>
        </template>
      </el-table-column> -->
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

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

    <!-- 添加或修改货盘记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="货号" prop="skuCode">
          <el-input v-model="form.skuCode" placeholder="请输入货号" />
        </el-form-item>
        <el-form-item label="工厂品名" prop="factoryName">
          <el-input v-model="form.factoryName" placeholder="请输入工厂品名" />
        </el-form-item>
        <el-form-item label="胚衣成本" prop="embryoCost">
          <el-input v-model="form.embryoCost" placeholder="请输入胚衣成本" />
        </el-form-item>
        <el-form-item label="单面印花" prop="onePrintingCost">
          <el-input v-model="form.onePrintingCost" placeholder="请输入单面印花" />
        </el-form-item>
        <el-form-item label="双面印花" prop="twoPrintingCost">
          <el-input v-model="form.twoPrintingCost" placeholder="请输入双面印花" />
        </el-form-item>
        <!-- <el-form-item label="图片" prop="img">
          <el-input v-model="form.img" placeholder="请输入图片" />
        </el-form-item> -->
        <el-form-item label="图片" prop="img">
                          <el-upload
                           class="avatar-uploader"
                           :action="ploadUrl"
                           :show-file-list="false"
                           :on-success="handleUploadSuccess"
                           :on-error="handleUploadError"
                           accept="image/*">
                           <img v-if="imageUrl" :src="form.img" v-model="form.img" class="avatar">
                           <i v-else class="el-icon-plus avatar-uploader-icon"></i>
                         </el-upload>
        </el-form-item>
        <el-form-item label="颜色" prop="color">
          <el-input v-model="form.color" placeholder="请输入颜色" />
        </el-form-item>
        <el-form-item label="面料信息" prop="fabricDatail">
          <el-input v-model="form.fabricDatail" placeholder="请输入面料信息" />
        </el-form-item>
        <el-form-item label="面料成份" prop="component">
          <el-input v-model="form.component" placeholder="请输入面料成份" />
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
import { listPallet, getPallet, delPallet, addPallet, updatePallet } from "@/api/mes/pallet"
import { getToken } from "@/utils/auth"

export default {
  name: "Pallet",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      ploadUrl: process.env.VUE_APP_BASE_API + "/mes/workOrder/uploadImgs",
      upload: {
        open: false,
        title: "",
        isUploading: false,
        updateSupport: 0,
        headers: { Authorization: "Bearer " + getToken() },
        url: process.env.VUE_APP_BASE_API + "/mes/pallet/importData"
      },
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 货盘记录表格数据
      palletList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        skuCode: null,
        factoryName: null,
        embryoCost: null,
        onePrintingCost: null,
        twoPrintingCost: null,
        img: null,
        color: null,
        fabricDatail: null,
        component: null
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
    /** 查询货盘记录列表 */
    getList() {
      this.loading = true
      listPallet(this.queryParams).then(response => {
        this.palletList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    handleUploadSuccess(res) {
      if (res.code === 200) {
        this.form.img = ""+res.imgUrl;
        this.$message.success("图片上传成功");
      } else {
        this.$message.error(res.msg);
      }
    },
    handleUploadError() {
      this.$message.error("图片上传失败");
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
    // 表单重置
    reset() {
      this.form = {
        id: null,
        skuCode: null,
        factoryName: null,
        embryoCost: null,
        onePrintingCost: null,
        twoPrintingCost: null,
        img: null,
        color: null,
        fabricDatail: null,
        component: null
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
    submitFileForm() {
      const file = this.$refs.upload.uploadFiles
      if (!file || file.length === 0 || !file[0].name.toLowerCase().endsWith('.xls') && !file[0].name.toLowerCase().endsWith('.xlsx')) {
        this.$modal.msgError("请选择后缀为 “xls”或“xlsx”的文件。")
        return
      }
      this.$refs.upload.submit()
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加货盘记录"
    },
    handleImport() {
      this.upload.title = "货盘数据导入"
      this.upload.open = true
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getPallet(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改货盘记录"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updatePallet(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addPallet(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除货盘记录编号为"' + ids + '"的数据项？').then(function() {
        return delPallet(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('mes/pallet/export', {
        ...this.queryParams
      }, `pallet_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
