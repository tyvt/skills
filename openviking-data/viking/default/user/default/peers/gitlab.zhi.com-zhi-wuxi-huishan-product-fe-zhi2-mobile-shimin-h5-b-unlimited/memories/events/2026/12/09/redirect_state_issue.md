# Summary
On 2026-12-09, the review identified a P1 risk that the one-time portal return URL would require rebuilding state after each logout, otherwise later navigation could land on the local login page; the suggestion was to re-create the marker after each logout and verify home, workbench, statistics overview, and organization structure.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...若按 endsWith 实现，可能误判 evil-zhishusz.com 等域。
2. [P1] 回跳地址一次性消费后，多导航验证需每次退出后重建状态；计划未说明，可能导致后续导航落到本地登录页。...
...
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...1. 细化回跳校验：限制 http(s)、精确 host 或明确子域边界，拒绝异常 URL。
2. e2e 每次退出后重新建立回跳标记，分别验证首页、工作台、统计概览、组织架构。
3. 补充 unit 覆盖白名单拒绝、一次性消费、signOut 失败清态和 onShow 竞态。...

<!-- MEMORY_FIELDS
{
  "event_name": "redirect_state_issue",
  "goal": "Record redirect state gap",
  "summary": "On 2026-12-09, the review identified a P1 risk that the one-time portal return URL would require rebuilding state after each logout, otherwise later navigation could land on the local login page; the suggestion was to re-create the marker after each logout and verify home, workbench, statistics overview, and organization structure.",
  "ranges": "7,9",
  "source_extraction_id": "4e92a0369db24619b658fb07201039ce",
  "version": 1,
  "memory_type": "events"
}
-->