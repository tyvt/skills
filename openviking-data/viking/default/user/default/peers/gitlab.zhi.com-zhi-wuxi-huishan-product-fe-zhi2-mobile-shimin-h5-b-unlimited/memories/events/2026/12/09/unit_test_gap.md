# Summary
On 2026-12-09, the review identified a P1 gap that verification mainly covered UI/e2e and build without unit cases for ticketAuth whitelist rejection, one-time consumption, signOut failure clearing, and onShow race conditions; the suggestion was to add those unit cases.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...3. [P1] 验证主要覆盖 UI/e2e 与构建，未声明 ticketAuth 白名单、一次性消费、signOut 失败和 onShow 竞态的单元用例。

### 修改建议（suggestions）
1. 细化回跳校验：限制 http(s)、精确 host 或明确子域边界，拒绝异常 URL。
2. e2e 每次退出后重新建立回跳标记，分别验证首页、工作台、统计概览、组织架构。
3. 补充 unit 覆盖白名单拒绝、一次性消费、signOut 失败清态和 onShow 竞态。...

<!-- MEMORY_FIELDS
{
  "event_name": "unit_test_gap",
  "goal": "Record unit test gap",
  "summary": "On 2026-12-09, the review identified a P1 gap that verification mainly covered UI/e2e and build without unit cases for ticketAuth whitelist rejection, one-time consumption, signOut failure clearing, and onShow race conditions; the suggestion was to add those unit cases.",
  "ranges": "8-9",
  "source_extraction_id": "4e92a0369db24619b658fb07201039ce",
  "version": 1,
  "memory_type": "events"
}
-->