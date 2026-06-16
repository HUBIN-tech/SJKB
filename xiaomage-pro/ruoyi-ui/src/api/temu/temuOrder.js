import request from '@/utils/request'

// 查询Temu卖家中心列表
export function list(query) {
  return request({
    url: '/temu/temuOrder/list',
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
export function updateExtraPrice(id,extraPrice) {
  return request({
    url: '/temu/temuOrder/updateExtraPrice',
    method: 'post',
    params:{
      id:id,
      extraPrice:extraPrice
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

// 获取表头汇总
export function totalNum(query) {
  return request({
    url: '/temu/temuOrder/totalNum',
    method: 'get',
    params: query
  })
}
