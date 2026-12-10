# 摘要
# plan_review_chain
DSH orchestrator's multi-step plan approval chain is required by the dsh/AGENTS.md "Plan Review" section.

## Trigger and structure
- op=plan_review is now a dedicated jsonbridge.py op with stdin enum full|tool|list|plan_review, plan (Markdown plan body), and context (task background); this supersedes the earlier claim that only full|tool|list existed and there was no plan_review op.
- jsonbridge.py:66-74 routes op=plan_review to api.run_plan_review(plan, context, cfg, session_id, plan_path); the planner remains pure-text without disk access, so plan text must still be supplied inline.
- Inline plans over api.py:299 PLAN_REVIEW_CLIP_CHARS trigger "plan exceeds review size limit" and orchestration failure; normal-size plans or direct `python -m src.jsonbridge` work.
- planner produces the initial plan; historically the workbuddy/deepseek-v4.1-flash planner pool had a single-point failure with retries of about 100s x2 before degrading to glm-5.3-flash.
- plan_reviewer reviews the plan; as of 2026-11-13 19:38 its pool was cursor/grok-4.7@256k -> workbuddy/deepseek-v4.1-flash -> auto/deepseek-v4.1-flash with max_tokens:8192 and timeout:300, while glm-5.3-flash produced the final summary.

## Pools and validation
- planner pool was changed on 2026-11-13 to codex/gpt-6-luna -> gpt-5.6-luna -> deepseek-v4.1-flash; gpt-6-luna primary was effective and live-validated as `plan via codex/gpt-6-luna`.
- planner has a one-step aggregation constraint and a smoke test verified one-step output; the remaining monitor is to trigger retest if planner drifts to "plan contains nonexistent tools".
- security_guard uses only workbuddy/deepseek-v4.1-flash and is fail-closed.
- After the 2026-11-13 restart, the plan_reviewer primary cursor/grok-4.7@256k was confirmed; real end-to-end plan_review used grok-4.7@256k with verdict PASS and route 1.00.

## Latency and reliability
- Steps usually take 20-70s and the full chain 1-3min; historical .costs.jsonl records are mostly ok:true.
- grok baseline overhead is about 11x deepseek (one-word reply 15.1s vs 1.4s), scales linearly with tokens (large plan 173.8s ~ 11ms/token), and never failed.
- Aggregated history (75 sessions of cost logs): grok had 8 calls, 8 successes, 0 failures (29.7s-173.8s); deepseek family had 72 calls, all successful.
- The 2026-11-12 10 plan_review failures (model=null, ok=false) were caused by max_tokens:2048 exhausting DeepSeek reasoning and producing a 502 empty reply; raising max_tokens to 8192 on 2026-11-13 fixed it, with zero failures on 2026-11-13.

## User decisions
- "grok timeout/no response" feedback was high latency misread as silence, not a reliability failure; on 2026-11-13 the user decided to keep grok first.
- On 2026-11-14 the user audit misjudged grok as disabled (about 1.1 tok/s and stopped); config.yaml:159-162 confirmed grok was the intentional 2026-11-13 controller-bench primary (route 1.00, total score 0.90, highest), not config drift.
- The user explicitly said "grok review is still needed"; the same-day optimization kept grok first and left the model pool unchanged.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "mechanism",
  "name": "plan_review_chain",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "332e369bf5ca4911a5443bdf9f79858a",
    "59ba77e834ba48e29c1af7eb9003e38a"
  ],
  "source_extraction_id": "a2db3a6730df41a3af43f4122e55dcfb",
  "version": 8,
  "memory_type": "entities"
}
-->