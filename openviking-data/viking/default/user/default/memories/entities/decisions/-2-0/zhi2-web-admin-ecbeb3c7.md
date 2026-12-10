---
decision_id: -2-0/zhi2-web-admin-ecbeb3c7
source_repo: 产品2.0/zhi2-web-admin
commit_sha: ecbeb3c782329d1b99e05dd5ad97075fb13eacfc
created: 2026-02-26
dedup_key: 24305f957a3b7163
---

# feat(平台配置): 重构系统配置为动态获取方式



将硬编码的系统配置改为从后端动态获取，包括：
1. 在App.vue中初始化时获取平台配置
2. 移除环境变量中的静态配置，改为从store读取
3. 新增平台配置管理页面
4. 修改相关组件适配动态配置
5. 添加配置变更监听机制

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->