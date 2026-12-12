---
decision_id: estate-manage-20640453-bug_fix
source_repo: estate-manage
commit_sha: 20640453962cfa44e0aa2ec440eb0199028ad76d
created: 2026-01-13
dedup_key: bug_fix:141826e08a6508fa
memory_type: bug_fix
---

# feat(utils): 添加分摊工具类实现精确金额分摊算法



- 实现按权重和平均分两种分摊模式
- 提供精确尾插算法保证总金额严格守恒
- 支持多种数据类型的key排序包括自然数值排序
- 包含完整的参数校验和异常处理机制
- 提供多个重载方法满足不同使用场景需求
- 实现BigDecimal精度控制避免舍入误差累积

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->