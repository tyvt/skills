# 租赁备案弹窗后续事项
2026-12-10 `D:/repository/苏州市区租赁一件事H5` 租赁备案弹窗可见性修复后仍有待跟进事项。

## 滚动穿透
- 用户于 2026-12-10 报告身份选择弹窗打开时背景页面仍会滚动，并要求全局修复滚动穿透。

## 备案接口问题
- 用户于 2026-12-10 询问弹窗确认时是否应调用 `/leaseContract/c/mine`、它是否是新接口，以及租客/房东行为是否应不同。
- 调查已开始；2026-12-10 对 `D:/repository/苏州市区租赁一件事H5/tailwind.config.js` 的 grep 触发 ORCHESTRATION_REQUIRED，必须改用 `orchestrate {op:"full", request:"在全仓/大目录内检索该模式并返回命中文件与行号"}`，由 `op:full` 真实执行 pwsh Select-String/rg 并返回命中文件与行号。

## 申请类型与日期字段处理（2026-12-11 排查）
- `src/stores/identity.js`：`applicantType` 初始为空字符串，注释标注 1 出租人/2 承租人，经 `setApplicantType(v)` 赋值；`src/pages/leaseContract/index.vue` 的 `confirmRole()` 在选身份时调用该 setter。
- `src/pages/leaseContract/index.vue`：`applicantLabel(type)` 把 `'2'` 显示为「我是承租方」、其余为「我是出租方」；`openItem` 按 `applicantType === '2'` 跳 `detailTenantry`、否则 `detailLeaser`；`formatApplyMeta(item)` 用 `new Date(d)` 解析 `applyDate` 后按 `YYYY-MM-DD` 输出。
- 列表来自 `mine()`（`src/api/leaseContract.js` 第 14 行，路径 `/leaseContract/c/mine`，入参 `pageNum`/`pageSize`），`fetchMineList` 更新 `dataList`/`counts`；`vite.config.js` 仅有 uni 插件与 tailwindcss/autoprefixer，无 mock/代理配置，项目未找到 mock 目录。


<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "lease_modal_followup",
  "source_extraction_id": "3a3b3e166a8e4ee59718ee5aca4a42be",
  "peer_id": "D--repository----------H5",
  "version": 5,
  "memory_type": "entities"
}
-->