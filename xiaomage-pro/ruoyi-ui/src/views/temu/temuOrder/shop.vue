<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="主体" prop="sendWarehouseName">
        <el-input
          v-model="queryParams.sendWarehouseName"
          placeholder="请输入主体"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="店铺名" prop="mallName">
        <el-input
          v-model="queryParams.mallName"
          placeholder="请输入店铺名"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单号" prop="parentOrderSn">
        <el-input
          v-model="queryParams.parentOrderSn"
          placeholder="请输入订单号"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="子单号" prop="orderSn">
        <el-input
          v-model="queryParams.orderSn"
          placeholder="请输入子单号"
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

    <!-- <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="info" plain icon="el-icon-upload2" size="mini" @click="handleImport" v-hasPermi="['temu:temuOrder:import']">导入</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['system:user:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" :columns="columns"></right-toolbar>
    </el-row> -->



    <el-table ref="tables" v-loading="loading" :data="mesSysList" @selection-change="handleSelectionChange" :default-sort="defaultSort" @sort-change="handleSortChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="日期" align="center" prop="parentOrderTimeStr" width="180" v-if="columns.parentOrderTimeStr.visible">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.parentOrderTimeStr) }}</span>
        </template>
      </el-table-column> -->
      <el-table-column label="主体" prop="parentOrderSn" :show-overflow-tooltip="true"  width="150" />
      <el-table-column label="店铺" prop="mallName" :show-overflow-tooltip="true"  width="150" />
      <el-table-column label="销售件数" prop="orderNum" width="100"  />
      <el-table-column label="退回件数" prop="orderStatus" width="100"  />
      <el-table-column label="总成本" prop="cost" width="100"  />
      <el-table-column label="单件成本" prop="cost" width="100" :formatter="oneCost" />
      <el-table-column label="运费补贴" prop="freightRevenue" width="100"  />
      <el-table-column label="运费补贴均价" prop="freightRevenue" width="100" :formatter="avgfreightRevenue"  />
      <el-table-column label="运费成本" prop="carriagePrice" width="100"  />
      <el-table-column label="运费成本均价" prop="carriagePrice" width="100" :formatter="avgcarriagePrice"  />
      <el-table-column label="推广费" prop="promotionPrice" width="100"  />
      <el-table-column label="单件推广费" prop="promotionPrice" width="100"  :formatter="avgpromotionPrice" />
      <el-table-column label="单件服装利润" prop="promotionPrice" width="100" :formatter="oneSum" />
      <el-table-column label="单件运费利润" prop="promotionPrice" width="100" :formatter="avgYunFeiPrice" />
      <el-table-column label="其余费用(场地人工...)" prop="extraPrice" width="100"  />
      <el-table-column label="总收入" width="150" prop="transaction" :formatter="sumTransaction"></el-table-column>
      <el-table-column label="总成本" width="150" prop="carriagePrice1" :formatter="sumCarriagePrice" ></el-table-column>
      <el-table-column label="总利润" prop="carriagePrice1" :formatter="AllSum" ></el-table-column>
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
import { addTemuList,list,getTemuSaleDay,updateScope,updateExtraPrice } from "@/api/temu/shop"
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
        url: process.env.VUE_APP_BASE_API + "/temu/temuOrder/importData"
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
        // parentOrderSn: { label: '', visible: true },
        // mallName: { label: '店铺名', visible: true },
        // parentOrderSn: { label: '订单号', visible: true },
        // parentOrderStatus: { label: '订单状态', visible: true },
        // orderSn: { label: '子单号', visible: true },
        // orderNum: { label: '子单数量', visible: true },
        // parentOrderTimeStr: { label: '订单创建时间', visible: true },
        // cost: { label: '成本', visible: true },
        // transaction: { label: '交易收入', visible: true },
        // afterSales: { label: '售后退款', visible: true },
        // freightRevenue: { label: '运费补贴', visible: true },
        // freightRefund: { label: '运费退款', visible: true },
        // promotionPrice: { label: '推广费', visible: true },
        // carriagePrice: { label: '实际运费', visible: true },
        // extraPrice: { label: '其余费用', visible: true },
        // carriagePrice1: { label: '利润', visible: true }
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
    oneCost(row){
      var orderNum = row.orderNum;
      if (orderNum === null) {
         orderNum = 0;
      }
      var cost = row.cost;
      if (cost === null) {
         cost = 0;
      }
      return (cost/orderNum).toFixed(2);
    },
    oneSum(row){
      var transaction = row.transaction;
      if (transaction === null) {
         transaction = 0;
      }
      var cost = row.cost;
      if (cost === null) {
         cost = 0;
      }
      var promotionPrice = row.promotionPrice;
      if (promotionPrice === null) {
         promotionPrice = 0;
      }
      var extraPrice = row.extraPrice;
      if (extraPrice === null) {
         extraPrice = 0;
      }
      var orderNum = row.orderNum;
      if (orderNum === null) {
         orderNum = 0;
      }
      return ((transaction-cost-promotionPrice-extraPrice)/orderNum).toFixed(2);
    },
    AllSum(row){
      var transaction = row.transaction;
      if (transaction === null) {
         transaction = 0;
      }
      var freightRevenue = row.freightRevenue;
      if (freightRevenue === null) {
         freightRevenue = 0;
      }
      var cost = row.cost;
      if (cost === null) {
         cost = 0;
      }
      var carriagePrice = row.carriagePrice;
      if (carriagePrice === null) {
         carriagePrice = 0;
      }
      var promotionPrice = row.promotionPrice;
      if (promotionPrice === null) {
         promotionPrice = 0;
      }
      var extraPrice = row.extraPrice;
      if (extraPrice === null) {
         extraPrice = 0;
      }
      return (transaction + freightRevenue-(cost+carriagePrice+promotionPrice+extraPrice)).toFixed(2);
    },
    sumTransaction(row){
      var transaction = row.transaction;
      if (transaction === null) {
         transaction = 0;
      }
      var freightRevenue = row.freightRevenue;
      if (freightRevenue === null) {
         freightRevenue = 0;
      }
      return (transaction + freightRevenue).toFixed(2);
    },
    sumCarriagePrice(row){
      var cost = row.cost;
      if (cost === null) {
         cost = 0;
      }
      var carriagePrice = row.carriagePrice;
      if (carriagePrice === null) {
         carriagePrice = 0;
      }
      var promotionPrice = row.promotionPrice;
      if (promotionPrice === null) {
         promotionPrice = 0;
      }
      var extraPrice = row.extraPrice;
      if (extraPrice === null) {
         extraPrice = 0;
      }
      return (cost+carriagePrice+promotionPrice+extraPrice).toFixed(2);
    },
    avgYunFeiPrice(row){
      var orderNum = row.orderNum;
      if (orderNum === null) {
         orderNum = 0;
      }
      var carriagePrice = row.carriagePrice;
      if (carriagePrice === null) {
         carriagePrice = 0;
      }
      var freightRevenue = row.freightRevenue;
      if (freightRevenue === null) {
         freightRevenue = 0;
      }
      var yunFeiPrice = freightRevenue-carriagePrice;
      return (yunFeiPrice/orderNum).toFixed(2);
    },
    avgpromotionPrice(row) {
      var orderNum = row.orderNum;
      if (orderNum === null) {
         orderNum = 0;
      }
      var promotionPrice = row.promotionPrice;
      if (promotionPrice === null) {
         promotionPrice = 0;
      }
      return (promotionPrice/orderNum).toFixed(2);
    },
    avgcarriagePrice(row) {
      var orderNum = row.orderNum;
      if (orderNum === null) {
         orderNum = 0;
      }
      var carriagePrice = row.carriagePrice;
      if (carriagePrice === null) {
         carriagePrice = 0;
      }
      return (carriagePrice/orderNum).toFixed(2);
    },
    avgfreightRevenue(row) {
      var orderNum = row.orderNum;
      if (orderNum === null) {
         orderNum = 0;
      }
      var freightRevenue = row.freightRevenue;
      if (freightRevenue === null) {
         freightRevenue = 0;
      }
      return (freightRevenue/orderNum).toFixed(2);
    },
    updateScope(index, row) {
      updateScope(row.id,row.cost).then(response => {
        this.$modal.msgSuccess("执行成功")
      })
    },
    updateExtraPrice(index, row) {
      updateExtraPrice(row.id,row.extraPrice).then(response => {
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
      this.upload.title = "结算数据导入"
      this.upload.open = true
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
