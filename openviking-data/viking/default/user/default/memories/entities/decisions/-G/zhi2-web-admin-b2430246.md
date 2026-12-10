---
decision_id: -G/zhi2-web-admin-b2430246
source_repo: 苏住房G/zhi2-web-admin
commit_sha: b2430246898a9a63f512c225e3520508f7ea0fbb
created: 2026-10-27
dedup_key: a6cb26238adfb4e4
---

# bug 5758 【苏住房本地测试环境】首页-B端用户登录，政策法规与流程指南重复显示了



业务通知卡片不再复用学习园地数据：去掉「政策法规/流程指南」两个 Tab，policy 类内容仅在「学习园地」展示；notice 列表改为独立拉取 tab=0，开放/下载/更多跳转各自按自身 Tab 解析路由。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->