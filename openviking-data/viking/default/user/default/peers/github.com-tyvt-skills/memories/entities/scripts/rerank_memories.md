# rerank_memories.py
scripts/memory-pipeline/rerank_memories.py 是 bug_root_cause 管道中用于 OpenViking find 结果消费层重排的脚本，路径为 D:\repository\skills\scripts\memory-pipeline\rerank_memories.py。

## 用途
- 在 OpenViking 内置过滤之外按 path_score 与 title_score 重排，处理仅因 retrieval gating 而只列出 delete_id_mismatch 的过期 overview。
- 全 entities/ 的 find 漏锚点后使用限定作用域重排。
- 操作对象记录为 OpenViking v0.5.5 memory stores。

## 解析与排序
- 候选池低于 4 时自动 ov find + ov grep 扩展；ov grep 命令形如 `ov grep --uri=<scope> -n <before> -L <after> "<keyword>"`。
- extract_viking_uris 解析在 `bug_` 与 `root_cause.md` 处断裂的 URI，保留大小写；也修复了 ov grep 输出的多行 URI 解析。
- --fallback-grep 与 --no-fallback-grep 均支持；rerank_memories.py:279-292 默认在 top≤5 且 path_score 全为 0 时触发 grep 回退。
- sort_key 为 `baseline_rank - 10 * path_bonus`，由早期 `baseline_rank - 4 * path_bonus` 提升。
- pick_grep_patterns 不能全小写；RLockUtil 查询因全小写模式出现 0 命中。

## 验收与提交
- RLockUtil 误召回被重排到 data-property #1；zs-table 查询把池扩展到 4 并完成重排，zs-table 与 RLockUtil 均做过冒烟测试。
- `python -m py_compile rerank_memories.py` 通过。
- commit 9286d0212 已推送，包含 rerank_memories.py 与 changed_files_ab.py。
- 已与 changed_files_ab.py 一起改走共享 ov_find_cli。


<!-- MEMORY_FIELDS
{
  "category": "scripts",
  "name": "rerank_memories",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "6be1a7642a2d4ae18b62a6e0154b117c",
    "fbbba6cacc1e435e81bf7a2d040898cd"
  ],
  "version": 2,
  "memory_type": "entities"
}
-->