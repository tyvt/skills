---
decision_id: estate-manage/zhi2-external-9ad71bf9-deploy_env
source_repo: estate-manage/zhi2-external
commit_sha: 9ad71bf935a2182ebc03d2e096965bde003a24c0
created: 2026-04-30
dedup_key: deploy_env:9fd4caeae4abd19e
memory_type: deploy_env
---

# refactor(log): 重构日志配置文件结构和输出策略



- 修改日志路径为固定值 logs/zhi2-external
- 简化日志输出格式，移除日期前缀
- 移除Spring属性读取配置
- 重命名应用日志appender为file_info，分离INFO级别日志
- 新增debug日志appender，专门处理调试信息
- 调整日志文件存储结构，按级别分类存放到old子目录
- 扩大日志保留期限至60天，减小单文件大小至20MB
- 移除控制台编码设置，简化配置
- 添加开发测试环境的SkyWalking链路追踪日志配置
- 调整包级别日志过滤策略
- 优化根日志处理器引用结构

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->