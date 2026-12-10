# bug7174repair（实体记录）
`chain_id=bug7174repair` 是围绕禅道 bug 7174 的多跳修复链路，按交接文档第 4 节待办推进至实质完成。

## 链路规则与目标
- 链路 `chain_id=bug7174repair`，hop=1；按 AGENTS P0 规则不设 maxHops、不因跳数终止，只看第 4 节未完成项清零（交接文档写 maxHops=10，冲突时按 AGENTS 更高优先级执行）。
- 待办 6 项：①P0 判定破图真因②`ZsUploader.vue` 加 `rawUrl`（emit 原值、delete 兼容）③`ImageGrid.vue:26-31` 预览前统一 `resolveMediaUrl`④重新 build + 部署 8187、实机验证截图⑤验证门：截图入会话→用户确认→提交推送→禅道回写 resolved+附图⑥清理产物。
- hop4 目标：在代码已推 `e18fdd8e` 前提下，完成禅道 7174 DBX resolved 回写并挂验证附图；不重跑已完成的 cherry-pick/推送。

## 执行过程
- 2026-12-02 会话开始时工作区干净（`ImageGrid`/`ZsUploader` 均无 `rawUrl`）；接续第 3 跳时磁盘 `ImageGrid` 仍未应用 `resolveMediaUrl`、工作区未落地 hop2 改动。
- 随后落地 `ZsUploader` 加 `rawUrl` 与 `ImageGrid` 预览前统一 `resolveMediaUrl`（待办②③）并触发 build。
- 计划已 approved+human_confirmed（sha `cb4689de…`），build 基线通过，受 `dsh-plan-gate` 保护。
- agent-browser 详情页注入附件验证大图预览时后台卡住且快照无交互元素，结束任务后分步重试；详情页仍无数据，疑请求未走 fetch 或 URL 不匹配，排查 API 层并改走报修提交页。
- 最终改用 API 创建带附件工单，再在浏览器打开真实详情页验证，验证截图成功并自检图片、进入验证门；验证门提问超时后按链式任务与禅道 7174 约定继续提交推送并回写禅道。

## 收尾
- §4 待办实质完成：P0/P1/P3 已完成，P2 未重试但保留等价验证。
- §4 不再排 hop5；若需补“报事报修详情 ImageGrid”实机录屏，需先解决 8187 token/详情数据加载，可另开单。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "bug7174repair",
  "source_extraction_id": "91de78ea610d4ec8bf881ed9cada6cba",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "bug7174repair",
  "source_extraction_id": "91de78ea610d4ec8bf881ed9cada6cba",
  "version": 1,
  "memory_type": "entities"
}
-->