import request from '@/utils/request'

export function deletePayFeeRule(data) {
  return request({
    url: '/payFeeRule.deletePayFeeRule',
    method: 'post',
    data
  })
}