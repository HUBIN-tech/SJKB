<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="主体" prop="sendWarehouseName">
        <el-input
          v-model="queryParams.orderPayIncrRate"
          placeholder="请输入主题名"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="店铺" prop="mallName">
        <el-input
          v-model="queryParams.mallName"
          placeholder="请输入店铺名"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="获取时间">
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
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" :columns="columns"></right-toolbar>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport">导出</el-button>
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="exportNoPeople">导出未操作人</el-button>
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="exportData">导出每日播报</el-button>
      </el-col>
    </el-row>



    <el-table ref="tables" height="580" :row-class-name="tableRowClassName" v-loading="loading" :data="mesSysList" @selection-change="handleSelectionChange" :default-sort="defaultSort" @sort-change="handleSortChange" >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="店铺名" prop="mallName" width="140" align="center" />
      <el-table-column label="广告费" prop="transactionCost" width="120" align="center" sortable="custom" :sort-orders="['descending', 'ascending']">
        <template slot="header">
            广告费
          <el-tooltip class="item" effect="dark" content="广告费=总广告费/全店销售件数" placement="top">
            <i class="el-icon-question"></i>
          </el-tooltip>
        </template>
        <template slot-scope="scope">
            <span>{{ scope.row.transactionCost}}  </span>
            <span v-if="scope.row.transactionCostIncrRate != null">
              <span v-if="scope.row.transactionCostIncrRate.includes('-')">
                <span :style="{color: 'red'}">({{ scope.row.transactionCostIncrRate}})</span>
              </span>
              <span v-else>
                <span :style="{color: 'green'}">({{ scope.row.transactionCostIncrRate}})</span>
              </span>
            </span>
        </template>
      </el-table-column>
      <el-table-column label="单价" prop="orderNumPrice" width="110" sortable="custom" :sort-orders="['descending', 'ascending']" >
        <template slot="header">
              单价
            <el-tooltip class="item" effect="dark" content="单价=全店销售额/全店销售件数" placement="top">
              <i class="el-icon-question"></i>
            </el-tooltip>
          </template>
      </el-table-column>
      <el-table-column label="总广告费" prop="adSpend"  align="center" sortable="custom" :sort-orders="['descending', 'ascending']" >
          <template slot-scope="scope">
              <span>{{ scope.row.adSpend}}  </span>
              <span v-if="scope.row.adSpendIncrRate != null">
                <span v-if="scope.row.adSpendIncrRate.includes('-')">
                  <span :style="{color: 'red'}">({{ scope.row.adSpendIncrRate}})</span>
                </span>
                <span v-else>
                  <span :style="{color: 'green'}">({{ scope.row.adSpendIncrRate}})</span>
                </span>
              </span>
          </template>
      </el-table-column>
      <el-table-column label="销售额" width="170" prop="orderPayAmtAll" align="center">
        <template slot-scope="scope">
          <span>广告:{{ scope.row.orderPayAmtAll}}  </span>
          <span v-if="scope.row.orderPayIncrRate != null">
            <span v-if="scope.row.orderPayIncrRate.includes('-')">
              <span :style="{color: 'red'}">({{ scope.row.orderPayIncrRate}})</span>
            </span>
            <span v-else>
              <span :style="{color: 'green'}">({{ scope.row.orderPayIncrRate}})</span>
            </span>
          </span>
          </br>
          <span>全店:{{ scope.row.allOrderPayAmtAll}}  </span>

          <span v-if="scope.row.allOrderPayIncrRate != null">
            <span v-if="scope.row.allOrderPayIncrRate.includes('-')">
              <span :style="{color: 'red'}">({{ scope.row.allOrderPayIncrRate}})</span>
            </span>
            <span v-else>
              <span :style="{color: 'green'}">({{ scope.row.allOrderPayIncrRate}})</span>
            </span>
          </span>
        </template>
      </el-table-column>
      <el-table-column label="销售件数" prop="goodsNum"  width="100" align="center" >
        <template slot-scope="scope">
          <span>{{ scope.row.goodsNum}}</span>
          </br>
          <span>{{ scope.row.allGoodsNum}}</span>
        </template>
      </el-table-column>
      <el-table-column label="点击量" prop="clkCntAll"width="90"  align="center" >
        <template slot-scope="scope">
          <span>{{ scope.row.clkCntAll}}</span>
          </br>
          <span>{{ scope.row.allClkCntAll}}</span>
        </template>
      </el-table-column>
      <el-table-column label="曝光量" prop="imprCntAll" width="90"  align="center">
        <template slot-scope="scope">
          <span>{{ scope.row.imprCntAll}}</span>
          </br>
          <span>{{ scope.row.allImprCntAll}}</span>
        </template>
      </el-table-column>

      <el-table-column label="日期" prop="addDate" width="100" align="center"  />
      <el-table-column label="上新数" prop="totalNum" width="90" align="center" sortable="custom" :sort-orders="['descending', 'ascending']" />
      <el-table-column label="加站数" prop="publishNum" width="90"  align="center" sortable="custom" :sort-orders="['descending', 'ascending']" />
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
import { list } from "@/api/temu/temuSpuPush"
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
      dateRange: [new Date().toISOString().slice(0, 10) ,new Date().toISOString().slice(0, 10) ],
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
    handleExport() {
      this.download('/temu/temuSpuPush/export', {
        ...this.queryParams
      }, `role_${new Date().getTime()}.xlsx`)
    },
    exportNoPeople(){
      this.download('/temu/temuSpuPush/exportNoPeople', {
        ...this.queryParams
      }, `role_${new Date().getTime()}.xlsx`)
    },
    exportData(){
      this.download('/temu/temuSpuPush/exportData', {
        ...this.queryParams
      }, `role_${new Date().getTime()}.xlsx`)
    },
    handleSortChange({ column, prop, order }) {
      this.queryParams.orderByColumn = prop
      this.queryParams.isAsc = order
      this.getList()
    },
    leaveNum(row) {
      var allOrderPayAmtAll = row.allOrderPayAmtAll;
      if (allOrderPayAmtAll === null || allOrderPayAmtAll===0) {
         return 0;
      }
      var allGoodsNum = row.allGoodsNum;
      if (allGoodsNum === null|| allGoodsNum===0) {
         return 0;
      }
      return (allOrderPayAmtAll/allGoodsNum).toFixed(2);
    },
    // 文件上传中处理
    handleFileUploadProgress(event, file, fileList) {
      this.upload.isUploading = true
    },
    tableRowClassName({ row, rowIndex }) {
      var transactionCost = row.transactionCost;
      if (transactionCost === null) {
         transactionCost = 0;
      }
      var orderNumPrice = row.orderNumPrice;
      if (orderNumPrice === null) {
         orderNumPrice = 0;
      }
      if (orderNumPrice <= 26 && orderNumPrice != 0) {//单价小于26变红
          return "row-red";
      }
      if (transactionCost >=5.5) {//广告费大于5.5变黄
        // var num = orderNumPrice - transactionCost;
        return "row-orange";
      }
       return "";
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
 .el-table .row-orange {
  background-color: #ffe9a6;
}

</style>
