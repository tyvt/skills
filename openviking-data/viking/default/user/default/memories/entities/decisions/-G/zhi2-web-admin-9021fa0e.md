---
decision_id: -G/zhi2-web-admin-9021fa0e
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 9021fa0e7c07fd3d40239d16538a906d996d7451
created: 2026-08-13
dedup_key: 100b2015cf0355e6
---

# fix(iconfont): 修复减免/优惠图标在子路径部署下不显示



将 el-icon-red、el-icon-pref 的 mask-image 由绝对路径改为相对路径，
避免生产环境部署在 /test/ 等子路径时 SVG 资源 404。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->