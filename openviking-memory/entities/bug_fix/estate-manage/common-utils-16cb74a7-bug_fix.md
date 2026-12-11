---
decision_id: estate-manage/common-utils-16cb74a7-bug_fix
source_repo: estate-manage/common-utils
commit_sha: 16cb74a788b7579eb470372b64c0026e7010da86
created: 2026-05-11
dedup_key: bug_fix:c1f02e212af8bafc
memory_type: bug_fix
---

# fix(allocation): 修复维修分摊服务中的空指针异常和错误处理



- 添加了申请单和维修项目的存在性验证，避免空指针异常
- 增加了分摊范围列表为空的校验逻辑
- 实现了异常消息提取方法，处理并行流可能的异常包装
- 添加了账户完整性的校验机制
- 优化了全局异常处理器中的参数异常处理逻辑
- 在兜底校验中增加了日志记录功能

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->