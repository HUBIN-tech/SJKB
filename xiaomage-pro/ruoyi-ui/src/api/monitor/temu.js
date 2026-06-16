import request from '@/utils/request'

// 查询Temu卖家中心列表
export function list(query) {
  return request({
    url: '/monitor/temu/list',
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
// 抓取月利润报表
export function getTemuSaleMonth(ids,beginTime,endTime) {
  return request({
    url: '/monitor/temuUs/getTemuSaleMonth',
    method: 'get',
    params:{
      ids:ids,
      beginTime:beginTime,
      endTime:endTime
    }
  })
}
// 抓取半托销量分析
export function getTemuAnalysis(ids,beginTime,endTime) {
  return request({
    url: '/temu/analysis/getTemuAnalysis',
    method: 'get',
    params:{
      ids:ids
    }
  })
}

// 上新生命周期
export function getTemuSaleDay(ids,beginTime,endTime) {
  return request({
    url: '/monitor/temu/searchForSemiSupplier',
    method: 'get',
    params:{
      ids:ids,
      beginTime:beginTime,
      endTime:endTime
    }
  })
}

// 添加缓存信息
export function addGalacticVal(ids,galacticVal) {
  return request({
    url: '/galactic/productDetail/addVal',
    method: 'get',
    params:{
      ids:ids,
      galacticVal:galacticVal
    }
  })
}
//抓取已发布SPU
export function addTemuTraffic(ids) {
  return request({
    url: '/temu/traffic/addTemuTraffic',
    method: 'get',
    params:{
      ids:ids
    }
  })
}

//广告数据
export function getTemuAdvert(ids,beginTime,endTime) {
  return request({
    url: '/monitor/temu/getTemuAdvert',
    method: 'get',
    params:{
      ids:ids,
      beginTime:beginTime,
      endTime:endTime
    }
  })
}

//抓取合作仓履约
export function addTemuWorkHouse(ids,beginTime,endTime) {
  return request({
    url: '/temu/batchOrder/addTemuWorkHouse',
    method: 'get',
    params:{
      ids:ids,
      beginTime:beginTime,
      endTime:endTime
    }
  })
}

//产品信息
export function getproductDetail(ids) {
  return request({
    url: '/galactic/productDetail/getproductDetail',
    method: 'get',
    params:{
      ids:ids
    }
  })
}
