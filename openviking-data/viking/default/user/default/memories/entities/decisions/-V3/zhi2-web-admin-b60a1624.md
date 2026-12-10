---
decision_id: -V3/zhi2-web-admin-b60a1624
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: b60a16245edf6090cd1c0d75da56588a98dc03da
created: 2026-10-09
dedup_key: 233741be60909dd7
---

# [dialog-layout] 批3：63 个多字段弹窗改双列（复用现有栅格规则）



这批弹窗内部已有可复用的半宽栅格列（span/断点= 6/8/12/16），
或使用裸 el-col / 裸 form-item 结构（由批2 新增的 CSS 规则命中），
因此只改 form-layout 属性，不动 DOM。

同步修正 check-dialog-form-layout 的门禁 2：
原先只认「半宽栅格列」，与批2 新增的裸 el-col / 裸 form-item 两条
生效路径口径不一致，导致 17+14 个有效双列被误报。
现改为三条路径任一命中即放行，具体判定交由
check-dialog-double-effective.mjs，两脚本口径已对齐。

校验：117 个双列弹窗全部有效（100 span 半宽 / 13 裸 el-col / 4 裸 form-item）。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->