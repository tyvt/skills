---
decision_id: -2-0/zhi2-web-admin-20369040-deploy_env
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 20369040dd0be61316111896506824de3191afc3
created: 2026-01-07
dedup_key: deploy_env:94fd038558c53aa4
memory_type: deploy_env
---

# feat: 添加地图脚本注入功能并优化编辑器禁用状态



1. 在vite.config.js中添加injectMap配置，根据环境动态注入地图脚本
2. 优化zs-editor组件，完善禁用状态下的样式和工具栏显示逻辑
3. 调整index.html中脚本加载顺序，移除硬编码的地图脚本引用
4. 在多个视图组件中为zs-editor添加disabled属性支持

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->