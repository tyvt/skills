---
decision_id: -/zhi2-web-admin-e2d7219d-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: e2d7219dd708c00ef2a763c2b8318404afe161ae
created: 2026-11-09
dedup_key: bug_fix:72e7b27bd93418ac
memory_type: bug_fix
---

# fix(portal): 从业人员/机构详情-交易记录骨架屏不再一直转



- 交易记录请求挂起（后端不可达/无响应）时骨架屏最多展示 3s 即揭开显示暂无数据，真实数据返回后补填
- 所有早退分支（切到信用记录/分支机构、取不到归属 ID）统一复位 transactionLoading，避免残留 loading 常驻
- 人员详情 personnelId 常为占位 0，归属 ID 优先取有效值，否则退化为 personnelRecordId（真实记录主键）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->