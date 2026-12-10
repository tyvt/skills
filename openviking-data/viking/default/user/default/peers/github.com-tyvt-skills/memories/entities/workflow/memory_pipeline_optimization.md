# Memory Pipeline Optimization（记录）


# Memory Pipeline Optimization
A durable card for the 2026-12-10 memory-pipeline optimization plan, approved design, implementation state, validation, and write precedents.

## Approval And Context
- On 2026-12-10, the optimization plan was approved with session_id=session-a43cc2b1-add8-4b66-94df-74843c1a6a4d, workdir=D:/repository/skills, human_confirmed=true, review_verdict=pass, review_score=88, and approved_sha256=bfa1863da810f0c1854039064c567057fc257233f9a5eeb514bda8ddbdd5f49a.
- Background: three category extensions landed and passed single-repository validation in commit `6ff2471fd`; before the 141-repository batch, the plan required fixing write timeout handling, adding a lightweight root-cause diff signal, and enabling small-batch category validation.
- Approved constraints: decision `dedup_key`, `URI_PREFIX`, `done_sha`, `decisions`, and output remain byte-for-byte unchanged; existing 405 decision memories were not to be retrofitted without separate confirmation.
- Earlier category-extension plan used session-b3a2a0d6-be93-4b77-8a2c-5bc05887251c, file `D:/plan/skills/session-b3a2a0d6-be93-4b77-8a2c-5bc05887251c.md`, verdict pass, score 82, human confirmed, and extended the pipeline to bug_fix, bug_root_cause, config, and deploy_env.
- Worktree history: in `D:/repository/skills-extract-categories-wt-20261210/scripts/memory-pipeline/`, an edit gate required a todo_write plan (4 pending, 1 in progress, 1 completed); `_state_load` category-state-key change was applied; next planned edit was `make_memory` with optional category fields.

## Design
- Root-cause signal: limited to `bug_root_cause`; `git show --stat --format=` supplies `changed_files` frontmatter with at most 12 paths, rename parsing takes the right side, paths with spaces are preserved, and merge commits or git/encoding failures fall back to an empty list with a stderr warning.
- `--cat` filter: comma-separated `bug_fix`, `bug_root_cause`, `config`, `deploy_env`, and `decision`; whitelist validation; `cats_filter` used on both paths; decision writes skipped when only categories are listed; defaults to all categories; category list printed under `--check`.
- Approved selftests covered `_changed_files` parsing, `--cat` whitelist validation, `cats_filter` assertions for decision/category paths, `verify_written` failure injection with retry and `verify_failed` assertions, and unchanged decision-key assertions.
- Optimized write path bypasses `memory_store` session extraction and writes OpenViking directly via `write_memory.py`'s `URI_PREFIX` under `entities/decisions/`; `_write_with_retry` removes `--wait`, retries only real `RuntimeError`, treats `TimeoutExpired` as pending for `verify_written` in batches of at most 20 URIs, records unresolved URIs as `verify_failed`, does not silently swallow failures, and leaves `write_memory.py`'s default decision path unchanged.
- Decision priority keeps `is_decision()` commits on the unchanged decision path; only non-decisions are category-classified; category keys are `{cat}:{ck}` in separate state keys while decision dedup_key/URI_PREFIX/done_sha/decisions remain byte-identical.

## Validation
- By 2026-12-10, the inspected script defined `_changed_files`, `verify_written`, optional `changed_files` in `make_memory`, `_write_with_retry` without `--wait`, and `cats_filter`; validation and small-batch checks were completed.
- py_compile and selftest passed, including v3 rename, whitelist, cats dual-path, pending, timeout, readback, and failure-injection stubs; invalid `--cat bogus` exited 2 with the allowed category list.
- Small-batch `bug_root_cause` validation wrote 1 memory for estate-manage/data-property with verify_failed=0, wrote none for estate-manage-v3 with zero candidates and written=0; readback confirmed `changed_files` frontmatter for `estate-manage/data-property-2aea534b-bug_root_cause`, dedup_key `bug_root_cause:b73f263dc88eef5f`, commit `2aea534bb45a548561ea45a4368f2577661ac89b`, created 2026-03-05, covering `.../zhishu/maintenance/common/utils/RLockUtil.java`.
- `memory_audit.py stats`: total=6241, checked=5586, coverage_pct=89.5, invalid=0, unchecked=655, invalid_date=0; offline counts over 141 repositories: decision=1934, bug_fix=7232, config=2193, deploy_env=697, and bug_root_cause=36, from a temporary script importing modules, stubbing `ov`, and reading git logs.
- `ov search` was unavailable due to LiteLLM/Ollama HTTP 500; OpenViking at `127.0.0.1:1933` transiently dropped then recovered with `/health` ok and version `0.5.5`; stalled `config --dry-run` was killed per the no-slow-dry-run rule.

## Commits And Precedents
- Code changes were committed and pushed to Git; memory bodies were written to OpenViking.
- On 2026-12-10, optimized `extract_decisions.py` was committed as `c93b060cf82ee47d98764292d80048d04a10e511` with message `feat(memory-pipeline): 去 --wait 假超时 + 根因文件列表信号 + --cat 按类过滤` and pushed to `origin/main` with LOCAL=REMOTE and MATCH=True.
- Only `extract_decisions.py` was staged; the diff was 182 insertions and 13 deletions, the decision path was structurally unchanged, zero NUL bytes were present, and todos ended at 0 pending / 0 in progress / 6 completed.
- Validation plan required py_compile plus `--selftest`, small `estate-manage-v3 --cat bug_root_cause --limit 3` run with changed_files/root-location checks, `verify_written` readback of batch URIs, `config --dry-run` spot check, invalid `--cat` rejection, `memory_audit.py stats` without regression, and staged commit/push of only `extract_decisions.py` with `GIT_EDITOR=true`, `git push -q origin main`, and `ls-remote` 验证; build and frontend checks were not applicable.


<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "memory_pipeline_optimization",
  "source_extraction_id": "0ca3b7d830ca469e8720e51bf5b85c13",
  "peer_id": "github.com-tyvt-skills",
  "version": 5,
  "memory_type": "entities"
}
-->