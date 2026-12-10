---
decision_id: -G/zhi2-web-admin-93d26626
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 93d26626453b4def4d069dbc99cd2dccb94fd85a
created: 2026-10-27
dedup_key: 24fc42eef0d682a4
---

# bug 5769 【苏住房本地测试环境】首页-马上办-历史累计，历史累计的字段名称不需要带上本月字样



马上办卡片的指标名此前写死为「本月新增/已完成/未完成工单数」，切到「历史累计」后口径已是全量，文案却仍带「本月」，与统计口径矛盾。

改为按当前分段动态生成前缀：mode=history 用「历史」，其余用「本月」，其余字段与版式不变。同步更新 tests/e2e/home-repair-panel.spec.mjs 的断言（历史累计文案应为当月文案的「本月→历史」，且不得残留「本月」），并移除已不存在的 mockEvaluationData 引用（评价卡片已改静态展示）。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->