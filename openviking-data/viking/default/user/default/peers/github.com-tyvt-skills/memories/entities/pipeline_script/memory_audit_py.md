# memory audit.py（实体记录）


# memory_audit.py
skills 仓库中的 OpenViking 记忆随机抽检工具。

## 描述
- 位于 D:\repository\skills\scripts\memory_audit.py
- 审计 viking://user/default/memories 下的记忆，排除 _archive 前缀
- 仅通过 ov CLI 子进程访问 OpenViking，并把中间文件缓存到工作区之外

## 子命令
- select 列出记忆，按 last_checked 冷却期过滤，随机抽取 N 个候选并持久化 JSON
- apply 把裁定合并进 frontmatter 字段 audit_status、last_checked 和 verdict_note，然后写审计日志
- stats 报告覆盖率与状态分布

## 设计
- apply 在写入前重新读取目标 URI 并比对正文哈希，把不匹配标记为 suspect，避免覆盖并发更新
- select 用一次 ov grep 查 last_checked，而不是逐条读取 6000+ 篇记忆
- CLI 选项包括 select --n（默认 5）、--cooldown-days（默认 7）、--dry-run，以及 apply result_file --dry-run
- 审计缓存目录是 ~/.dsh/cache/memory-audit，日志为 audit.jsonl

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "pipeline_script",
  "name": "memory_audit_py",
  "source_extraction_id": "3e8649f06aa14487a3e2ef0a9a357ffe",
  "version": 1,
  "memory_type": "entities"
}
-->