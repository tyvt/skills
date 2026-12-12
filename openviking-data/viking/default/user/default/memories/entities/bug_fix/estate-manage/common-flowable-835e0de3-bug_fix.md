---
decision_id: estate-manage/common-flowable-835e0de3-bug_fix
source_repo: estate-manage/common-flowable
commit_sha: 835e0de3bd1c02a9bf30a0b1fb97bbec3e79551e
created: 2026-04-30
dedup_key: bug_fix:50234be608304a74
memory_type: bug_fix
---

# fix(flowable): 解决 Xerces ValidatorImpl 与 StAXSource 兼容性问题



- 添加 SLF4J 日志记录器用于配置类日志输出
- 实现 fixSchemaFactory 方法强制使用 JDK 内置 SchemaFactory
- 排除 xercesImpl 依赖避免冲突的 XML 验证器实现
- 添加系统属性设置确保 XML Schema 验证兼容性
- 增加异常处理和日志记录以提高配置可靠性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->