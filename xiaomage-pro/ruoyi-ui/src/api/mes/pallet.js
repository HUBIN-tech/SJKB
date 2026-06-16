import request from '@/utils/request'

// 查询货盘记录列表
export function listPallet(query) {
  return request({
    url: '/mes/pallet/list',
    method: 'get',
    params: query
  })
}

// 查询货盘记录详细
export function getPallet(id) {
  return request({
    url: '/mes/pallet/' + id,
    method: 'get'
  })
}

// 新增货盘记录
export function addPallet(data) {
  return request({
    url: '/mes/pallet',
    method: 'post',
    data: data
  })
}

// 修改货盘记录
export function updatePallet(data) {
  return request({
    url: '/mes/pallet',
    method: 'put',
    data: data
  })
}

// 删除货盘记录
export function delPallet(id) {
  return request({
    url: '/mes/pallet/' + id,
    method: 'delete'
  })
}
