
- 重试失败的批量记忆写回前，先确认脚本是幂等的（重读、哈希比对、frontmatter 合并），并检查审计日志中是否有部分进度，而不是假定整次运行都失败了。
- 当批量负载下 embedding 重建断开，但服务健康检查与直接 embedding 测试都通过时，把这些失败视为瞬时负载问题，并通过 frontmatter 回读确认持久化。
- OpenViking 在写入时会把含空格的 URI 规范化为下划线，生成一份单独的重复文件，而不是更新原文件；要回读两种 URI 形式以检测重复。
- 只有当原始被审计的 URI 上出现预期 frontmatter 时，才视作审计裁定已落地；带 frontmatter 的下划线重复文件并不会更新源记忆，在禁止删除/禁止改正文的约束下，应让源保持未标记，留待后续脚本修复。


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "openviking_write_persistence",
  "source_extraction_id": "e38c08b00c954cba9b5b8476b4c96643",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->