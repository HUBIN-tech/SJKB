import request from '@/utils/request'

// 查询Temu卖家中心列表
export function list(query) {
  return request({
    url: '/temu/temuOrder/skuCodeList',
    method: 'get',
    params: query
  })
}


// 抓取Temu数据
export function addTemuList(ids) {
  return request({
    url: '/monitor/temu/addTemuList',
    method: 'get',
    params:{
      ids:ids
    }
  })
}

// 修改单元格
export function updateScope(id,cost) {
  return request({
    url: '/temu/temuOrder/updateScope',
    method: 'post',
    params:{
      id:id,
      cost:cost
    }
  })
}

// 修改单元格
export function updateskuCodeNum(extCode,originalSpecName,productSkuId) {
  return request({
    url: '/temu/temuOrder/updateskuCodeNum',
    method: 'post',
    params:{
      extCode:extCode,
      originalSpecName:originalSpecName,
      num:productSkuId
    }
  })
}

// 抓取日利润报表
export function getTemuSaleDay(ids) {
  return request({
    url: '/monitor/temuUs/getTemuSaleDay',
    method: 'get',
    params:{
      ids:ids
    }
  })
}

// 查询货号库存详细
export function getCode(id) {
  return request({
    url: '/temu/temuOrder/' + id,
    method: 'get'
  })
}

// 新增货号库存
export function addCode(data) {
  return request({
    url: '/temu/temuOrder',
    method: 'post',
    data: data
  })
}

// 修改货号库存
export function updateCode(data) {
  return request({
    url: '/temu/temuOrder',
    method: 'put',
    data: data
  })
}

// 删除货号库存
export function delCode(id) {
  return request({
    url: '/temu/temuOrder/' + id,
    method: 'delete'
  })
}
