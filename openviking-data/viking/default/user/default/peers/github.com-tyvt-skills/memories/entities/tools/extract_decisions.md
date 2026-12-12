# extract decisions.py（实体记录）
Phase2 decision-memory extraction script that uses git log keyword recall, structured drafts, ov semantic dedup, and deterministic writes.

## Location And Setup
- Path: `D:\repository\skills\scripts\memory-pipeline\extract_decisions.py`.
- Reuses `write_memory.py`'s `ov()`, `check()`, and `URI_PREFIX`; reads `config.yaml` keywords/dedup/incremental settings.
- State file `extract_state.json` keeps `done_sha`, `decisions`, and `category_done` keys (each element `f"{sha}:{cat}"` so each sha is written once per category).

## Usage
- `--check` self-checks config/keywords/repo discovery; `--selftest` runs three pure-function tests (recall, dedup, redaction).
- `--only <repo> --dry-run` previews writes; `--only <repo> --wait` and `--wait --limit 20` run with waiting and limits.

## Categories And Issues
- 于 2026-12-10 the user selected three extended categories; decision paths/keys stay unchanged; `bug_root_cause` is one, writing under `viking://user/default/memories/entities/bug_root_cause/`.
- `extract_issue_ids` extracts ZenTao bug/task IDs from commit messages, deduplicates, and sorts numerically; a dry run showed issue=6457 for one entry.
- `classify_categories` lets one commit match multiple categories while decision is handled separately.
- Repeated handoff notes recommend `_write_with_retry` CONFLICT/busy defer and not bumping state on commit failure (extract_decisions.py:223-241, :356-360).

## 状态语义与收敛判定（2026-12-11）
- 2026-12-11 读 `extract_decisions.py:296-360` 后确认：`done_sha`/`category_done` 只在成功写入或 dedup 跳过时增长，check 失败与 failed 均不记 done，故 Counts 停滞即代表真实 written=0，可作为批量写入收敛判定。
- 决策路径：`:301` 查 done_sha 跳过、`:307` 查 decisions/`_ov_search_dup` 去重、`:312-315` check 失败 skipped、`:325` `pending_uris.append(uri)`（提交即返回、URI 交回读统一校验）、`:326-328` 记 done 与 written+1。
- 分类路径：`:344` 查 `category_done`（`marker=f"{sha}:{cat}"`）、`:347` 查 `category_keys`（`cck=f"{cat}:{dedup_key(subject,body)}"`）、`:351` 仅 bug_root_cause 调 `_changed_files`、`:355-358` check 失败 skipped。
- hop16 据此在 `$env:TEMP` 创建 `mempipe-hop16-loop.ps1` 循环护栏脚本，按 Counts 停滞判定 written=0 后结束循环。

<!-- MEMORY_FIELDS
{
  "category": "tools",
  "name": "extract_decisions",
  "source_extraction_id": "7e4d8e6b9d0940b483aaccd14ce83e22",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->