# Summary
2026-12-03 用户授权按既定方案修改门户、改完直接提交推送代码并由自己验证。代理定位根因：`/sso/jump` 返回后端中转 callback 而非手持端地址，其 302 只透传 `redirect` 参数与新 ticket、丢弃顶层其他 query，旧方案把 returnUrl 拼在 callback 顶层因此被吞。修复为门户 `src/pages/systems/index.vue:66-81` 的 `openRedirect()` 将 returnUrl 拼进 `redirect` 参数的内嵌 URL；curl 实测 302 Location 含 `?returnUrl=...&ticket=...`。typecheck 与 build 均 exit 0；已提交推送门户 H5 提交 `2e7bbac`（`d28de6c..2e7bbac main -> main`），diff 仅含该改动，临时产物已清理、无后台 job。
# 2026-12-03 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: 按此方案改门户，改完直接提交推送代码，我自己验证
...
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: Now apply the fix to `openRedirect()` — parse the `redirect` param, inject returnUrl into its inner URL, write it back.
...
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: Committed and pushed: `d28de6c..2e7bbac main -> main`. Now cleanup temp artifacts and finalize todos.
...
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...## 结论

**根因**：`/sso/jump` 返回的是后端中转 callback（不是手持端地址），其 302 只透传 `redirect` 参数 + 新 ticket，丢弃顶层其他 query。旧方案把 returnUrl 拼在 callback 顶层 → 被吞 → 你看到跳转 URL 没有 returnUrl。

**修复**：门户 `src/pages/systems/index.vue:66-81` `openRedirect()` 改为把 returnUrl 拼进 `redirect` 参数的内嵌 URL。curl 实测 302 Location 已含 `?returnUrl=...&ticket=...`，透传成立。

**验证与提交**：
- typecheck exit 0、build exit 0
- 已提交推送：门户H5 `2e7bbac`（`d28de6c..2e7bbac main -> main`）
- 临时产物已清理，无残留后台 job

**待你验证**（按你说的自己验证）：等测试服重建后走真实链路——跳转 URL 带 returnUrl、退出整页回跳门户 dev。...

<!-- MEMORY_FIELDS
{
  "event_name": "门户回跳URL传参修复推送",
  "goal": "修复回跳URL传参",
  "summary": "2026-12-03 用户授权按既定方案修改门户、改完直接提交推送代码并由自己验证。代理定位根因：`/sso/jump` 返回后端中转 callback 而非手持端地址，其 302 只透传 `redirect` 参数与新 ticket、丢弃顶层其他 query，旧方案把 returnUrl 拼在 callback 顶层因此被吞。修复为门户 `src/pages/systems/index.vue:66-81` 的 `openRedirect()` 将 returnUrl 拼进 `redirect` 参数的内嵌 URL；curl 实测 302 Location 含 `?returnUrl=...&ticket=...`。typecheck 与 build 均 exit 0；已提交推送门户 H5 提交 `2e7bbac`（`d28de6c..2e7bbac main -> main`），diff 仅含该改动，临时产物已清理、无后台 job。",
  "ranges": "0,12,38,45-48",
  "source_extraction_id": "56ba06ea5cc240078028a02e6c187314",
  "version": 1,
  "memory_type": "events"
}
-->