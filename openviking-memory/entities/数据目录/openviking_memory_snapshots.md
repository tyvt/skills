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

<!-- MEMORY_FIELDS
{
  "category": "数据目录",
  "name": "openviking_memory_snapshots",
  "source_extraction_id": "0c611c0031524ac09cd6e187f7e25a27",
  "version": 1,
  "memory_type": "entities"
}
-->