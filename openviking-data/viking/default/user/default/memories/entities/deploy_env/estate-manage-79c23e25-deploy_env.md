---
decision_id: estate-manage-79c23e25-deploy_env
source_repo: estate-manage
commit_sha: 79c23e25e76973b46ea4af032418b3faa74aa063
created: 2026-04-29
dedup_key: deploy_env:6eb485d7da1b76e4
memory_type: deploy_env
---

# config(logback): 更新日志配置以优化日志输出和存储



- 移除动态项目ID配置，使用固定路径 logs/data-property
- 简化日志格式，移除日期前缀，减少日志文件大小
- 移除控制台编码设置和重复的 UTF-8 配置
- 重命名应用日志文件为 info.log 并添加按级别过滤
- 将错误日志和信息日志归档到 old 子目录
- 增加日志保留时间从15-30天到60天
- 减少单个日志文件大小从100MB到20MB
- 新增调试日志输出配置和文件
- 为开发测试环境集成 SkyWalking 分布式追踪
- 移除 Hibernate 日志配置并调整根日志级别
- 更新应用日志输出目标和日志记录器配置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->