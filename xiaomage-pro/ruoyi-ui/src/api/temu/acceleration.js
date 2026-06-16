import request from '@/utils/request'

// 查询【请填写功能名称】列表
export function listAcceleration(query) {
  return request({
    url: '/temu/traffic/list',
    method: 'get',
    params: query
  })
}

// 查询【请填写功能名称】详细
export function getAcceleration(id) {
  return request({
    url: '/temu/traffic/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addAcceleration(data) {
  return request({
    url: '/temu/traffic',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateAcceleration(data) {
  return request({
    url: '/temu/traffic',
    method: 'put',
    data: data
  })
}

// 删除【请填写功能名称】
export function delAcceleration(id) {
  return request({
    url: '/temu/traffic/' + id,
    method: 'delete'
  })
}

//一键加速
export function oneKeyAddSpeed(query) {
  return request({
    url: '/temu/traffic/oneKeyAddSpeed',
    method: 'get',
    params: query
  })
}
