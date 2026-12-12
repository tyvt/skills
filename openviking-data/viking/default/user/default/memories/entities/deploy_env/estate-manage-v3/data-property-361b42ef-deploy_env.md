---
decision_id: estate-manage-v3/data-property-361b42ef-deploy_env
source_repo: estate-manage-v3/data-property
commit_sha: 361b42ef8225740b782ba1cef0ef1369807c8c3f
created: 2026-03-25
dedup_key: deploy_env:c05562dc2e39bd62
memory_type: deploy_env
---

# chore(logging): 优化日志配置并集成SkyWalking日志



- 读取Spring属性动态设置日志路径和应用名
- 调整日志文件命名及存储路径
- 提升日志文件大小限制和历史保留天数
- 添加日志输出字符集为UTF-8
- 删除多余的调试日志Appender
- 集成SkyWalking日志采集，仅在dev/test环境启用
- 设置根logger添加Console和文件Appender
- 调整系统模块日志级别为可配置模式
- 增加Hibernate日志级别控制
- 优化Seata相关日志级别，关闭DEBUG日志

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->