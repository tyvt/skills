# Fund Workflow Constraints
The fund workflow constraints define approved planning, frontend verification, and tool-use boundaries for work on the fund repository.

## Planning And Approval
- Any edit or write requires an approved and `human_confirmed` plan; plans go in `D:/plan/fund/`, not workspace `.plan`; `plan_review` uses `plan_path`, and old sha `153128ccd0...` is invalid.
- `D:/plan/TEMPLATE.md` uses frontmatter `status: draft`, `human_confirmed: false`, `risk: low`, `review_override: false`, `session`, and `title`, followed by sections for background, evidence, implementation steps, risk/rollback, verification, and scope.
- Frontend verification requires real agent-browser validation plus screenshot evidence in the session with present, absolute forward-slash paths and user confirmation before any commit or push; no commit is allowed without that confirmation.
- The user explicitly rejected historical date semantics, including taking `涨跌幅` from a previous year and applying buy amounts or multiples to all indices.

## Tool Use And Artifact Handling
- Avoid full-repository grep and whole-file reads; `output/backtest/trade_inception_present.html` is about 1.1 MB, so use narrow grep or offset/limit reads.
- `agent-browser screenshot` with a relative path resolves under the workdir; generate the screenshot inside the project and move it to `$env:TEMP`, or cd to TEMP and use an absolute path.
- Submission questions must not be raised during the plan-confirmation round; frontend plans must state agent-browser evidence and user confirmation before submitting or pushing.


<!-- MEMORY_FIELDS
{
  "category": "project_constraints",
  "name": "fund_workflow_constraints",
  "peer_id": "github.com-tyvt-fund",
  "source_extraction_id": "5041107f8a6541a483f48814d65cbed4",
  "version": 3,
  "memory_type": "entities"
}
-->