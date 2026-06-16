import request from '@/utils/request'

// 查询【请填写功能名称】列表
export function listCost(query) {
  return request({
    url: '/temuReturnCost/list',
    method: 'get',
    params: query
  })
}

// 查询【请填写功能名称】详细
export function getCost(id) {
  return request({
    url: '/temuReturnCost/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addCost(data) {
  return request({
    url: '/temuReturnCost',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateCost(data) {
  return request({
    url: '/temuReturnCost',
    method: 'put',
    data: data
  })
}

// 删除【请填写功能名称】
export function delCost(id) {
  return request({
    url: '/temuReturnCost/' + id,
    method: 'delete'
  })
}
