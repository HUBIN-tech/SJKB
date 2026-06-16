<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="订单号" prop="orderNo">
        <el-input
          v-model="queryParams.orderNo"
          placeholder="请输入订单号"
          clearable
          @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="货号" prop="codeNo">
        <el-input
          v-model="queryParams.codeNo"
          placeholder="请输入货号"
          clearable
          @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="指定人" prop="assigner">
        <el-input
          v-model="queryParams.assigner"
          placeholder="请输入指定人"
          clearable
          @keyup.enter.native="handleQuery"/>
      </el-form-item>
      <el-form-item label="工单状态" prop="status">
        <el-select
          v-model="queryParams.status"
          placeholder="工单状态"
          clearable
          style="width: 240px">
          <el-option label="已完成" value="1"/>
          <el-option label="未处理" value="0"/>
        </el-select>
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
          @click="handleAddAll"
        >抓取银河工单</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:order:add']"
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
          v-hasPermi="['system:order:edit']"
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
          v-hasPermi="['system:order:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:order:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="店铺" align="center" prop="mallName" />
      <el-table-column label="图片">
        <template slot-scope="scope">
          <img :src="scope.row.img" @click="handleZoom(scope.row.img)" style="width: 50px; height: 50px;">
        </template>
      </el-table-column>
      <el-table-column label="订单号" align="center" prop="orderNo" />
      <el-table-column label="规格属性" align="center" prop="shipmentNo" />
      <el-table-column label="货号" align="center" prop="codeNo" />
      <el-table-column label="映射编码" align="center" prop="mappingCode" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="指定人" align="center" prop="assigner" />
      <el-table-column label="状态" align="center" :formatter="dataStatus" prop="status" />
      <el-table-column label="问题反馈" align="center" prop="problem">
          <template slot-scope="scope">
            <el-input @blur="updateScope(scope.$index, scope.row)" v-model="scope.row.problem"></el-input>
          </template>
      </el-table-column>
      <el-table-column label="发起时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="完成时间" align="center" prop="finshTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.finshTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
    </el-table>
    <el-dialog :visible.sync="dialogVisible" width="35%">
      <img :src="zoomedImageUrl" width="100%">
    </el-dialog>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="规格属性" prop="shipmentNo">
              <el-input v-model="form.shipmentNo" placeholder="请输入规格属性" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="订单号" prop="orderNo">
              <el-input v-model="form.orderNo" placeholder="请输入订单号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
             <el-form-item label="货号" prop="codeNo">
                <el-input v-model="form.codeNo" placeholder="请输入货号" />
             </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="映射编码" prop="mappingCode">
              <el-input v-model="form.mappingCode" placeholder="请输入映射编码" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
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
          </el-col>
          <el-col :span="12">
            <el-form-item label="备注" prop="remark">
                <el-input v-model="form.remark" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
             <el-form-item label="指定人" prop="assigner">
               <el-input v-model="form.assigner" placeholder="请输入指定人" />
             </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属店铺" prop="mallName">
              <el-input v-model="form.mallName" placeholder="请输入店铺" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- <el-form-item label="完成时间" prop="finshTime">
          <el-date-picker clearable
            v-model="form.finshTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择完成时间">
          </el-date-picker>
        </el-form-item> -->
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listOrder, getOrder, delOrder, addOrder, updateOrder, handleAddAll, updateScope } from "@/api/mes/workOrder"

export default {
  name: "Order",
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
      ploadUrl: process.env.VUE_APP_BASE_API + "/mes/workOrder/uploadImgs",
      imageUrl: '',
      dialogVisible: false,
      zoomedImageUrl: '',
      // 总条数
      total: 0,
      // 【请填写功能名称】表格数据
      orderList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        shipmentNo: null,
        orderNo: null,
        codeNo: null,
        mappingCode: null,
        img: null,
        assigner: null,
        status: null,
        problem: null,
        finshTime: null,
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
    /** 查询【请填写功能名称】列表 */
    getList() {
      this.loading = true
      listOrder(this.queryParams).then(response => {
        this.orderList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    updateScope(index, row) {
      updateScope(row.id,row.problem).then(response => {
        this.$modal.msgSuccess("执行成功")
      })
    },
    dataStatus(row){
      var status = row.status;
      if (status === 1) {
        return "已完成";
      }
      return "未处理";
    },
    handleZoom(imageUrl) {
      this.zoomedImageUrl = imageUrl;
      this.dialogVisible = true;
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
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        shipmentNo: null,
        orderNo: null,
        codeNo: null,
        mappingCode: null,
        img: null,
        remark: null,
        assigner: null,
        status: null,
        problem: null,
        createTime: null,
        finshTime: null,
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
      this.title = "添加工单"
    },
    handleAddAll(){
      // const ids = row.id || this.ids
      handleAddAll().then(response => {
        this.$modal.msgSuccess("执行成功")
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getOrder(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改工单"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOrder(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addOrder(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除工单编号为"' + ids + '"的数据项？').then(function() {
        return delOrder(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/order/export', {
        ...this.queryParams
      }, `order_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
