---
decision_id: estate-manage/zhi2-property-adecbcc5-config
source_repo: estate-manage/zhi2-property
commit_sha: adecbcc5c4c9f507e7778aa15a71312c1ae2e6ee
created: 2026-06-26
dedup_key: config:9fef1a82be1b52d7
memory_type: config
---

# feat(workOrder): 添加工单分类初始化功能



- 实现工单分类初始化器，支持应用启动时自动初始化数据
- 添加报事分类初始化，包含违规养犬、消防通道占用等10个分类
- 添加报修分类初始化，包含共用部分、共用设备、共用设施3个分类
- 实现分类类型的区分存储和重复初始化检查机制
- 集成数据常量和流程引擎状态配置
- 使用批量保存提高数据初始化效率

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->