---
decision_id: -V3/zhi2-web-admin-f8b288c2
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f8b288c2b789bee441bd4e442f8c4511601d9d53
created: 2026-11-09
dedup_key: 0059292c700fbd49
---

# fix(presale): 预售房屋列表操作列改用公共组件 zs-operate-column



原 PresaleHouseTable 自绘操作列（内联 zs-button），未使用项目公共操作列组件。
改为 <zs-operate-column :buttons="buttons" />，新增 buttons computed 返回单条「删除」按钮，
保持 data-testid 与 remove 事件语义不变。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->