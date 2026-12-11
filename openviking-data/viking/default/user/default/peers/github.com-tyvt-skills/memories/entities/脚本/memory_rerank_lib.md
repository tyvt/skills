# memory_rerank_lib.py
scripts/memory-pipeline/memory_rerank_lib.py 是 2026-12-11 新增的共享检索消费层库，提供 find 输出规范化与 rank 公式支持。

## 解析行为
- normalize_find_stdout 在 `Ranked by relevance` 或 `results` 处截断文本，并用 WRAP_URI_RE 合并折行 URI。
- parse_uris_from_find_text 用 URI_MD_RE 提取 entities 下的 .md URI，跳过 `.overview.md` 与重复项。
- parse_uris_from_find_json 从 `ov find -o json` 的 `result.memories[].uri` 提取 URI，同样跳过 overview 与重复项。
- ov_find_cli 默认 NARROW_SCOPE 为 `viking://user/default/memories/entities/bug_root_cause/`，WIDE_SCOPE 为 `viking://user/default/memories/entities/`。
- ov_find_cli 返回 `(uris, returncode, stderr_tail)`；ov 非零返回码不抛错，JSON 空且 rc=0 时回退文本解析。

## 修复历史
- 2026-12-11 发现 decision-range 在 JSON find 中排名第 1，CLI 文本输出缺失；真实问题是 ov_find_cli 只解析文本，而非索引层缺陷。
- 复现条件为 -G scope 与 query `DecisionRangeTable rowSelectable 表决范围`：文本 stdout_len 1478、anchor_in False、uri_re 0；JSON 4120、True、4。

## 影响与验收
- changed_files_ab.py、recall_diagnose.py、rerank_memories.py、agent_recall_rerank.py 受益于共享 ov_find_cli。
- test_memory_rerank_lib.py 相关 unittest 3/3 通过。
- 2026-12-11 当前诊断输出中四个锚点均为 OK_NARROW，narrow_pool 约 19-20。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "memory_rerank_lib",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "version": 1,
  "memory_type": "entities"
}
-->