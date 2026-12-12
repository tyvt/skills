---
decision_id: -C--095727a8-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 095727a887a75f34a9bec60ce0709f94562bb9f4
created: 2026-11-06
dedup_key: bug_fix:70d572a9fcef50d4
memory_type: bug_fix
---

# fix(防汛): 选项主标签 choice-b 内层 span 被误设为 11px 灰色



.choice-label span 规则误命中了 choice-b 内部 span，把「路基下沉…」等选项
主文字覆盖成 11px 灰色，与备注(14px/#191c1f)不一致。收窄该规则仅作用于
.choice-sub，并显式给 .choice-b span 设 14px/500/#191c1f，使选项主标签与
字段标签观感完全统一；单选提示仍保持 11px 灰色。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->