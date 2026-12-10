
# Memory Pipeline 脚本
中的 Phase0 和 Phase1 脚本，用于通过 `D:\repository\skills\scripts` CLI 确定性地写入和审计 OpenViking 记忆。

## 写入层
- `scripts\memory-pipeline\write_memory.py` 校验带 frontmatter 的决策记忆 markdown 并写入 `viking://user/default/memories/entities/decisions/`.
- 必需的 frontmatter 字段为 decision_id、source_repo、commit_sha 和 created；正文须超过 20 个字符。
- 敏感数据扫描拒绝私钥、AWS 密钥、bearer token、密码赋值和内部 IPv4 地址，并要求使用 `{{ov_privacy:...}}` 引用。
- `--check` 只校验不写入；`--dry-run` 打印计划的 ov 命令但不执行。

## 审计层
- `scripts\memory_audit.py` 列出 `viking://user/default/memories` 下的记忆（排除 `_archive`），按 last_checked 冷却期过滤，并随机抽样 N 条。
- apply 子命令合并 frontmatter 字段 audit_status、last_checked 和 verdict_note，并把审计日志写入 `~/.dsh/cache/memory-audit/audit.jsonl`.
- apply 在写入前重新读取 URI 并比较正文哈希，以便跳过并发更新（标记为可疑）。
- 有效判定为 valid 和 invalid；stats 报告覆盖率和状态分布。

## 配置状态
- 截至 2026-12-10，`scripts\memory-pipeline\config.yaml` 仍为占位内容，等待约 85 条仓库条目。
- 2026-12-10 在 `scripts/` 或计划/缓存中未找到持久化的 85 仓扫描产物。
- 意图是从磁盘上的实际 `D:\repository` 布局以编程方式生成仓库配置，而非手写 85 条条目。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tool",
  "name": "memory_pipeline",
  "source_extraction_id": "307c7ca2935f49a9b053087dd3cab12b",
  "version": 1,
  "memory_type": "entities"
}
-->