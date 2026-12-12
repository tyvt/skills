# skill A/B 评测重构 hop9
github.com-tyvt-skills 在 hop9 接收 hop8 交接文档，推进 rubric 补分、REPORT 定稿与扩展测试；2026-12-12 完成本地提交，推送因网络失败。

## 链路与约束
- chain_id=skill-ab-redesign；hop8 写 `D:\plan\skills\HANDOFF-CHAIN-skill-ab-redesign-hop8-20261211-1852.md`（67 行，第 9 节＝新会话第一步），本会话为 hop9，maxHops=10。
- 冲突处理：AGENTS.md 通用 P0「交接链路不设 maxHops」被本次 P0 注入 maxHops=10 覆盖；按用户「以文档为准」采用 10，hop≥10 或第 4 节清空即终止。
- 三项确认不推翻：最小 agentic harness（真连网关、tool_calls 已证可行）、先跑 5 skill pilot、仅本地提交不推送。
- 工作目录 `D:\repository\skills\skill-ab-bench\`（git 根在上一级 skills），计划 approved_sha256=6f6d9c3603cf6bddde85a0af3619d33561a5169ebe92a5872823bccdae91dd70。

## 执行结果（勿重跑）
- 全量 pilot：2026-12-11 18:14:52 dump `results\ab-v2.json` bytes=1237930、rows=360（解析须 ConvertFrom-Json -AsHashtable），harness PID 17052 于 18:15 正常退出；17:05:06 启动、约 70 分钟（网关延迟高、正常）。
- score 聚合：`pwsh score-v2.ps1 -Results results\ab-v2.json -Out results\ab-v2-score.json` 成功，scored rows=360、format_error=75、skills=5，CI 已算。
- rubric_score.py 的 3 个 bug 修复见「skill A/B rubric_score.py 修复」实体；rubric 补分见「skill A/B 评测 rubric 补分」实体；判据与黄金例见「skill A/B 判据与黄金例」实体。
- REPORT 定稿口径见「skill A/B 全量四选一结论」实体。

## 收尾与提交
- 本跳用户预确认 commit_mode=提交并推送，据此尝试推送；两次失败后 commit 仍仅本地，未继续重试；失败为 connection reset 与 443 超时 21075ms，属网络阻断非代码问题。
- 本地提交 `10fcc0a5d`（9 files changed、9977 insertions、24 deletions）。
- 收尾：清 `__pycache__`/`$env:TEMP` 日志与 marker、停残留后台、提交前窄范围核对脏文件/子模块、禁裸 git status；已清理 `.task-state/` 与 `pilot-expand.log`（确认不存在）。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "skill_ab_redesign_hop9",
  "source_extraction_id": "dce782daace04379bd7757629bb56161",
  "peer_id": "github.com-tyvt-skills",
  "version": 6,
  "memory_type": "entities"
}
-->