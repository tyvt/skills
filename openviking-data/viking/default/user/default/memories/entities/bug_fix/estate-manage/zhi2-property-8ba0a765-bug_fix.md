---
decision_id: estate-manage/zhi2-property-8ba0a765-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: 8ba0a76509c17468e6967d17b72d98f7fe703369
created: 2026-06-08
dedup_key: bug_fix:32137a89748c252c
memory_type: bug_fix
---

# feat(workOrder): 添加知识库引用回复功能



- 新增 QuoteReplyDto 引用知识库回复数据传输对象
- 实现 quoteReply 接口支持工单引用知识库内容进行回复
- 添加工单和知识库存在性验证逻辑
- 集成引用记录功能，自动生成引用记录
- 支持前端自定义回复内容或使用知识库原文
- 完善 transferToKB 接口参数校验和数据传输对象
- 添加必要的依赖注入和异常处理机制

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->