import request from '@/utils/request'
import { parseStrEmpty } from "@/utils/ruoyi";
// 查询银河列表
export function list(query) {
  return request({
    url: '/galactic/productDetail/list',
    method: 'get',
    params: query
  })
}
