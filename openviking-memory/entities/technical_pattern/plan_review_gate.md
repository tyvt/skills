# Pre-Edit Plan Gate and Review Process
In the DSH harness environment, any coding or styling change must be listed in a plan with todo_write and pass review and manual confirmation before code is changed.

## Hard Gate Rules
- Coding or styling changes must be planned with todo_write before being written to disk; otherwise orchestrator-gate/build-gate blocks them.
- The rule applies to every project and any cwd before the first change is landed.
- Multi-step changes must mark todos as in_progress/pending and be executed step by step.
- If only plan documents under D:\plan are changed and project code is untouched, the build baseline may be established before implementation starts.

## Review And Confirmation Process
- Plans are submitted through plan_path instead of manually typing the body; the reviewer model is workbuddy/hy4flash-free.
- The review returns verdict, score, issues/suggestions, and binds approved_sha256 and approved_version.
- On REJECT, only P0 issues must be fixed for approval; P1/P2 issues may be handled during implementation, and the plan must be resubmitted after fixes.
- After approval, manual confirmation through plan_confirm with "Confirm Implementation" is required before code can be changed.
- Baseline checks before implementation require PY_EXIT=0, NODE_EXIT=0, and zero pre-existing errors.

## Scope
- This process was fully exercised on 2026-12-07 in the investment push project plan fund/session-c34f6d7d19f8.md.
- The involved directories are D:\plan\fund for plan documents and D:\repository\fund for project code.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "plan_review_gate",
  "source_extraction_ids": [
    "a261f5a1b1ea4bd58c73050bff8d7e0c",
    "bfc3bc66721542248212f9872a006b0d"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->