# plan template（实体记录）
`D:\plan\TEMPLATE.md` is the plan document template used for Suzhou Real Estate Monitoring V3 work in this workspace.

## Required Sections
- Plans require front matter with `status`, `human_confirmed`, `risk`, `review_override`, `session`, and `title`.
- Required sections are "一、前因后果", "二、已核验事实", "三、实施方案（分步）", "四、风险与回滚", "五、验证计划", and "六、范围".
- "已核验事实" requires every item to cite file:line evidence and forbids unsupported entries.

## Validation Rules
- Frontend UI, page, style, or interaction tasks require agent-browser real-device verification plus recording or screenshot evidence.
- User confirmation must happen before committing or pushing to git or writing back to ZenTao when a link exists.
- Commit-related questions must not be raised in the plan confirmation round.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "project_rule",
  "name": "plan_template",
  "source_extraction_id": "ee2748f3607c46138df78963bdac38a4",
  "version": 1,
  "memory_type": "entities"
}
-->