# 摘要
# verification_gate
DSH orchestrator verification-gate requires plans to include a verification scheme and grok-level sign-off before commit/push; the orchestrator side landed on 2026-11-14.

## Requirements and file roles
- The 2026-11-14 user requirement is that plans must include a verification scheme: frontend to e2e, UI to screenshot, pure logic to unit test; a task ends only after a grok-level model checks results and passes before commit/push.
- workdir/_review.json is the repo-root verification gate file with schema {verified, session_id, run_ts, paths[], content_sha, reason, gaps[]}; it is written by verify.py and read by the plan-gate git-write guard.
- .plan/_review.json is the E2 plan-review guard file with schema entries[]; it is read by plan-gate checkReviewState and is unrelated to the verification gate.

## Orchestrator implementation
- verify.py compute_content_sha parses git status --short -z and hashes fixed paths[] bytes (rename keeps new, delete uses a sentinel, _review.json itself is excluded) to avoid hash mismatch after commit clears status.
- config.yaml added a verifier pool with grok-4.7@256k as primary and workbuddy/deepseek-v4.1-flash as fallback; failover was verified by monkeypatching grok 502 and receiving valid JSON from the fallback.
- graph.py PLANNER_SYSTEM rule 4 requires change steps to include verify; node_verify was added; summarize now connects to node_verify then END; evidence is aggregated per run into evidence_pool.
- api.py _PLAN_REVIEW_SYSTEM requires a verification scheme (missing/contradictory is P0); run_full succeeded = base_ok and verified; workdir/_review.json is always written; verifier infra failure maps to status=error and ok=business_ok.
- orchestrator/lib/index.js renders Verification: PASS/FAIL and a gaps section.

## Verification and status
- test_verify_gate_p0.py was added with 14 cases and 8 affected old test stubs were fixed; all 159 orchestrator tests passed.
- Design doc orchestrator-verification-gate-20261114.md was reviewed by grok-4.7 for 5 rounds, all P0 items were merged, and it was approved and human_confirmed.
- Handoff doc dsh/langgraph-orchestrator/docs/verify-gate-next-round-handoff.md has step 6 for the plan-gate commit/push interception manual; orchestrator code was committed as 03b35a14 ("orchestrator: add verification gate").
- Known risk: .plan/_review.json is shared across sessions, and concurrent plan_review contention caused 120s stalls observed on 2026-11-14 with the cost-bloat-optimization-20261114 session.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "mechanism",
  "name": "verification_gate",
  "source_extraction_id": "4b8a2714097a455e8a72af1bcb3cd2f2",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "source_extraction_ids": [
    "332e369bf5ca4911a5443bdf9f79858a",
    "59ba77e834ba48e29c1af7eb9003e38a"
  ],
  "memory_type": "entities"
}
-->