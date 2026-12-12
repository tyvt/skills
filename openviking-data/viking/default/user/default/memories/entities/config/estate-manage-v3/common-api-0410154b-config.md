---
decision_id: estate-manage-v3/common-api-0410154b-config
source_repo: estate-manage-v3/common-api
commit_sha: 0410154b9f819050523cd636be19e8b2d850fa6c
created: 2026-03-19
dedup_key: config:cda166c1d286c47a
memory_type: config
---

# feat(user): 添加用户ID工具类和雪花算法实现



- 新增UserIdUtil工具类，提供用户类型判断和雪花ID生成功能
- 实现UserSnowflake雪花算法，支持分布式唯一ID生成
- 集成用户类型、数据中心和工作节点标识到ID生成逻辑
- 提供多种参数配置的雪花ID生成方法
- 支持通过ID反解析生成时间、数据中心和工作节点信息
- 实现时钟回拨容错机制和序列号随机化功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->