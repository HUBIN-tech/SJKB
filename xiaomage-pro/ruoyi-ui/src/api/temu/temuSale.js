import request from '@/utils/request'

// 查询Temu上新生命周期列表
export function list(query) {
  return request({
    url: '/temu/sale/list',
    method: 'get',
    params: query
  })
}
