---
decision_id: estate-manage/data-property-32e76157
source_repo: estate-manage/data-property
commit_sha: 32e7615738f8c1b668d404d0278297a6943a5e2e
created: 2026-02-26
dedup_key: 52ed76bb2c8ef8c7
---

# perf(allocation): 优化分摊服务性能和并发处理



- 调整Oracle IN子句长度限制从900到500，规避SQL过大问题
- 添加updateDB参数控制数据库更新选项
- 引入自定义线程池进行并行分摊计算
- 使用long类型代替BigDecimal进行金额计算，提升性能
- 实现分批批量更新分摊清册的SQL操作
- 添加详细的分摊金额校验机制
- 创建性能测试控制器用于验证优化效果


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->