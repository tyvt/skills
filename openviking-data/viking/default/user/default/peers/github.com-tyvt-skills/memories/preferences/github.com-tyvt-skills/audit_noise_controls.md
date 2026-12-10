- 将 `n_sample` 等 capped 样本计数字段、`moduleName`/`nginx` 等泛化 token、`index.vue`/`detail.vue` 等泛化文件名视为非证据； 对区分度高的 token 导出真实命中路径，并在判定前确认与声称文件一致。
- Map repository layout before judging path evidence, including shared submodules such as `zhi2-web-admin` versus standalone repositories, so symbols are attributed to the owning business repository.
- Exclude generated memory dumps, archives, and mirrored stores such as `skills/memory-migration-archive/` and `openviking-data/` from real-code evidence scans because they are circular self-references.
- For large candidate sets, write a deterministic verification script that maps each candidate to decisive symbols, scans source files across repositories once, excludes `dist` and `node_modules`, and emits a compact per-candidate hit table.
- Avoid `--no-ignore` in ripgrep scans over large trees because it forces traversal of `node_modules` and makes scans far slower; without it a scan takes about 4s, but session-archive logs under `skills/` then create false hits and must be excluded explicitly.
- When greps are too broad or costly, switch to one Python verification script that scans source files across repositories, excludes `dist` and `node_modules`, and reports compact evidence for all candidates.
- Reuse completed scan results offline and filter noise instead of rescanning disk; generate a readable UTF-8 table from intermediate JSON when the evidence table is truncated, read it in segments, and only chase missing or conflicting symbols.
- If a batch verifier fails because it selected a same-name duplicate, list all same-name files with token hits and snippets, then run a targeted repository-wide token search before accepting the FAIL.
- When console output is GBK/mojibake or cannot print Chinese, read UTF-8 result/report files directly and regenerate corrupted outputs as UTF-8 rather than trusting terminal text.
- When a grep has no explicit path or points at the workspace root, agent-guard rejects it; narrow the call with a concrete path plus a single include glob (for example path "src/views/<module>", pattern, include "*.{ts,vue}") and locate files with mcp__openviking__search first when the target directory is unknown.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_noise_controls",
  "source_extraction_id": "026ebbc4e16046d2960668064a8a8211",
  "peer_id": "github.com-tyvt-skills",
  "version": 5,
  "memory_type": "preferences"
}
-->