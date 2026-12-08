# Summary
On 2026-12-07, comment 106206 on the story stated that filtering for the community announcement list was implemented but hidden in the frontend, while approval-triggered C-end pushes to Personal Center messages and Community Announcements, announcement-list pushes, system-message pushes, and business redirects remained unimplemented; the budget maintenance-fund redirect was pending product decision because the corresponding statistics feature was still in development.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: | c |
|---|
| <p><span>本分功能已实现（筛选已实现，前端隐藏了）  未实现功能如下</span></p><p>1、后台管理端公示单审核通过后触发向C端推送的请求；发送的位置：个人中心-消息、小区公告</p><p>2、后台管理端公示单审核通过后，推送公告至列表、推送对应业务的系统消息至消息列表，具体业务跳转见第3点描述</p><p><span>① 公示公告-小区公告列表</span></p><p><spa... [chars 0..200; next cell_char_offset=200] |
| 转对应的表决结果统计页面【业主表决-已结束的表决列表-结果统计页面】</p><p></p><p><span>待确定（需求提的不能实现 待产品确定实现方案）</span></p><p>② 预算维修资金使用公告：跳转对应的预算统计页面，该功能正在开发中，对应需求（<a target="_blank" href="http://zentao-biz.zhi.com/index.php?m=story&a... [chars 0..200; next cell_char_offset=200] |
| nk" href="http://zentao-biz.zhi.com/index.php?m=story&amp;f=view&amp;storyID=1402%EF%BC%89" rel="noreferrer noopener">http://zentao-biz.zhi.com/index.php?m=story&amp;f=view&amp;storyID=1402）</a>  </p> |
|  |
|  |
(5 rows, 2ms)

<!-- MEMORY_FIELDS
{
  "event_name": "notice_push_status",
  "goal": "Capture implementation status",
  "summary": "On 2026-12-07, comment 106206 on the story stated that filtering for the community announcement list was implemented but hidden in the frontend, while approval-triggered C-end pushes to Personal Center messages and Community Announcements, announcement-list pushes, system-message pushes, and business redirects remained unimplemented; the budget maintenance-fund redirect was pending product decision because the corresponding statistics feature was still in development.",
  "ranges": "99-102",
  "source_extraction_id": "11cd4bcc1a5b4e1d8e8095d6a11e8fba",
  "version": 1,
  "memory_type": "events"
}
-->