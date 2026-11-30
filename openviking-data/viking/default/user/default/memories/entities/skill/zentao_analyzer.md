---
audit_status: valid
last_checked: 2026-11-29T11:43:02+08:00
verdict_note: 记忆描述 zentao-analyzer 技能的 REAL 数据查询/阻塞项等规则，与 skills 目录成本计量及技能文档记录现状一致，无相互矛盾证据。
---
# zentao-analyzer
A DSH skill for root-cause analysis of Zentao bugs.

## Root Cause Workflow
- Root-cause order: symptoms, then query real data first, then read code; from 2026-11-11 rule 5 became a blocking item requiring one real data query (schema or sample row, such as ALL_TAB_COLUMNS plus a fixed one-row sample SQL, see references/dbx.md) before code reading.
- From 2026-11-24, codeerror-class UI bugs must first be reproduced in the target environment with agent-browser before writing a fix plan; when zt_action has no comments, read zt_bug.steps in chunks and attachment screenshots to assist locating; codeimprovement-class bugs have no mandatory reproduction and may use attachment screenshots directly as evidence.
- From 2026-11-27, when a resolved bug is reactivated, first read new comments to confirm why the old fix failed, then check the target file's git history to locate the commit that reintroduced the issue; if the original fix already has a recovery mechanism (such as syncSelectedHouseHighlight), prefer reusing it over creating a new solution.

## Environment And Tool Operations
- Screenshots are downloaded by a cache script to `D:\禅道附件\bug\<bugID>\`; the DBX connection name is 新禅道, with tool parameters sql and connection_id/connection_name; on 2026-11-26, when querying Zentao bugs via DBX, zt_action and zt_bug have different column names, so describe both tables before querying.
- On 2026-11-25, when target-environment login reproduction was limited (captcha arithmetic question, login POST not firing), record 登录失败 as reproduction-failure exit; per the skill this is non-blocking and switches to code plus screenshot evidence; on 2026-11-26, devel-type tasks (not bugs) need no browser reproduction, Zentao tasks are located via `index.php?m=task&f=view&id=<id>`, query zt_task and zt_action comments, and the task table has no steps column.
- On 2026-11-24, line-number scripts editing large files easily introduce syntax errors (duplicate methods/items, missing parentheses); after restoring the file, precise string replacement plus assertions is more robust; file indentation is 20 spaces, not 21, and block insertion must consume the anchor line or it loops forever. On 2026-11-26, the full task workflow includes a plan file, todo checklist gate, plan review scoring, user confirmation (approved_sha256), implementation, build, frontend verification gate (with timestamped screenshot evidence), and Zentao writeback.
- On 2026-11-26 browser reproduction, the covered warning where `data-testid="login-submit"` is covered by a span can be bypassed by clicking directly via JS; sidebar collapse/expand uses `.hamburger-svg`; the registry's `frontend_url` may be stale, so the actual service port must be probed separately. Screenshot visual recognition may misread title occlusion, so precisely crop the original image to verify; when element DOM geometry shows no overlap, investigate the parent container's fixed height/overflow instead.
- On 2026-11-30, agent-browser CLI process hangs after command output (browser kept alive via CDP), and `timeout` kills the process before output flush; switch to running commands in the background and collecting output with job_output to keep the browser alive; after mistakenly killing the browser process tree, reopen the session; in another session all commands silently exit 0 with no screenshots produced, judged as the tool being unavailable, so per the verification gate do not commit/push/Zentao-writeback.

## Cost Handoff
- On 2026-11-30 P0 cost handoff boundary: capture the exact time, write a 9-section handoff document, recompute the new DTSTART, schedule the next hop about 15 seconds later, verify the new session appears at the top of the DSH session list, then stop the current session.

## Relations
- Part of the same batch of cost-reduction optimization as dsh-cost-meter and agent-cost-hygiene.

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "zentao_analyzer",
  "source_extraction_id": "76238a3620394a90b810327f99666c21",
  "version": 11,
  "memory_type": "entities"
}
-->