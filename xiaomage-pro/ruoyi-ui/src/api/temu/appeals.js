import request from '@/utils/request'

// 查询罚款信息列表
export function listAppeals(query) {
  return request({
    url: '/temu/appeals/list',
    method: 'get',
    params: query
  })
}

// 查询罚款信息详细
export function getAppeals(id) {
  return request({
    url: '/temu/appeals/' + id,
    method: 'get'
  })
}

// 新增罚款信息
export function addAppeals(data) {
  return request({
    url: '/temu/appeals',
    method: 'post',
    data: data
  })
}

// 修改罚款信息
export function updateAppeals(data) {
  return request({
    url: '/temu/appeals',
    method: 'put',
    data: data
  })
}

// 删除罚款信息
export function delAppeals(id) {
  return request({
    url: '/temu/appeals/' + id,
    method: 'delete'
  })
}
