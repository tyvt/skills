# Story1546 C-End Lease Contract（记录）
C-end rental filing interfaces and backend/frontend development for the story1546-fe-be-dev handoff chain.

## Goal And Scope
- Original user goal: "同步开始前后端开发" (synchronously start frontend and backend development).
- Acceptance: backend 7 compilation checks, frontend 12-page verification gate, and 3.1–3.11 interface integration.
- Remaining: deepen the C-end mine() endpoint, commit, and write results back to ZenTao with screenshots (no second ZenTao confirmation needed); new code changes still require the dsh-plan-gate workflow.

## Repositories And Deployment
- Main repo `D:/repository/苏州市房地产检测V3后端仓库` on `dev` (dirty=4, HEAD `0eb59b39e556`); backend worktree `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend` on `feature/story1546-cend` based on dev HEAD `3fa8caf0a1ef` (dirty=9).
- Frontend H5 repo `D:/repository/苏州市区租赁一件事H5`; handoff docs under `D:/plan/苏州市房地产检测V3后端仓库/`.
- Chain id `story1546-fe-be-dev` at hop44 with no maxHops; deployment uses nginx 8202, gateway 8080, and presale/C-end 9213 (do not change nginx outside the panel).

## Isolation-Key Decision
- Never use `CREATE_USER` as the C-end isolation key: `DefaultFieldAutoFillHandler.java:36-40` fills the userName string, not userId, and is null without login.
- `LeaseContractCendController.currentUserId()` depends on `SecurityUtils.isLogin()` and is null without a token; `loginByTicket` is still a TODO mock (SSO not implemented).
- Use `APPLICANT_USER_ID` (needs a column via the hop38 JDBC precedent) or first ship "null means no filter, return all four-state statistics" so SSO can add isolation later.
- Design doc `story1546-C端接口设计.md:83/103/161` requires APPLICANT_USER_ID isolation and NOT_FOUND for no-permission cases.

## Data And Pitfalls
- DBX `d4e4e9b7-06e4-4487-b8bf-4c4270255c61`, schema `ZHISHU_PRESALE`, table `T_LEASE_CONTRACT` has APPLICANT_TYPE but no APPLICANT_USER_ID; samples: id `2109628820558536706` (BIZ_STATE=2), draft `2130823810067054593` (BIZ_STATE=0).
- `LeaseContract.java:225` has applicantType but needs applicantUserId; `mine()` at `LeaseContractCendController.java:137-149` is still an empty stub.
- Never run DDL via dbx_query/dbx_execute_batch/dbx_execute_and_show (all SQL_BLOCKED); add columns via JDBC with DmJdbcDriver18-8.1.3.62.jar and Nacos credentials; APPLICANT_TYPE was added in hop38, do not re-add.
- Do not search for auth/token (hop35 disproved) or retry the 3.4/3.11 1320 case (confirmed a non-defect); there is no disql and no Nacos on 8848.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "story1546_lease_contract",
  "source_extraction_id": "a3f413a344e4456180ff9bbab1037826",
  "version": 1,
  "memory_type": "entities"
}
-->