---
decision_id: -C--f3b4d3d9
source_repo: 苏住房防汛C端
commit_sha: f3b4d3d9cd956a52816c76fc48dbc792ebe43f85
created: 2026-11-06
dedup_key: 666aee9767f26fea
---

# style(汛中巡检): 选项标签字号统一14px并与数量字段留14px间距



.choice-b 字重由 700 改为 500，与 .field-block-label(14px/500) 一致；
新增 .card>.choice+.field-block{margin-top:14px}，使选择题块与其后的
数量/输入 field-block 之间不再紧贴。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->