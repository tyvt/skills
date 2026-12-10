# 摘要
On 2026-12-10, prechecks for the rescan established that the active directory was default, the session ID was session-f4374313-ace3-4749-9cce-22cc521598f9, and the backup locations were skills/openviking-memory and openviking-data; the assistant also stated that peers are subtrees under that space.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: [dir] default
**user [peer=github.com-tyvt-skills]**: <memory uri="viking://user/default/memories/entities/数据目录/openviking_memory_snapshots.md" type="entities" score="0.85" detail="abstract">
---
audit_status: valid
last_checked: 2026-11-28T16:16:26+08:00
verdict_note: skills 下 openviking-memory/ 与 openviking-data/ 目录均存在，与记忆主体一致（具体备份哈希未逐一核验）。
---
# OpenViking 记忆快照
openviking-memory/ 与 openviking-data/ 是 D:\repository\skills 中用于记忆快照和质量数据备份的目录。

## 备份记录
- 初始备份为 1a4a1b9。
- 2026-11-07 完整备份为 4cdcd7bf（213MB/20154）。
- 2026-11-09 备份 dc290366（21050/214MB）和 605e1435 已推送到 origin/main。
- sessions/ 有 505 个目录。

## 提交边界
- data/_system/、locks、pending/、state/ 未提交。
- git ls-files 报告 35244 个文件，约 87% 为 DB 或记忆快照。
- openviking-memory/data 持续通过 git 同步。
</memory>
<memory uri="viking://user/default/memories/entities/程序/snapshot_openviking_memory.md" type="entities" score="0.85" detail="abstract">
---
audit_status: valid
last_checked: 2026-11-26T19:16:30+08:00
verdict_note: 存在 snapshot-openviking-memory.mjs 与 data.mjs，README 确认每天03-00 --commit --push 快照到 openviking-memory；正文脚本名写成 data.mjs 属笔误但工具链属实。
---
# snapshot_openviking_memory
OpenViking 记忆快照脚本，在全部导入完成后执行并提交推送到本地仓库。

## 描述
- 脚本路径为 `D:\repository\skills\scripts\snapshot-openviking-data.mjs`。
- 全链路导入完成后运行，带 `--commit --push` 参数
- 输出目标为 `D:\repository\skills\openviking-memory`

## 关系
- 属于 OpenViking 记忆导入工具链的收尾环节，在 import-local-sources.mjs / import-to-ov.mjs 之后执行
- 被 Windows 计划任务 OpenViking-Memory-Snapshot 每天 03:00 调用（顺序②，与 snapshot-openviking-data.mjs 并列）
</memory>
<memory uri="viking://user/default/memories/entities/程序/snapshot_openviking_data.md" type="entities" score="0.85" detail="overview">
# snapshot_openviking_data
  ## 描述
  ## 推送与容错
  ## 关系

---
audit_status: valid
last_checked: 2026-11-28T07:15:36+08:00
verdict_note: OpenViking 仓命中，run-openviking-snapshots.ps1/snapshot-openviking-memory.mjs/bySection.vectordb.files 在 skills 仓存在；快照脚本描述属实。
---
OpenViking 全量质量 data 快照脚本，由 Windows 计划任务每日 03:00 调用，生成 vectordb 等质量数据镜像。
</memory>
<memory uri="viking://user/default/peers/deepseek-harness-default-workspace/memories/preferences/deepseek-harness-default-workspace/openviking备份范围偏好.md" type="preferences" score="0.82" detail="abstract">
- 要求所有影响记忆质量的数据都备份到 Git，包括 sessions 与 vectordb，不能只备份 memories/ 与 peers/*/memories/。
- 原始导出文件（cursor/workbuddy/opencode 会话）也应纳入 Git 备份，但须放在独立顶层目录（如 memory-migration-archive/），不混入 openviking-data/ 纯镜像。
</memory>
<memory uri="viking://user/default/peers/deepseek-harness-default-workspace/memories/events/2026/11/09/记忆服务重启与快照任务安排.md" type="events" score="0.85" detail="uri" />
**assistant [peer=github.com-tyvt-skills]**: Facts so far: only `default` space exists (peers are subtrees), session id known, and backups live in `skills/openviking-memory` + `openviking-data`. Checking peer count, plan template, and script paths before drafting the plan.


<!-- MEMORY_FIELDS
{
  "event_name": "rescan_precheck_facts",
  "goal": "Confirm sync prechecks",
  "summary": "On 2026-12-10, prechecks for the rescan established that the active directory was default, the session ID was session-f4374313-ace3-4749-9cce-22cc521598f9, and the backup locations were skills/openviking-memory and openviking-data; the assistant also stated that peers are subtrees under that space.",
  "ranges": "108-129",
  "source_extraction_id": "b3ca3c63ea074be2b48906e0e6eb9fd6",
  "version": 1,
  "memory_type": "events"
}
-->