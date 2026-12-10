
- 预计 apply 每项约需三次 OpenViking 操作：读取 frontmatter、写入、以及带 embedding 的回读验证；按条目索引监控审计日志，每项约 11–12 秒。
- 如果因 embedding 重建断连导致 apply 运行时间过长，在计算最终覆盖率统计前先收集后台任务。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_apply_monitoring",
  "source_extraction_id": "9ce121b2a5dc4ab9a0e617ec8a66685a",
  "version": 1,
  "memory_type": "preferences"
}
-->