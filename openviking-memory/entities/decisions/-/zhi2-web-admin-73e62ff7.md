---
decision_id: -/zhi2-web-admin-73e62ff7
source_repo: 门户/zhi2-web-admin
commit_sha: 73e62ff7b6c34b5f21756af09cdbf3b738a3cb14
created: 2026-10-29
dedup_key: 2c5c5ea182ec0a46
---

# fix(home): 恢复首页统计数据UI（静态假数据）并修复“敬请期待”换行



后端 /portal/home/stats 未就绪，保留统计展示并使用 getMockStats 静态假数据；
补充 HomeStatsBar/HomeStatCard/HomeDeveloperStatsRow 组件与各布局接线；
AI 面板标题改为不换行。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->