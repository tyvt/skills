# Summary
Zentao bug 7120 was reactivated with a requirement that logout leave the user on the My/profile page, show a clickable 未登录 label next to the name, and start relogin: if a portal return URL exists, redirect to the portal login page; otherwise use direct/local login. Acceptance required no logout redirect, the clickable 未登录 label, and preserved ticket/portal versus direct/local login routing; completion required real-device verification with screenshots, user confirmation, commit/push, Zentao writeback with screenshots, and artifact cleanup.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: # 退出停留我的页与未登录重登录
禅道 bug 7120 要求退出后停留【我的】页、姓名旁显示可点击「未登录」，点击后按是否有门户回跳地址分流重新登录。

## 需求与验收
- 禅道 bug 7120 重新激活：点退出后停留【我的】页，姓名旁状态变「未登录」，点击「未登录」发起重新登录跳门户登录页
- 验收①退出不跳转、停 profile 页；②姓名旁显示可点击「未登录」；③点击后跳登录页并保留 ticket 回门户 / 直接登录回本地的既有分流
- 完成判定：①②③实机验证+截图入会话+用户确认+代码提交推送+禅道回写附图+产物清零...

<!-- MEMORY_FIELDS
{
  "event_name": "logout_relogin_requirement",
  "goal": "Define relogin acceptance",
  "summary": "Zentao bug 7120 was reactivated with a requirement that logout leave the user on the My/profile page, show a clickable 未登录 label next to the name, and start relogin: if a portal return URL exists, redirect to the portal login page; otherwise use direct/local login. Acceptance required no logout redirect, the clickable 未登录 label, and preserved ticket/portal versus direct/local login routing; completion required real-device verification with screenshots, user confirmation, commit/push, Zentao writeback with screenshots, and artifact cleanup.",
  "ranges": "1-2",
  "source_extraction_id": "94f00ecd45e8403f833bb6681aa9a247",
  "version": 1,
  "memory_type": "events"
}
-->