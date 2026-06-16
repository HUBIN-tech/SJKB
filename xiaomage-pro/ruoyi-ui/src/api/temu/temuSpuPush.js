import request from '@/utils/request'

// 查询Temu上新生命周期列表
export function list(query) {
  return request({
    url: '/temu/temuSpuPush/list',
    method: 'get',
    params: query
  })
}

// 查询Temu广告推流列表
export function advertList(query) {
  return request({
    url: '/temu/temuSpuPush/advertList',
    method: 'get',
    params: query
  })
}


// 查询Temu运营数据看板
export function oper(query) {
  return request({
    url: '/temu/temuSpuPush/oper',
    method: 'get',
    params: query
  })
}

// 查询组长
export function selectLeader(query) {
  return request({
    url: '/mes/sys/selectLeader',
    method: 'get',
    params: query
  })
}

// 查询运营
export function selectEmployee(query) {
  return request({
    url: '/mes/sys/selectEmployee',
    method: 'get',
    params: query
  })
}

// 查询运营
export function selEcharProject(query) {
  return request({
    url: '/temu/temuSpuPush/selEcharProject',
    method: 'get',
    params: query
  })
}

// 查询运营
export function selEcharGroup(query) {
  return request({
    url: '/temu/temuSpuPush/selEcharGroup',
    method: 'get',
    params: query
  })
}
