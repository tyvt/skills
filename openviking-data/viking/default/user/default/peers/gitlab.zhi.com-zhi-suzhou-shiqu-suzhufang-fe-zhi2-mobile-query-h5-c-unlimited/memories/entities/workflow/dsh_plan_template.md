# DSH Plan Template（记录）
The DSH plan template at `D:\plan\TEMPLATE.md` defines the required plan document structure before coding or style changes.

## Front Matter
- Front matter fields are `status: draft`, `human_confirmed: false`, `risk: low`, `review_override: false`, and `session: <sessionId>`.
- The title field uses `<一句话任务名>` and the H1 uses `<任务标题>`.

## Required Sections
- Section 1 前因后果 records task/bug background, symptom, root cause, and why the work is needed in one sentence.
- Section 2 已核验事实 requires every entry to include `file:line` evidence and forbids unsupported entries.
- Section 3 实施方案 is a step table with columns 步骤, 落点文件:函数, 改动, and 验证.
- Section 4 风险与回滚 is a risk table with 风险, 缓解, and 回滚/开关.
- Section 5 验证计划 requires unit tests, selftest, static checks, "未执行" for unrun checks, and quantified acceptance criteria when available.

## Frontend Gate
- Frontend UI/page/style/interaction tasks require agent-browser real-device verification plus screen recording or screenshot evidence.
- The user must confirm passing verification before submitting/pushing to git or writing back to ZenTao; submission questions must not be raised during plan confirmation.

## Scope
- Section 6 范围 lists involved plugins/files and explicitly states what will not be done.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "workflow",
  "name": "dsh_plan_template",
  "source_extraction_id": "0986387b88864528bc28e564b91679e1",
  "version": 1,
  "memory_type": "entities"
}
-->