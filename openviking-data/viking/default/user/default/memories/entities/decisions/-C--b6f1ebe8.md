---
decision_id: -C--b6f1ebe8
source_repo: 苏住房防汛C端
commit_sha: b6f1ebe845a47fdbee3fa7df4241e50b306fe867
created: 2026-12-07
dedup_key: beb974694b89b9a7
---

# fix(monthly-report): 统计详情表格固定表头与首列



表格容器改为 overflow:auto 固定高度，表头 sticky top、首列 sticky left，交叉角 z-index 提升并加不透明背景防穿透。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->