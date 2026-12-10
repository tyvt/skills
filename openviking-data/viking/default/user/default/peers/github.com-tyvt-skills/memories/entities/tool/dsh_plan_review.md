# 摘要
# dsh plan_review
DSH orchestrator plan-review API invoked by orchestrate op=plan_review; the JS layer is dsh/orchestrator/lib/index.js, the Python bridge is dsh/langgraph-orchestrator/src/jsonbridge.py, plan parsing is in src/plan_versions.py, and validation spans JS -> jsonbridge -> plan_versions.

## Contract and validation
- Before the fix, plan_path-only requests were rejected by JS with "plan parameter required" and Python prepare did not read the file.
- After the fix, JS errors only when plan, plan_path, and delta are all empty and added validatePlanPath prechecks (relative to workdir, .plan/*.md, must exist).
- The Python bridge guard in jsonbridge.py:68-71 originally checked only plan/delta, blocking path-only requests with "plan or delta required"; on 2026-11-16 it was changed to include plan_path and say "plan or delta or plan_path required".
- Python prepare reads plan_path when text is empty and delta is absent; MAX_PLAN_CHARS=16000 mirrors api.PLAN_REVIEW_CLIP_CHARS.
- digest is computed after canonical_plan normalization (remove BOM, CRLF->LF) so file reads and inline text match; do not strip before digest.

## Delta record contract
- prepare supports delta reviews: base_sha/base_version must match the latest plan_sha256/version; delta must be a non-empty list of {old,new} dicts, each old matching the plan text exactly once; base fields without delta raise ValueError("base fields require delta").
- record rejects stale concurrent submissions with ValueError("review state changed during review; retry") if state changed after prepare; entries store schema_version=2, verdict, score, p0_count, round=len(same)+1 and mark earlier same-plan entries stale.
- api.run_plan_review(plan_markdown, task_context, config_path, session_id, plan_path, workdir, base_sha, base_version, delta) reuses a prior pass verdict when verdict=pass, the entry is not stale, and plan_sha256 matches.
- PLAN_REVIEW_SLIM extracts core sections with fail-safe fallback to the full plan.

## Verification and deployment
- On 2026-11-16, pytest had 34 passed (7 new cases and e2e run_plan_review(plan_path) returned pass), orchestrator selftest passed, and local commit 19616855 was created.
- ~/.dsh/orchestrator is a symlink to the repo; the running Web process held old JS and needed restart, while Python spawns a subprocess per call and reads jsonbridge.py live without restart.
- After the 2026-11-16 restart, live orchestrate with plan_path-only progressed through JS "plan parameter required" -> "plan or delta required" -> all guards and actually ran the plan_reviewer model; the ~120s pause was model wait, not validation failure.
- A direct jsonbridge probe (plan_path plus intentionally bad workdir) no longer reported a required-field error and reached resolve_plan with FileNotFoundError, proving the guard passed and the file read path worked.

## Operational notes
- Commits 19616855 (JS+prepare+tests) and 295dc63e (jsonbridge patch) were pushed to origin/main (99a0e514..295dc63e).
- Synchronous plan_review blocking (~120s host block) is P0-1(b), out of scope, and needs a separate async job plan.
- Plan documents are stored in the repo .plan/ directory with names such as cost-meter-inject-fix-20261116.md; the plan_reviewer model scores reviews and returns PASS/failure.
- On 2026-12-10, concurrent sessions writing the shared D:\plan\skills\_review.json caused repeated stale-state retry errors; api.py run directly raises ImportError (attempted relative import with no known parent package), so invoke it as a Python module.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "tool",
  "name": "dsh_plan_review",
  "source_extraction_id": "7636d9a2c8fe4ce7bacfce67f8a3b6f0",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "source_extraction_ids": [
    "332e369bf5ca4911a5443bdf9f79858a",
    "59ba77e834ba48e29c1af7eb9003e38a"
  ],
  "memory_type": "entities"
}
-->