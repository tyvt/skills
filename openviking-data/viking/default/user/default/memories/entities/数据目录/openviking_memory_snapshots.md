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
- 2026-12-10: snapshot commit 9c6021215 (7175 md, 10.99 MB, hop34-cand0) and a311c46ba (7172 md, hop33-winpath-cand0); safe-mirror commits fa0c4a98e (openviking-data hop33) and 5e71f5373 (hop31 partial sync).
- 2026-12-11: 4 个本地手动快照提交尚未推送（ahead=4 behind=0，upstream=origin/main）：fb18745db（mnemon-documents 快照 11 files）、58cc643d1（memory-migration-archive 快照 4360 files）、3cfb895f6（openviking-memory 快照 7311 md）、7186efdf5（openviking-data 全量快照 65570 files）。

## 提交边界
- data/_system/、locks、pending/、state/ 未提交。
- git ls-files 报告 35244 个文件，约 87% 为 DB 或记忆快照。
- openviking-memory/data 持续通过 git 同步。

<!-- MEMORY_FIELDS
{
  "category": "数据目录",
  "name": "openviking_memory_snapshots",
  "source_extraction_id": "d58595ccefcd450f8c5507e4062e7243",
  "version": 3,
  "memory_type": "entities"
}
-->