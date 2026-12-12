---
decision_id: -/zhi2-external-6c8fc091-deploy_env
source_repo: 苏住房后端/zhi2-external
commit_sha: 6c8fc0910ca33a0c65faf4389ccd909643261746
created: 2026-06-04
dedup_key: deploy_env:44473405da5c92d8
memory_type: deploy_env
---

# feat(property): 实现回单核销功能并更新环境配置



- 新增回单核销相关实体类、控制器和服务
- 添加回单核销明细功能及对应的DTO和常量定义
- 实现收入类和支出类核销明细的批量处理
- 更新bootstrap.yml配置文件中的环境参数
- 在master.xml中添加数据库变更脚本引用
- 添加回单核销相关的API接口和数据验证
- 实现核销状态管理及相关业务逻辑处理

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->