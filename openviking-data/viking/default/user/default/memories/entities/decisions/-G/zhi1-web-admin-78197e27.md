# 记录 fix(MaintainResultDialog): ensure percentage calculations handle zero values correctly（记录）

---
decision_id: -G/zhi1-web-admin-78197e27
source_repo: 太仓G/zhi1-web-admin
commit_sha: 78197e277ab70c25b25e994f984af12cefa81483
created: 2026-07-28
dedup_key: 7d6db534657e5976
---


# fix(MaintainResultDialog): ensure percentage calculations handle zero values correctly



- 更新 `MaintainResultDialog.vue` 与 `MaintainResultDialogLite.vue` 中的百分比计算：当合计值为 0 时返回 `'0.00'` 而非 NaN，以改善体验与数据展示。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->