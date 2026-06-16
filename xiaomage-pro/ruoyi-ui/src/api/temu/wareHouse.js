import request from '@/utils/request'

// 查询【请填写功能名称】列表
export function listHouse(query) {
  return request({
    url: '/mes/house/list',
    method: 'get',
    params: query
  })
}

// 查询【请填写功能名称】详细
export function getHouse(id) {
  return request({
    url: '/mes/house/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addHouse(data) {
  return request({
    url: '/mes/house',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateHouse(data) {
  return request({
    url: '/mes/house',
    method: 'put',
    data: data
  })
}

// 修改【请填写功能名称】
export function outHouseNum(data) {
  return request({
    url: '/mes/house/outHouseNum',
    method: 'post',
    data: data
  })
}

export function inHouseNum(data) {
  return request({
    url: '/mes/house/inHouseNum',
    method: 'post',
    data: data
  })
}

// 删除【请填写功能名称】
export function delHouse(id) {
  return request({
    url: '/mes/house/' + id,
    method: 'delete'
  })
}
