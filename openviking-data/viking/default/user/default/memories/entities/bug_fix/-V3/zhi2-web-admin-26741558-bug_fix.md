---
decision_id: -V3/zhi2-web-admin-26741558-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 26741558e4f09bfda7691c365fc12de1ec0379df
created: 2026-11-05
dedup_key: bug_fix:bab006eea4ff2263
memory_type: bug_fix
---

# fix(project-cert): 修复不动产权证书查看弹窗内容收缩靠左、右侧大片留白



弹窗复用了详情页 detail-from-container + zs-form 结构，全局规则
.el-dialog__body .detail-from-container > .zs-form { flex-direction: row }
把表单改成横向排列，唯一区块容器收缩到内容宽度（约 222px），
右侧约 730px 空白。本弹窗内恢复纵向堆叠并让区块容器铺满整行。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->