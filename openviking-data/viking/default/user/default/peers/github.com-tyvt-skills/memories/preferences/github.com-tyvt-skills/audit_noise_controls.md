- Treat capped sample-count fields such as `n_sample`, generic tokens such as `moduleName` and `nginx`, and generic filenames such as `index.vue` and `detail.vue` as non-evidence; export actual matched file paths for distinctive tokens and confirm they match the claimed files before judging.
- Map repository layout before judging path evidence, including shared submodules such as `zhi2-web-admin` versus standalone repositories, so symbols are attributed to the owning business repository.
- Exclude generated memory dumps, archives, and mirrored stores such as `skills/memory-migration-archive/` and `openviking-data/` from real-code evidence scans because they are circular self-references.
- For large candidate sets, write a deterministic verification script that maps each candidate to decisive symbols, scans source files across repositories once, excludes `dist` and `node_modules`, and emits a compact per-candidate hit table.
- Avoid `--no-ignore` in ripgrep scans over large trees because it forces traversal of `node_modules` and makes scans far slower; without it a scan takes about 4s, but session-archive logs under `skills/` then create false hits and must be excluded explicitly.
- When greps are too broad or costly, switch to one Python verification script that scans source files across repositories, excludes `dist` and `node_modules`, and reports compact evidence for all candidates.
- Reuse completed scan results offline and filter noise instead of rescanning disk; generate a readable UTF-8 table from intermediate JSON when the evidence table is truncated, read it in segments, and only chase missing or conflicting symbols.
- If a batch verifier fails because it selected a same-name duplicate, list all same-name files with token hits and snippets, then run a targeted repository-wide token search before accepting the FAIL.
- When console output is GBK/mojibake or cannot print Chinese, read UTF-8 result/report files directly and regenerate corrupted outputs as UTF-8 rather than trusting terminal text.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_noise_controls",
  "source_extraction_id": "d857800212db4234bead8d84ea7151ef",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "preferences"
}
-->