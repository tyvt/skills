# 门户回跳 returnUrl 透传修复
SSO 跳转中让 returnUrl 穿过后端中转 callback 透传到手持端的修复模式，于 2026-12-03 在门户实现。

## 根因
- `/sso/jump` 返回的是后端中转 callback，而非手持端地址。
- callback 的 302 只透传 `redirect` 参数与新 ticket，丢弃顶层其他 query。
- 旧方案把 returnUrl 拼在 callback 顶层，因此被吞，跳转 URL 缺少 returnUrl。

## 修复方式
- 位置：门户 `src/pages/systems/index.vue:66-81` 的 `openRedirect()`。
- 做法：把 returnUrl 拼进 `redirect` 参数的内嵌 URL，随 302 透传。
- 校验：curl 实测 302 Location 含 `?returnUrl=...&ticket=...`。
- 接收端 `peekUrlParam('returnUrl')` 无需改动。

## 验证与落地
- typecheck 与 build 均 exit 0。
- 2026-12-03 提交推送 `2e7bbac`（`d28de6c..2e7bbac main -> main`）。
- 待用户测试服重建后自行验证真实链路。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "portal_returnurl_passthrough",
  "source_extraction_id": "56ba06ea5cc240078028a02e6c187314",
  "version": 1,
  "memory_type": "entities"
}
-->