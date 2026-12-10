---
decision_id: estate-manage/data-property-09c922fc
source_repo: estate-manage/data-property
commit_sha: 09c922fcc395c2c9646b55de8ab7a0d5b1e5db01
created: 2026-04-29
dedup_key: 4dae9213fcef5ecc
---

# style(log): 优化日志配置文件结构和输出策略



- 移除动态项目ID配置，固定日志路径为 logs/data-property
- 简化日志输出格式，移除日期前缀并调整字段顺序
- 重构日志输出器，将应用日志拆分为 info、error、debug 三个独立输出器
- 调整日志文件轮转策略，最大历史从 15-30 天改为统一 60 天
- 将日志文件大小限制从 100MB 调整为 20MB
- 为不同日志级别创建独立的文件存储目录结构
- 为开发测试环境添加 SkyWalking 链路追踪日志支持
- 调整日志过滤器，使用 LevelFilter 精确控制不同级别日志输出
- 移除控制台重复输出，优化生产环境日志性能
- 更新根日志配置，移除控制台输出以减少冗余日志
- 移除 Hibernate 日志配置项，简化日志管理配置


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->