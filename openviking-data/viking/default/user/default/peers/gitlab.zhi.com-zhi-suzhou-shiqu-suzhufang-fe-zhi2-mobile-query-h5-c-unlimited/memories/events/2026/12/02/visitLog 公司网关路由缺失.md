# visitLog 公司网关路由缺失
2026-12-02，验证 UV 时发现前端经 8167 代理到公司测试网关后，/v2.0/article/visitLog 路径返回 404，而本地 9610 直连返回 uv=0/pv=1；确认真实接口为 POST /v2.0/article/visitLog/record 与 GET /v2.0/article/visitLog/count，需让 visitLog 请求到达本地 9610 才能完成 UV 验证。
# 2026-12-02 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: 接着把 service-expand 启起来、走菜单入口完成 UV 验证
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: 关键数据出来了：

- **本地 9610**：`{"uv":"0","pv":"1"}` —— service-expand 工作正常，数据库里这条 bizId 有 1 个 PV、0 个 UV。注意这里是 uv=0，不是文档说的 uv=1，说明之前那次没真正落到这个 bizId/库。
- **公司测试网关（经 8167）**：404 —— 公司网关确实**没有** `/v2.0/article/visitLog` 路由。

这就是核心矛盾：前端代理到公司网关后，visitLog 请求打到公司网关 → 404，埋点落不进本地 service-expand。要让埋点生效并看到 UV 变化，visitLog 这路请求必须能到本地 9610。

按 G 端埋点 mixin 的实际请求路径查一下它打的是哪条路，才能决定最小的路由打通方式：
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: 看 API 层请求路径（`src/api/article/visitLog.js`）：

<!-- MEMORY_FIELDS
{
  "event_name": "visitLog 公司网关路由缺失",
  "goal": "定位埋点路由问题",
  "summary": "2026-12-02，验证 UV 时发现前端经 8167 代理到公司测试网关后，/v2.0/article/visitLog 路径返回 404，而本地 9610 直连返回 uv=0/pv=1；确认真实接口为 POST /v2.0/article/visitLog/record 与 GET /v2.0/article/visitLog/count，需让 visitLog 请求到达本地 9610 才能完成 UV 验证。",
  "ranges": "0,62-64",
  "source_extraction_id": "00e0b08ff93d4d8484c0aba67ac88880",
  "version": 1,
  "memory_type": "events"
}
-->