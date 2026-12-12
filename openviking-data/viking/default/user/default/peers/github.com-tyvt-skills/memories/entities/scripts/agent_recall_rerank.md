# agent_recall_rerank.py
scripts/memory-pipeline/agent_recall_rerank.py 是 memory-pipeline 中用于 OpenViking find 结果召回重排并输出诊断信息的工具脚本。

## 用途
- 基于 query 与 scope 构建候选池（find + 可选 grep 扩展），合并基线顺序后重排，取 top 结果。
- --wide 使用 WIDE_SCOPE（entities 作用域），否则使用 args.scope；wide 时候选上限取 max(limit, 20)。
- 通过 rerank_pool(query, pool) 重排，top 为 ranked 的前 limit 项。

## 参数
- --grep-expand 开启 grep 扩展；--no-fallback-grep 关闭回退 grep（以 not 取反传入 build_pool）。
- --json（dest=as_json）输出 JSON，否则打印文本 `scope=... find=... grep+=...` 及 `#{rank_rerank} path={path_score} {uri}`。

## 输出
- JSON payload 含 query、scope_uri、find_count、grep_expand_count、uris_top、reranked（每项 uri、rank_baseline、rank_rerank、path_score、title_score）。
- agent_hint 提示在依赖语义搜索前先对 uris_top 调用 mcp__openviking__read。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "scripts",
  "name": "agent_recall_rerank",
  "source_extraction_id": "09469ed4a1e942398812a2ca09d532ff",
  "version": 1,
  "memory_type": "entities"
}
-->