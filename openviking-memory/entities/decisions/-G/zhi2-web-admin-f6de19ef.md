---
decision_id: -G/zhi2-web-admin-f6de19ef
source_repo: 苏住房G/zhi2-web-admin
commit_sha: f6de19ef56755d28b8c2feff1e4fd1f139b6b6e5
created: 2026-10-27
dedup_key: 3f99376658015ab4
---

# bug 5749 【苏住房本地测试环境】首页-马上办，历史累计改为与当月数据同一展现形式（数据查全量）

决策背景：命中决策信号 改为。

历史累计此前被 v-else 兜进图表走势分支，导致展示成趋势图；改为与当月数据共用同一数据视图分支，图表走势才单独承接趋势图。

数据侧沿用既有口径：当月传 month，历史累计不传（查全量），并始终带 parentDeptId 权限范围；不新增接口与字段。

新增 tests/e2e/home-repair-panel.spec.mjs 回归用例，并注册 test:e2e:repair 脚本。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->