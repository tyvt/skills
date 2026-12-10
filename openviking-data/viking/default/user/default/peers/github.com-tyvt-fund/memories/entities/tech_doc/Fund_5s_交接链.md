# Fund 5s 交接链
本实体记录 fund 5s 交易链的交接文档、成本上限停止点、调度以及待收尾事项。

## 链状态
- chain_id=fund-realtime-5s-trading；命名的 `##` 章节：§4=未完成，§5=关键决策/链元数据，§9=新会话的第一步；hop7 有 2 个未完成的 §4 项且 hop=7<10，因此继续。
- 已批准计划通过了 3 次审查（88/100），仅覆盖 60s→5s 以及交易时段门控；用户确认了两个灰区决策；两次后续计划提交/PASS 审查和人工确认已经落地，不应重复。
- 在 hop6，产物重新生成和 grep 验证已完成；动态验证、确认后的 commit/push、产物清理和 job 清理仍未完成；没有残留 job，也没有代码提交。
- AGENTS.md P0 要求后续调度提示省略 maxHops 和 "last hop"；build-gate 警告不适用，因为这些 hop 未改动代码，且这个 Python 仓库没有 `npm run build`。

## Hop 日志
- hop2 达到 153k>150k，通过包含 9 节的 `HANDOFF-CHAIN-fund-realtime-5s-trading-hop2-20261204-1400.md` 交接；`session-594898d2…` 在 14:00:53 是一次性的并在 30s 内启动；验证尚未通过，且没有 commit/push。
- hop3 保留计划和基线测试，修复了重新生成的根因，达到 150k，写入 `D:/plan/fund/HANDOFF-CHAIN-fund-realtime-5s-trading-hop4-20261204-1408.md`，在 14:09:08 调度了 `schedule-71b5c603…`，确认没有遗留 job，并因 §4 仍未完成而继续到 hop4。
- hop3 的有序工作包括新计划，以及在格式化 `fields[30]` 之前的 todo_write/plan_review/人工确认/sha256 回填、重新生成、带用户确认的动态 5s 采样/截图、使用 `GIT_EDITOR=true` 的 commit/push、产物清理和收尾。
- hop6 达到 155k>150k，在没有终止/汇报的情况下交接给 hop7，记录了 `D:\plan\fund\HANDOFF-CHAIN-fund-realtime-5s-trading-hop7-20261204-1419.md`，对应 `schedule-6d3d30ee-…` 于 14:20:14，target=new_once。
- hop7 使用浏览器会话 `fund5s-e818a43c00ed`，捕获动态证据截图，在 §4 非空的情况下再次达到 150k，写入 `D:/plan/fund/HANDOFF-CHAIN-fund-realtime-5s-trading-hop8-20261204-1426.md`，为 14:27:08 调度了 `schedule-385d7279…`，为 hop8 保持 browser job 存活，并跳过 `ask_user_question` 以避免中途挂起。
- hop8 将 hop7 的截图用于验证门禁（存在 + 内联证据 + 采样说明）；用户确认验证通过；`git commit` 创建了本地 `2072715`（2 files, +163/-5），但 `git push origin master` 在 github.com:443 失败两次（Connection reset / 21s connect timeout; curl 8s HTTP=000; no proxy）；远端停留在 `cb720fa7bf63`，commit `2072715` 仍在本地；在 160k 时，它使用 `D:/plan/fund/HANDOFF-CHAIN-fund-realtime-5s-trading-hop9-20261204-1435.md` 交接给 hop9，hop10 安排在 14:36:06；截图/产物保留到推送成功为止，且没有遗留 background job。

## 下一步
- hop9/hop10 必须在 github.com:443 恢复后重试将本地 commit `2072715` 推送到 origin/master，并验证远端 head 从 `cb720fa7bf63` 变为 `2072715`。
- 推送成功后，清理过程产物（在此之前保留），确认没有残留 job；不涉及 Zentao 链接或回写。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "fund_5s_handoffs",
  "source_extraction_id": "a5c9590d7d7d4d0dbf4c8b96d6c5ce8e",
  "peer_id": "github.com-tyvt-fund",
  "version": 3,
  "memory_type": "entities"
}
-->