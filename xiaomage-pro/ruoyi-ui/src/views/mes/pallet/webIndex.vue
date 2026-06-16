<template>
  <div class="app-container">
    <el-row :gutter="20">
      <splitpanes>
        <!--部门数据-->
        <pane size="20">
          <el-col>
            <div class="head-container">
              <el-table v-if="refreshTable" :data="treeData" row-key="menuId" :default-expand-all="isExpandAll" @row-click="handleRowClick"
                :tree-props="{children: 'children', hasChildren: 'hasChildren'}">
                <el-table-column prop="menuName" label="产品分类" :show-overflow-tooltip="true"
                  width="230"></el-table-column>
              </el-table>
            </div>
          </el-col>
        </pane>
        <!--用户数据-->
        <pane size="80">
          <el-col>
            <div class="block" id="showDiv">
              <table border="0">
                <tr>
                  <td style="width: 350px">
                    <tr><el-image style="width: 290px; height: 320px" :src="src"></el-image></tr>
                    <tr style="font-size: 20px;">T001 180G纯棉T恤成人款</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">尺码:S,M,L,XL,XLL</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">面料:180G纯棉</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">成分:棉（Cotton）：100%</tr>
                  </td>
                  <td style="width: 350px">
                    <tr><el-image style="width: 290px; height: 320px" :src="src"></el-image></tr>
                    <tr style="font-size: 20px;">T001 180G纯棉T恤成人款</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">尺码:S,M,L,XL,XLL</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">面料:180G纯棉</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">成分:棉（Cotton）：100%</tr>
                  </td>
                  <td style="width: 350px">
                    <tr><el-image style="width: 290px; height: 320px" :src="src"></el-image></tr>
                    <tr style="font-size: 20px;">T001 180G纯棉T恤成人款</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">尺码:S,M,L,XL,XLL</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">面料:180G纯棉</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">成分:棉（Cotton）：100%</tr>
                  </td>
                </tr>
                </br></br></br>
                <tr>
                  <td style="width: 350px">
                    <tr><el-image style="width: 290px; height: 320px" :src="src"></el-image></tr>
                    <tr style="font-size: 20px;">T001 180G纯棉T恤成人款</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">尺码:S,M,L,XL,XLL</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">面料:180G纯棉</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">成分:棉（Cotton）：100%</tr>
                  </td>
                  <td style="width: 350px">
                    <tr><el-image style="width: 290px; height: 320px" :src="src"></el-image></tr>
                    <tr style="font-size: 20px;">T001 180G纯棉T恤成人款</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">尺码:S,M,L,XL,XLL</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">面料:180G纯棉</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">成分:棉（Cotton）：100%</tr>
                  </td>
                  <td style="width: 350px">
                    <tr><el-image style="width: 290px; height: 320px" :src="src"></el-image></tr>
                    <tr style="font-size: 20px;">T001 180G纯棉T恤成人款</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">尺码:S,M,L,XL,XLL</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">面料:180G纯棉</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">成分:棉（Cotton）：100%</tr>
                  </td>
                </tr>
                </br></br></br>
                <tr>
                  <td style="width: 350px">
                    <tr><el-image style="width: 290px; height: 320px" :src="src"></el-image></tr>
                    <tr style="font-size: 20px;">T001 180G纯棉T恤成人款</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">尺码:S,M,L,XL,XLL</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">面料:180G纯棉</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">成分:棉（Cotton）：100%</tr>
                  </td>
                  <td style="width: 350px">
                    <tr><el-image style="width: 290px; height: 320px" :src="src"></el-image></tr>
                    <tr style="font-size: 20px;">T001 180G纯棉T恤成人款</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">尺码:S,M,L,XL,XLL</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">面料:180G纯棉</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">成分:棉（Cotton）：100%</tr>
                  </td>
                  <td style="width: 350px">
                    <tr><el-image style="width: 290px; height: 320px" :src="src"></el-image></tr>
                    <tr style="font-size: 20px;">T001 180G纯棉T恤成人款</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">尺码:S,M,L,XL,XLL</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">面料:180G纯棉</tr>
                    <tr style="opacity: 0.5;font-size: 13px;">成分:棉（Cotton）：100%</tr>
                  </td>
                </tr>
              </table>
            </div>
          </el-col>
        </pane>
      </splitpanes>
    </el-row>


  </div>
</template>

<script>
  import { getIndex } from "@/api/mes/webIndex"
  import Treeselect from "@riophae/vue-treeselect"
  import "@riophae/vue-treeselect/dist/vue-treeselect.css"
  import IconSelect from "@/components/IconSelect"
  import { Splitpanes, Pane } from "splitpanes"
  import "splitpanes/dist/splitpanes.css"
  export default {
     components: { Treeselect, Splitpanes, Pane },
    data() {
      return {
        data: [
        // {
        //   id :'1',
        //   img: 'https://cube.elemecdn.com/6/94/4d3ea53c084bad6931a56d5158a48jpeg.jpeg',
        //   factoryName:'T001 180G纯棉T恤成人款',
        //   size:'S,M,L,XL,XLL',
        //   fabricDatail:'面料:180G纯棉',
        //   component:'成分:棉（Cotton）：100%'
        // }, {
        //   id :'2',
        //   img: 'https://cube.elemecdn.com/6/94/4d3ea53c084bad6931a56d5158a48jpeg.jpeg',
        //   factoryName:'T001 180G纯棉T恤成人款',
        //   size:'S,M,L,XL,XLL',
        //   fabricDatail:'面料:180G纯棉',
        //   component:'成分:棉（Cotton）：100%'
        // }, {
        //   id :'3',
        //   img: 'https://cube.elemecdn.com/6/94/4d3ea53c084bad6931a56d5158a48jpeg.jpeg',
        //   factoryName:'T001 180G纯棉T恤成人款',
        //   size:'S,M,L,XL,XLL',
        //   fabricDatail:'面料:180G纯棉',
        //   component:'成分:棉（Cotton）：100%'
        // }, {
        //   id :'4',
        //   img: 'https://cube.elemecdn.com/6/94/4d3ea53c084bad6931a56d5158a48jpeg.jpeg',
        //   factoryName:'T001 180G纯棉T恤成人款',
        //   size:'S,M,L,XL,XLL',
        //   fabricDatail:'面料:180G纯棉',
        //   component:'成分:棉（Cotton）：100%'
        // }
        ],
        refreshTable: true,
        loading: true,
        type:null,
        isExpandAll: false,
        src: 'https://cube.elemecdn.com/6/94/4d3ea53c084bad6931a56d5158a48jpeg.jpeg',
        treeData: [
          {
            "menuId": 888,
            "menuName": "所有产品",
            "parentId": 0,
          },{
            "menuId": 1,
            "menuName": "林淼产品明细",
            "parentId": 0
          // }, {
          //   "menuId": 100,
          //   "menuName": "用户管理",
          //   "parentId": 1,
          },
          {
            "menuId": 2,
            "menuName": "祥瑞产品明细",
            "parentId": 0,
          },
          {
            "menuId": 3,
            "menuName": "顺亚产品明细",
            "parentId": 0,
          },
          {
            "menuId": 4,
            "menuName": "择远产品明细",
            "parentId": 0,
          }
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
    mounted() {
      this.getData()
    },
    methods: {
      getList() {
        this.loading = true
        this.treeData = this.handleTree(this.treeData, "menuId")
        this.loading = false
      },
      getData() {
        getIndex(this.type).then(response => {
          this.data = response.rows
          let rowHTML = '';
          const container = document.getElementById('showDiv');
          container.innerHTML =
            '<table border="0" ">'
            +'<tbody id="dynamicTbody"></tbody>'
            +'</table>';
          let index = 1;
          for (let i = 0; i < this.data.length; i++) {
            if (index == 1){
              rowHTML = rowHTML +'<tr>'
                +'<td style="width: 350px" ><a href ="/mes/webDetail?id='+this.data[i].skuCode+'" >'
                  +'<div><img src="'+this.data[i].img+' " style="width: 290px; height: 320px"/></div>'
                  +'<div style="font-size: 20px;padding-top: 2px;">'+this.data[i].factoryName+'</div>'
                  +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">货号:'+this.data[i].skuCode+'</div>'
                  +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">尺码:'+this.data[i].type+'</div>'
                  +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">颜色:'+this.data[i].color+'</div>'
                  +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">面料:'+this.data[i].fabricDatail+'</div>'
                  +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">成分:'+this.data[i].component+'</div>'
                +'</a></td>';
            }
            if (index == 2){
              rowHTML = rowHTML
                +'<td style="width: 350px"><a href ="/mes/webDetail?id='+this.data[i].skuCode+'" >'
                 +'<div><img src="'+this.data[i].img+' " style="width: 290px; height: 320px"/></div>'
                 +'<div style="font-size: 20px;padding-top: 2px;">'+this.data[i].factoryName+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">货号:'+this.data[i].skuCode+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">尺码:'+this.data[i].type+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">颜色:'+this.data[i].color+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">面料:'+this.data[i].fabricDatail+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">成分:'+this.data[i].component+'</div>'
                +'</a></td>';
            }
            if (index == 3){
              rowHTML = rowHTML
                +'<td style="width: 350px"><a href ="/mes/webDetail?id='+this.data[i].skuCode+'" >'
                 +'<div><img src="'+this.data[i].img+' " style="width: 290px; height: 320px"/></div>'
                 +'<div style="font-size: 20px;padding-top: 2px;">'+this.data[i].factoryName+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">货号:'+this.data[i].skuCode+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">尺码:'+this.data[i].type+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">颜色:'+this.data[i].color+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">面料:'+this.data[i].fabricDatail+'</div>'
                 +'<div style="opacity: 0.5;font-size: 13px;padding-top: 2px;">成分:'+this.data[i].component+'</div>'
                +'</a></td></tr></br></br></br>';
                index = 0;
            }
            index ++;
          }
          document.getElementById('dynamicTbody').innerHTML = rowHTML;
        })


      },
      handleRowClick(row, column, event) {
        this.selectedRow = row;
        this.type = row.menuName;
        if(row.menuName == "所有产品"){
          this.type = null
        }
        this.getData()
      }
    }
  };
</script>

<style>
</style>
