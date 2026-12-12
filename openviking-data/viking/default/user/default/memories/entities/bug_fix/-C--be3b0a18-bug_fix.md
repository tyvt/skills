---
decision_id: -C--be3b0a18-bug_fix
source_repo: 苏住房防汛C端
commit_sha: be3b0a18cf2d8d2b02850fb911d1002119424c32
created: 2026-12-07
dedup_key: bug_fix:20b39bb6dcd55124
memory_type: bug_fix
source_issue: 7319
---

# fix(bug7319): 环形图0值不显示彩点



首页双晒公示三处环形图共6个进度段加 v-if 值>0，
0时不渲染进度段（保留灰色轨道与文案），>0正常显示，
修复完成率为0时12点位置出现绿色小点问题。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->