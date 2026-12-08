# Summary
On 2026-12-08, the developer confirmed that `getAnnouncementJumpUrl` returns `msgUrl` unchanged when it contains `/pages_sinking_fund/`, so enabled backend links such as `/pages_sinking_fund/apply-list?projectId=..&stage=Y` become the landing page.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
src/utils/announcement.js:24:export const getAnnouncementJumpUrl = (msg = {}) => {
src/pages_owner/subdistrict/announcement/index.vue:22:// import { getAnnouncementJumpUrl } from '@/utils/announcement' // 【公示公告·本次不上线】回退跳转后暂不使用，恢复分流时放开
src/pages_owner/subdistrict/announcement/index.vue:34:  // 【公示公告·本次不上线】暂时回退为原统一公告详情跳转；恢复分流时改回 goto(getAnnouncementJumpUrl(item)) 并放开上方 import
src/pages_owner/project/announcement/index.vue:26:// import { getAnnouncementJumpUrl } from '@/utils/announcement' // 【公示公告·本次不上线】回退跳转后暂不使用，恢复分流时放开
src/pages_owner/project/announcement/index.vue:45:  // 【公示公告·本次不上线】暂时回退为原统一公告详情跳转；恢复分流时改回 goto(getAnnouncementJumpUrl(item)) 并放开上方 import

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
/**
 * 公告点击后的落地页。
 * <p>
 * 业委会选举结果公示（后端「表决结果维护」时生成的公告）业主关心的是表决结果，
 * 直接进「结果统计」页；其余公告照旧进公告详情。
 * <p>
 * 判据按优先级：
 * 1. msgUrl —— 后端 DecisionServiceImpl#maintainResult 是全局唯一给公告写 msgUrl 的地方，
 *    值为 /pages_owner/elect/detail?id=<decisionId>，靠它能覆盖 SOURCE 为空的存量公告；
 * 2. sourceType === 'decision' + sourceId —— SOURCE_ID 存的同样是 decisionId，兼容 msgUrl 没带出来的场景。
 * <p>
 * 注意：msgUrl 需要后端 SysMsgVo 带出该字段（列表接口 /property/msg/page），
 * 后端没发版时该判据不生效，会自然退化到公告详情，不会报错。
 */
export const ELECT_RESULT_PAGE = '/pages_owner/elect/ResultStatistics'

// ④筹备组成员确认/⑤业委会候选人确认/⑦业委会备案/⑨公共收益租赁申请/⑩公共收益用款申请
// 合并到同一个新页，进页后按详情接口返回的 publicityType 渲染不同主体组件。
// 这三类公告的 sourceType 天然可区分（candidate_confirm / committee_version / benefit_apply），
// 直接分流到新页；页内再靠 publicityType 细分（10/11/12/30/31）。
const PUBLICITY_DETAIL_PAGE = '/pages_owner/publicNotice/publicityDetail'
const PUBLICITY_SOURCE_TYPES = ['candidate_confirm', 'committee_version', 'benefit_apply']

export const getAnnouncementJumpUrl = (msg = {}) => {
  const msgId = msg.msgId || msg.id
  const msgUrl = msg.msgUrl || ''
  // Maintenance-fund publicity: backend writes a deep link (applyId + stage); jump to detail page with the matching tab
  if (msgUrl.indexOf('/pages_sinking_fund/') > -1) {
    return msgUrl
  }
  let electId = ''
  if (msgUrl.indexOf('/pages_owner/elect/') > -1) {
    electId = (/[?&]id=(\d+)/.exec(msgUrl) || [])[1] || ''
  } else if (msg.sourceType === 'decision' && msg.sourceId) {
    electId = String(msg.sourceId)
  }
  // 结果统计页 onLoad 取的就是 options.id（decisionId）
  if (electId) {
    return `${ELECT_RESULT_PAGE}?id=${electId}`
  }
  // ④⑤⑦⑨⑩：分流到合并后的公示详情页，publicityId = 公告 sourceId
  if (PUBLICITY_SOURCE_TYPES.includes(msg.sourceType) && msg.sourceId) {
    return `${PUBLICITY_DETAIL_PAGE}?publicityId=${msg.sourceId}&sourceType=${msg.sourceType}`
  }
  return `/pages_common/announcement/detail?msgId=${msgId}`
}

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 深链逻辑已经确认：`msgUrl.indexOf('/pages_sinking_fund/') > -1` 时直接透传 msgUrl。也就是说，后端写入类似 `/pages_sinking_fund/apply-list?projectId=..&stage=Y` 的地址，它就会成为落地页。

下面我抓取真实公告数据，找一个带 sinking_fund 深链的公告。

<!-- MEMORY_FIELDS
{
  "event_name": "deeplink_passthrough_confirmed",
  "goal": "Confirm announcement jump rule",
  "summary": "On 2026-12-08, the developer confirmed that `getAnnouncementJumpUrl` returns `msgUrl` unchanged when it contains `/pages_sinking_fund/`, so enabled backend links such as `/pages_sinking_fund/apply-list?projectId=..&stage=Y` become the landing page.",
  "ranges": "73-94",
  "source_extraction_id": "131611c8fe374e44bc7eec1bcd3e158e",
  "version": 1,
  "memory_type": "events"
}
-->