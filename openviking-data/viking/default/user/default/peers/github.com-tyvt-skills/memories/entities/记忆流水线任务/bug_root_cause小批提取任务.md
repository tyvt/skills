# bug_root_cause 小批提取任务
这是一个跨会话链式推进的 bug_root_cause 记忆条目小批提取、reindex 与验收任务。

## 目标与验收
- 原始目标：写入 20–30 条 bug_root_cause 小批，每批后台 reindex；fallback-grep 默认开启；全量/retrofit 搁置
- 完成判定：7 条写入 + glob≥20 + find vs rerank 重跑且 find 改善
- chain_id=bug_root_cause消费层与小批提取；交接链按 hop 递增，hop≥maxHops（默认 10）终止

## 文件与工具
- 脚本：scripts/memory-pipeline/extract_decisions.py、changed_files_ab.py、write_memory.py
- ov.exe 路径：C:\Program Files\Python310\Scripts\ov.exe
- 交接文档目录：D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop<N>-<yyyyMMdd-HHmm>.md
- 目标子树：viking://user/default/memories/entities/bug_root_cause

## 约束与状态
- busy=CONFLICT 时禁止 extract 实写与 MCP 逐条 write
- 队列 ContentWrite 积压时 reindex 完成可能仍滞后

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "记忆流水线任务",
  "name": "bug_root_cause小批提取任务",
  "source_extraction_id": "1fb8cc22d25c4422895efede6138eb89",
  "version": 1,
  "memory_type": "entities"
}
-->