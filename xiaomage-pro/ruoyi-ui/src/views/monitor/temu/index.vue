<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch">
      <el-form-item label="账号名" prop="sysName">
              <el-input
                v-model="queryParams.sysName"
                placeholder="请输入账号名"
                clearable
                style="width: 240px"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
            <el-form-item label="子账号" prop="mallName">
              <el-input
                v-model="queryParams.mallName"
                placeholder="请输入子账号"
                clearable
                style="width: 240px"
                @keyup.enter.native="handleQuery"
              />
            </el-form-item>
      <!-- <el-form-item label="角色名称" prop="roleName">
        <el-input
          v-model="queryParams.roleName"
          placeholder="请输入角色名称"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="权限字符" prop="roleKey">
        <el-input
          v-model="queryParams.roleKey"
          placeholder="请输入权限字符"
          clearable
          style="width: 240px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select
          v-model="queryParams.status"
          placeholder="角色状态"
          clearable
          style="width: 240px"
        >
          <el-option
            v-for="dict in dict.type.sys_normal_disable"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="创建时间">
        <el-date-picker
          v-model="dateRange"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item> -->
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
<!--      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="addTemuList"
          v-hasPermi="['monitor:temu:addTemuList']"
        >抓取Temu销售数据</el-button>
      </el-col> -->
      <el-col :span="1.5">
        <el-date-picker v-model="dateRange"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期">
        </el-date-picker>
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="getTemuSaleDay"
          v-hasPermi="['monitor:temu:searchForSemiSupplier']"
        >抓取Temu上新生命周期</el-button>
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="getTemuAdvert"
          v-hasPermi="['monitor:temu:getTemuAdvert']"
        >抓取店铺广告数据</el-button>
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="getTemuSaleMonth"
          v-hasPermi="['temu:finance:getTemuSaleMonth']"
        >抓取Temu订单数据</el-button>
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          v-hasPermi="['galactic:productDetail:getTemuAnalysis']"
          @click="getTemuAnalysis"
        >抓取半托销量分析</el-button>
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          v-hasPermi="['temu:traffic:addTemuTraffic']"
          @click="addTemuTraffic"
        >抓取已发布SPU</el-button>
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="addTemuWorkHouse"
        >抓取合作仓履约订单</el-button>
<!--        <el-col :span="1.5">
          <el-input
            v-model="val"
            placeholder="请输入"
            clearable
            size="mini"
            v-hasPermi="['galactic:productDetail:addVal']"
            style="width: 100px;"/>
          <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="addGalacticVal"
          v-hasPermi="['galactic:productDetail:addVal']">添加银河缓存信息</el-button>
        </el-col> -->
<!--        <el-col :span="1.5">
          <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="getproductDetail"
            v-hasPermi="['galactic:productDetail:getproductDetail']"
          >抓取产品信息</el-button>
        </el-col> -->
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>




    <el-table v-loading="loading" :data="mesSysList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="平台" prop="sysName" width="150" />
      <el-table-column label="主账号id" prop="userId" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="子账号名称" prop="mallName" :show-overflow-tooltip="true" width="200" />
      <el-table-column label="子账号id" prop="mallId" width="200" />
      <el-table-column label="跨境卖货更新时间" align="center" prop="kjUpdateDate" width="180" sortable>
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.kjUpdateDate) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="卖家中心更新时间" align="center" prop="agentsellerUsUpdateDate" width="180" sortable>
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.agentsellerUsUpdateDate) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="广告中心时间" align="center" prop="usUpdateDate" width="180"sortable>
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.usUpdateDate) }}</span>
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


  </div>
</template>

<script>
import { addTemuList,list,getTemuSaleDay,getTemuSaleMonth,getTemuAnalysis,getTemuAdvert,getproductDetail,addGalacticVal,addTemuTraffic,addTemuWorkHouse } from "@/api/monitor/temu"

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
      val: "",
      // 数据范围选项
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
    getTemuSaleMonth(row) {
      const ids = row.id || this.ids;
      var dateRange = this.dateRange;
      dateRange = Array.isArray(dateRange) ? dateRange : []
      const beginTime = dateRange[0]
      const endTime = dateRange[1]
      if(ids === null || ids === "" || ids.length === 0){
        this.$modal.msgError("请选择店铺")
      }else if(dateRange.length === 0 ){
        this.$modal.msgError("请选择日期")
      }else{
        getTemuSaleMonth(ids,beginTime,endTime).then(response => {
          // this.getList()
          this.$modal.msgSuccess("执行成功")
        })
      }

    },
    addTemuWorkHouse(row) {
      const ids = row.id || this.ids;
      var dateRange = this.dateRange;
      dateRange = Array.isArray(dateRange) ? dateRange : []
      const beginTime = dateRange[0]
      const endTime = dateRange[1]
      if(ids === null || ids === "" || ids.length === 0){
        this.$modal.msgError("请选择店铺")
      }else if(dateRange.length === 0 ){
        this.$modal.msgError("请选择日期")
      }else{
        addTemuWorkHouse(ids,beginTime,endTime).then(response => {
          this.$modal.msgSuccess("执行成功")
        })
      }

    },
    getTemuAnalysis(row) {
      const ids = row.id || this.ids;
      if(ids === null || ids === "" || ids.length === 0){
        this.$modal.msgError("请选择店铺")
      }else{
        getTemuAnalysis(ids).then(response => {
          // this.getList()
          this.$modal.msgSuccess("执行成功")
        })
      }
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
      this.handleQuery()
    },
    addTemuList(row) {
      const ids = row.id || this.ids
      addTemuList(ids).then(response => {
        this.getList()
        this.$modal.msgSuccess("执行成功")
      })
    },
    addGalacticVal(row) {
      const ids = row.id || this.ids;
      var galacticVal = this.val;

      if(ids === null || ids === "" || ids.length === 0){
        this.$modal.msgError("请选择店铺")
      }else if(galacticVal === null || galacticVal === ""){
        this.$modal.msgError("请选择缓存信息")
      }else{
        addGalacticVal(ids,galacticVal).then(response => {
          // this.getList()
          this.$modal.msgSuccess("执行成功")
        })
      }

    },
    addTemuTraffic(row){
        const ids = row.id || this.ids;

        if(ids === null || ids === "" || ids.length === 0){
          this.$modal.msgError("请选择店铺")
        }else{
          addTemuTraffic(ids).then(response => {
            // this.getList()
            this.$modal.msgSuccess("执行成功")
          })
        }
    },
    getTemuSaleDay(row) {
      const ids = row.id || this.ids;
      var dateRange = this.dateRange;
      dateRange = Array.isArray(dateRange) ? dateRange : []
      const beginTime = dateRange[0]
      const endTime = dateRange[1]


      if(ids === null || ids === "" || ids.length === 0){
        this.$modal.msgError("请选择店铺")
      }else if(dateRange.length === 0 ){
        this.$modal.msgError("请选择日期")
      }else if(beginTime != endTime){
        this.$modal.msgError("日期仅能选择日维度")
      }else{
        getTemuSaleDay(ids,beginTime,endTime).then(response => {
          // this.getList()
          this.$modal.msgSuccess("执行成功")
        })
      }

    },
    getTemuAdvert(row){
      const ids = row.id || this.ids;
      var dateRange = this.dateRange;
      dateRange = Array.isArray(dateRange) ? dateRange : []
      const beginTime = dateRange[0]
      const endTime = dateRange[1]


      if(ids === null || ids === "" || ids.length === 0){
        this.$modal.msgError("请选择店铺")
      }else if(dateRange.length === 0 ){
        this.$modal.msgError("请选择日期")
      }else if(beginTime != endTime){
        this.$modal.msgError("日期仅能选择日维度")
      }else{
        getTemuAdvert(ids,beginTime,endTime).then(response => {
          this.getList()
          this.$modal.msgSuccess("执行成功")
        })
      }
    },
    getproductDetail(row){
      const ids = row.id || this.ids;
      if(ids === null || ids === "" || ids.length === 0){
        this.$modal.msgError("请选择店铺")
      }else{
        getproductDetail(ids).then(response => {
          this.getList()
          this.$modal.msgSuccess("执行成功")
        })
      }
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
