import request from '@/utils/request'

// 查询【请填写功能名称】列表
export function listOrder(query) {
  return request({
    url: '/mes/workOrder/list',
    method: 'get',
    params: query
  })
}

// 查询【请填写功能名称】详细
export function getOrder(id) {
  return request({
    url: '/mes/workOrder/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addOrder(data) {
  return request({
    url: '/mes/workOrder',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateOrder(data) {
  return request({
    url: '/mes/workOrder',
    method: 'put',
    data: data
  })
}

// 删除【请填写功能名称】
export function handleAddAll() {
  return request({
    url: '/mes/workOrder/getMesWorkOrder',
    method: 'get'
  })
}

// 删除【请填写功能名称】
export function delOrder(id) {
  return request({
    url: '/mes/workOrder/' + id,
    method: 'delete'
  })
}

// 修改单元格
export function updateScope(id,problem) {
  return request({
    url: '/mes/workOrder/updateScope',
    method: 'post',
    params:{
      id:id,
      problem:problem
    }
  })
}
