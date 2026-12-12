---
decision_id: estate-manage/data-property-0fad50fe-config
source_repo: estate-manage/data-property
commit_sha: 0fad50fe7bb759b4e2a4f3c0f536e6167821a979
created: 2026-02-02
dedup_key: config:d54b56dab7360fe0
memory_type: config
---

# perf(allocation): 优化项目分摊性能通过引入缓存机制



- 引入初缴保留比例缓存避免同一事务内重复读取配置
- 添加可用余额池缓存实现跨申请复用并实时扣减
- 实现账户缓存避免重复查询提高分摊效率
- 采用维修项目级账户缓存与余额池批量冻结提升性能
- 复用维修项目级账户缓存避免重复查询与重复计算
- 分摊过程扣减余额池确保后续清册基于最新可用余额
- 统一获取保留比例避免多次读取配置减少开销

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->