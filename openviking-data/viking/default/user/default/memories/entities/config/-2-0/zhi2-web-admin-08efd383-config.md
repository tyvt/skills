---
decision_id: -2-0/zhi2-web-admin-08efd383-config
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 08efd38379e00f3a8e6a6d1a292ec7525084582a
created: 2026-01-16
dedup_key: config:bb2f5b24a2e30754
memory_type: config
---

# feat(详情页): 优化详情页模板和链接功能



1. 在多个详情页组件中添加链接功能，支持点击跳转到关联详情页
2. 完善complex/detail.vue等组件的字段展示，添加更多物业信息字段
3. 重构detail-template组件，增强链接跳转功能，支持动态路由和查询参数
4. 优化extract-content-info脚本，自动识别链接字段并生成对应路由配置
5. 清理样式代码，移除多余空行

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->