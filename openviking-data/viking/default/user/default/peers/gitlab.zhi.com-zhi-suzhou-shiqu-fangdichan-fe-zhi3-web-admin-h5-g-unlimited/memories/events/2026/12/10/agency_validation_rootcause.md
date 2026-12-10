# Summary
On 2026-12-10, investigation of the B-end agency basic information edit page identified that toB/agencyRecord/detail.vue validates legalPersonPhone with pattern: this.patterns.contactPhone and does not skip validation for masked original values, unlike the change detail page.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...257:         legalPersonPhone: [
258:           { required: true, message: '法定代表人联系电话不能为空', trigger: ['blur'] },
259:           { pattern: this.patterns.contactPhone, message: '请输入正确的联系电话', trigger: ['blur'] }
260:         ],
261:         // 管理员信息只读展示，不做必填校验（变更走「管理员维护-变更」）
262:         officePhone: [{ pattern: this.patterns....
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 已定位根因：`toB/agencyRecord/detail.vue` 的 `legalPersonPhone` 仍用 `pattern: this.patterns.contactPhone`，未像变更页那样对脱敏原值跳过校验。

<!-- MEMORY_FIELDS
{
  "event_name": "agency_validation_rootcause",
  "goal": "Find edit validation failure cause",
  "summary": "On 2026-12-10, investigation of the B-end agency basic information edit page identified that toB/agencyRecord/detail.vue validates legalPersonPhone with pattern: this.patterns.contactPhone and does not skip validation for masked original values, unlike the change detail page.",
  "ranges": "115-117,125",
  "source_extraction_id": "8e59cdf48dea44f28578ef4bc26831a5",
  "version": 1,
  "memory_type": "events"
}
-->