# 禅道 3230 列头改名交接
禅道 3230 任务把「建筑工程施工许可证」「不动产权证书」两列表的列头由「备案状态」改为「业务状态」，状态取值不变；验收为实机截图入会话并经用户确认后提交推送、回写禅道附图。

## 目标与验收
- 用户原话目标：禅道 3230，两列表列头「备案状态」→「业务状态」，取值不变。
- 验收：实机截图入会话 + 用户确认 → 提交推送 → 回写禅道附图。

## 已完成（勿重跑）
- 禅道查询、三图分析、代码定位与改动：`LicTable.vue:76`、`StateTable.vue:78` 已改为 `label: '业务状态'`。
- eslint PASS、build PASS、nginx 已启动（8103）、UAT 凭据已解析、计划 approved+confirmed。

## 待办与链路
- 2026-12-09 03:37 新会话按 handoff 续接：hop=1/maxHops=10，第 4 节未完成项非空，继续接续。
- 待办①：agent-browser 登录 8103，对两列表做实机全页截图并在会话内呈现，经用户确认（前端验证门）。
- 待办②：提交推送并回写禅道附图；待办③：清理产物。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "tech_doc",
  "name": "zt3230_header_rename",
  "source_extraction_id": "8f96006e5f3942e1937e65eeb5c94c87",
  "version": 1,
  "memory_type": "entities"
}
-->