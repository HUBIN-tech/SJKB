import request from '@/utils/request'

// 查询Temu卖家中心列表
export function list(query) {
  return request({
    url: '/temu/temuOperRecord/list',
    method: 'get',
    params: query
  })
}
