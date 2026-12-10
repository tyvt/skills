# 租赁备案弹窗后续事项
2026-12-10 `D:/repository/苏州市区租赁一件事H5` 租赁备案弹窗可见性修复后仍有待跟进事项。

## 滚动穿透
- 用户于 2026-12-10 报告身份选择弹窗打开时背景页面仍会滚动，并要求全局修复滚动穿透。

## 备案接口问题
- 用户于 2026-12-10 询问弹窗确认时是否应调用 `/leaseContract/c/mine`、它是否是新接口，以及租客/房东行为是否应不同。
- 调查已开始；2026-12-10 对 `D:/repository/苏州市区租赁一件事H5/tailwind.config.js` 的 grep 触发 ORCHESTRATION_REQUIRED，必须改用 `orchestrate {op:"full", request:"在全仓/大目录内检索该模式并返回命中文件与行号"}`，由 `op:full` 真实执行 pwsh Select-String/rg 并返回命中文件与行号。

<!-- MEMORY_FIELDS
{
  "category": "task",
  "name": "lease_modal_followup",
  "source_extraction_id": "0faed85bb7f44aba98f5b9fc1994b5eb",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->