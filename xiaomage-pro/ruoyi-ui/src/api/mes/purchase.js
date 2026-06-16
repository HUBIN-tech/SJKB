import request from '@/utils/request'
import { parseStrEmpty } from "@/utils/ruoyi";
// 查询Temu上新生命周期列表
export function list(query) {
  return request({
    url: '/mes/purchase/list',
    method: 'get',
    params: query
  })
}

// 查询用户详细
export function getPurchase(id) {
  return request({
    url: '/mes/purchase/' + parseStrEmpty(id),
    method: 'get'
  })
}

export function updateSupplierName(supplierName) {
  return request({
      url: '/mes/purchase/updateSupplierName',
      method: 'post',
      params:{
        supplierName:supplierName
      }
    })
}

// 新增采购
export function addPurchase(data) {
  return request({
    url: '/mes/purchase',
    method: 'post',
    data: data
  })
}

// 修改采购
export function updatePurchase(data) {
  return request({
    url: '/mes/purchase',
    method: 'put',
    data: data
  })
}
// 删除用户
export function delUser(ids) {
  return request({
    url: '/mes/purchase/' + ids,
    method: 'delete'
  })
}
