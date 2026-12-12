---
decision_id: estate-manage/zhi2-maintenance-eb1f9fcf-config
source_repo: estate-manage/zhi2-maintenance
commit_sha: eb1f9fcf1a478d9f7a13d07efa6e109cc3c6d952
created: 2026-01-20
dedup_key: config:4c3bb963c33655e2
memory_type: config
---

# refactor(allocation): 优化分摊逻辑并改进账户冻结处理



- 将账户冻结金额更新逻辑重构为聚合处理，提高性能
- 引入初缴金额保留比例配置，支持动态调整
- 更新分摊计算中的可用余额算法，扣除初缴金额保留部分
- 使用常量类统一管理分摊相关配置参数
- 优化数据库查询条件，使用统一的数据状态常量
- 移除冗余的空行和不必要的代码结构

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->