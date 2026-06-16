import request from '@/utils/request'

// 查询【请填写功能名称】列表
export function listRefund(query) {
  return request({
    url: '/temu/refund/list',
    method: 'get',
    params: query
  })
}

