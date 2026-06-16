<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
<!--      <el-form-item label="店铺id" prop="mallId">
        <el-input
          v-model="queryParams.mallId"
          placeholder="请输入店铺id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item label="店铺名" prop="mallName">
        <el-input
          v-model="queryParams.mallName"
          placeholder="请输入店铺名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="货号" prop="extCode">
        <el-input
          v-model="queryParams.extCode"
          placeholder="请输入货号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="SPU ID" prop="spuId">
        <el-input
          v-model="queryParams.spuId"
          placeholder="请输入SPU ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select
          v-model="queryParams.status"
          placeholder="状态"
          clearable
          style="width: 240px">
          <el-option label="未执行" value="1"/>
          <el-option label="暂不需改价" value="2"/>
          <el-option label="价格过高,不符合加速规则" value="3"/>
          <el-option label="执行失败,请手动执行" value="4"/>
          <el-option label="已完成" value="8"/>
        </el-select>
      </el-form-item>

<!--      <el-form-item label="操作详情" prop="statusRemark">
        <el-input
          v-model="queryParams.statusRemark"
          placeholder="请输入操作详情"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
<!--      <el-form-item label="价格" prop="upPrice">
        <el-input
          v-model="queryParams.upPrice"
          placeholder="请输入价格"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="执行人Id" prop="upUser">
        <el-input
          v-model="queryParams.upUser"
          placeholder="请输入执行人Id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item> -->
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-input
          v-model="queryParams.upPrice"
          placeholder="请输入加速价格"
          clearable
          size="mini"
          style="width: 150px;"/>
        <el-button
          type="primary"
          plain
          size="mini"
          @click="oneKeyAddSpeed"
          v-hasPermi="['system:acceleration:oneKeyAddSpeed']"
          >一键加速</el-button>
      </el-col>
<!--      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:acceleration:add']"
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
          v-hasPermi="['system:acceleration:edit']"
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
          v-hasPermi="['system:acceleration:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:acceleration:export']"
        >导出</el-button> -->
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="accelerationList" @selection-change="handleSelectionChange">
<!--      <el-table-column type="selection" width="55" align="center" /> -->
   <!--   <el-table-column label="序号" align="center" prop="id" /> -->
      <el-table-column label="店铺id" align="center" prop="mallId" />
      <el-table-column label="店铺名" width="200px" align="center" prop="mallName" />
      <el-table-column label="货号" align="center" prop="extCode" />
      <el-table-column label="SPU ID" align="center" prop="spuId" />
      <el-table-column label="操作详情" align="center" prop="statusRemark" />
      <el-table-column label="状态" align="center" :formatter="dataStatus" prop="status" />
      <el-table-column label="价格" align="center" prop="upPrice" />
      <el-table-column label="执行人Id" align="center" prop="upUser" />
<!--      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:acceleration:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:acceleration:remove']"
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

    <!-- 添加或修改【请填写功能名称】对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="店铺id" prop="mallId">
          <el-input v-model="form.mallId" placeholder="请输入店铺id" />
        </el-form-item>
        <el-form-item label="店铺名" prop="mallName">
          <el-input v-model="form.mallName" placeholder="请输入店铺名" />
        </el-form-item>
        <el-form-item label="货号" prop="extCode">
          <el-input v-model="form.extCode" placeholder="请输入货号" />
        </el-form-item>
        <el-form-item label="SPU ID" prop="spuId">
          <el-input v-model="form.spuId" placeholder="请输入SPU ID" />
        </el-form-item>
        <el-form-item label="操作详情" prop="statusRemark">
          <el-input v-model="form.statusRemark" placeholder="请输入操作详情" />
        </el-form-item>
        <el-form-item label="价格" prop="upPrice">
          <el-input v-model="form.upPrice" placeholder="请输入价格" />
        </el-form-item>
        <el-form-item label="执行人Id" prop="upUser">
          <el-input v-model="form.upUser" placeholder="请输入执行人Id" />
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
import { listAcceleration, getAcceleration, delAcceleration, addAcceleration, updateAcceleration, oneKeyAddSpeed } from "@/api/temu/acceleration"

export default {
  name: "Acceleration",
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
      accelerationList: [],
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
        extCode: null,
        spuId: null,
        statusRemark: null,
        status: null,
        upPrice: null,
        upUser: null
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
      listAcceleration(this.queryParams).then(response => {
        this.accelerationList = response.rows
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
        extCode: null,
        spuId: null,
        statusRemark: null,
        status: null,
        upPrice: null,
        upUser: null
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
    dataStatus(row){
      var status = row.status;
      if (status === 1) {
        return "未执行";
      }else if (status === 2) {
        return "暂不需改价";
      }else if (status === 3) {
        return "价格过高,不符合加速规则";
      }else if (status === 4) {
        return "执行失败,请手动执行";
      }else if (status === 8) {
        return "已完成";
      }
      return "未处理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getAcceleration(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改【请填写功能名称】"
      })
    },
    oneKeyAddSpeed(){
      oneKeyAddSpeed(this.queryParams).then(response => {
         this.$modal.msgSuccess("执行成功")
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateAcceleration(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addAcceleration(this.form).then(response => {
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
        return delAcceleration(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/acceleration/export', {
        ...this.queryParams
      }, `acceleration_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
