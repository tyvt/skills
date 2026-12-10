---
audit_status: valid
last_checked: 2026-11-28T08:13:25+08:00
verdict_note: getUpdateTimeSelectableBounds/isUpdateTimeDayDisabled/_updateTimePickAnchor/validateUpdateTimeRange 均命中真实代码(苏住房G companyListQuery.js等)，描述与代码一致。
---

- 通过 companyListQuery.js 中的 getUpdateTimeSelectableBounds，将更新时间日期选择器的可选范围限制为从今天起往后两个自然年。
- isUpdateTimeDayDisabled 允许从锚点 ±2 年内的第二天开始选择；原有的固定 `day < anchor` 起始逻辑已废弃。
- 当范围校验失败时，validateUpdateTimeRange 会清除 _updateTimePickAnchor。


<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "update_time_picker",
  "source_extraction_id": "7072da725d544d60a6ec2ce79757e096",
  "version": 1,
  "memory_type": "preferences"
}
-->