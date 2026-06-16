<template>
  <div class="app-container">
    <el-breadcrumb separator-class="el-icon-arrow-right" style="margin-left: 45px;">
      <el-breadcrumb-item :to="{ path: '/webIndex' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/webIndex' }">货盘主页</el-breadcrumb-item>
      <el-breadcrumb-item>林淼产品明细</el-breadcrumb-item>
      <el-breadcrumb-item>{{this.data.factoryName}}</el-breadcrumb-item>
    </el-breadcrumb></br></br>
    <el-row :gutter="20">
      <splitpanes>

        <!--图片-->
        <pane size="42">
          <el-col>
<!--            <div class="head-container" style="margin-left: 45px;">
              <el-image style="width: 450px; height: 500px" :src="data.img"></el-image>
            </div> -->
            <div class="block" style="margin-left: 45px;">
                <el-carousel style="width: 450px; height: 500px" trigger="click">
                  <!-- v-for="siz in color" :key="s" -->
                  <el-carousel-item style="width: 450px; height: 500px" v-for="siz in img" :key="item">
                    <el-image style="width: 450px; height: 500px" :src="siz"></el-image>
                  </el-carousel-item>
                </el-carousel>
              </div>
          </el-col>
        </pane>
        <!--用户数据-->
        <pane size="58">
          <el-col>
            <div class="block" id="showDiv">
              <div style="font-size: 40px;">{{this.data.factoryName}}</div></br></br>
              <div>￥{{this.data.onePrintingCost}}(单面) ￥{{this.data.twoPrintingCost}}(双面)</div></br></br>
              <table style="border: 1px solid black;">
               <tr>
                 <td style="font-size: 15px;width: 170px;text-align: center;">{{this.data.skuCode}}</br>货号</td>
                 <td style="font-size: 15px;width: 170px;text-align: center;">{{this.data.fabricDatail}}</br>面料</td>
                 <td style="font-size: 15px;width: 200px;text-align: center;">{{this.data.component}}</br>成分</td>
               </tr>
              </table>
              </br></br>
              <div>
                <el-row :gutter="15">
                  <el-col :span="3"><div style="text-align: center;">颜色:</div></el-col>
                  <el-col :span="4" v-for="siz in color" :key="s" ><div @click="getDetail(siz)" style="background: #d3dce6;text-align: center;margin-top: 2px;">{{siz}}</div></el-col>
                </el-row></br>
                <el-row :gutter="15">
                  <el-col :span="3"><div style="text-align: center;">尺码:</div></el-col>
                  <el-col :span="4" v-for="siz in size" :key="s"><div style="background: #d3dce6;text-align: center;margin-top: 2px;">{{siz}}</div></el-col>
                </el-row></br>
                <el-row :gutter="15">
                  <el-col :span="3"><div style="text-align: center;">映射编码:</div></el-col>
                  <el-col :span="4" v-for="mappp in mappingEncoding" :key="m"><div style="background: #d3dce6;text-align: center;margin-top: 2px;">{{mappp}}</div></el-col>
                </el-row></br>
                <el-row :gutter="15">
                  <el-col :span="3"><div style="text-align: center;">库存:</div></el-col>
                  <el-col :span="4" v-for="inventory in inventoryNum" :key="i"><div style="background: #d3dce6;text-align: center;margin-top: 2px;">{{inventory}}</div></el-col>
                </el-row></br>
                <el-row :gutter="15">
                  <el-col :span="3"><div style="text-align: center;">克重:</div></el-col>
                  <el-col :span="4" v-for="gram in gramWeight" :key="g"><div style="background: #d3dce6;text-align: center;margin-top: 2px;">{{gram}}</div></el-col>
                </el-row>
              </div>
            </div>
          </el-col>
        </pane>
      </splitpanes>
    </el-row>


  </div>
</template>

<script>
  import { getInfoById,getDetail } from "@/api/mes/webIndex"
  import Treeselect from "@riophae/vue-treeselect"
  import "@riophae/vue-treeselect/dist/vue-treeselect.css"
  import IconSelect from "@/components/IconSelect"
  import { Splitpanes, Pane } from "splitpanes"
  import "splitpanes/dist/splitpanes.css"
  export default {
     components: { Treeselect, Splitpanes, Pane },
    data() {
      return {
        data: [],
        gramWeight: [],
        img: [],
        size: [],
        color: [],
        inventoryNum: [],
        mappingEncoding: [],
        refreshTable: true,
        loading: true,
        isExpandAll: false,
        src: 'https://cube.elemecdn.com/6/94/4d3ea53c084bad6931a56d5158a48jpeg.jpeg',
        treeData: [
        ],
        defaultProps: {
          children: 'children',
          label: 'label'
        }
      };
    },
    created() {
      this.getList()
    },
    methods: {
      getList() {
        const urlParams = new URLSearchParams(window.location.search);
        const id = urlParams.get('id');
        getInfoById(id).then(response => {
            this.data = response.data
            this.color = response.data.color.split(",");
            this.img = response.data.img.split(",");
            // this.size = response.data.size.split(",");
            // this.gramWeight = response.data.gramWeight.split(",");
            // this.inventoryNum = response.data.type.split(",");
            // this.mappingEncoding = response.data.mappingEncoding.split(",");
            getDetail(id,this.color[0]).then(response => {
                this.size = response.data.size.split(",");
                this.gramWeight = response.data.gramWeight.split(",");
                this.inventoryNum = response.data.type.split(",");
                this.mappingEncoding = response.data.mappingEncoding.split(",");
            })
        })
        this.loading = true
        this.treeData = this.handleTree(this.treeData, "menuId")
        this.loading = false
      },
      getDetail(size) {
        const urlParams = new URLSearchParams(window.location.search);
        const skuCode = urlParams.get('id');
        getDetail(skuCode,size).then(response => {
            this.size = response.data.size.split(",");
            this.gramWeight = response.data.gramWeight.split(",");
            this.inventoryNum = response.data.type.split(",");
            this.mappingEncoding = response.data.mappingEncoding.split(",");
        })

      },
      handleRowClick(row, column, event) {
        this.selectedRow = row;
        alert(row.menuName)
      }
    }
  };
</script>

<style>

</style>
