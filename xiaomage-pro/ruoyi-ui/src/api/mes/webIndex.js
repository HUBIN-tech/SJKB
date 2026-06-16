import request from '@/utils/request'
// 查询货盘记录详细
export function getIndex(type) {
    return request({
      url: '/mes/pallet/getIndex',
      method: 'get',
      params:{
        type:type
      }
    })
}

export function getInfoById(id) {
    return request({
      url: '/mes/pallet/getInfoById',
      method: 'get',
      params:{
        id:id
      }
    })
}

export function getDetail(skuCode,size) {
    return request({
      url: '/mes/pallet/getDetail',
      method: 'get',
      params:{
        skuCode:skuCode,
        size:size
      }
    })
}
