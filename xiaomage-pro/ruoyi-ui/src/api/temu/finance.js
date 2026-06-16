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
// 抓取月利润报表
export function getTemuAdvert(ids,beginTime,endTime) {
  return request({
    url: '/monitor/temuUs/getTemuAdvert',
    method: 'get',
    params:{
      ids:ids,
      beginTime:beginTime,
      endTime:endTime
    }
  })
}
// 抓取违规信息
export function getTemuViolation(ids,beginTime,endTime) {
  return request({
    url: '/monitor/temuUs/getTemuViolation',
    method: 'get',
    params:{
      ids:ids,
      beginTime:beginTime,
      endTime:endTime
    }
  })
}
// 抓取实际运费
export function getTemuTrackingNumber(ids,beginTime,endTime) {
  return request({
    url: '/monitor/temuUs/getTemuTrackingNumber',
    method: 'get',
    params:{
      ids:ids,
      beginTime:beginTime,
      endTime:endTime
    }
  })
}
// 抓取退货面单费
export function getTemuReturnTracking(ids,beginTime,endTime) {
  return request({
    url: '/monitor/temuUs/getTemuReturnTracking',
    method: 'get',
    params:{
      ids:ids,
      beginTime:beginTime,
      endTime:endTime
    }
  })
}
// 抓取售后单
export function getTemuRefund(ids) {
  return request({
    url: '/temu/refund/getTemuRefund',
    method: 'get',
    params:{
      ids:ids
    }
  })
}

