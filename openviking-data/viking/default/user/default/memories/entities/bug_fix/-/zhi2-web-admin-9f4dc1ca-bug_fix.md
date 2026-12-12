---
decision_id: -/zhi2-web-admin-9f4dc1ca-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: 9f4dc1ca7f5941d5defb3348371364443da0c097
created: 2026-11-02
dedup_key: bug_fix:e36826ef85efc919
memory_type: bug_fix
source_issue: 5986
---

# fix(home): 首页隐藏消息通知入口，兜住未授权路由异常 (bug #5986)



产品确认首页消息功能后续再规划，先隐藏入口：
- HomeHeroBanner 增加 SHOW_MESSAGE_ENTRY 开关，默认 false 隐藏铃铛与角标
- goToMessageCenter 自行捕获 getRouterPathByFilePath 的未授权 throw，
  避免异常冒泡导致点击后页面中断/被弹回登录页

恢复功能时把 SHOW_MESSAGE_ENTRY 置 true 即可。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->