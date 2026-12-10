# 记录 FormInput fitContent Bug（记录）

---
audit_status: valid
last_checked: 2026-11-28T17:03:28+08:00
verdict_note: 苏州市房地产监测V3 formInput.vue 含 fitContent/clientWidth/inputWrap，宽度测量修复属实
---
# FormInput fitContent Bug
FormInput misreads $el when fitContent is not true, causing Vue warning; fix measures width only when fitContent true.

## Problem
- FormInput triggered Vue warning by accessing `$el` when `fitContent` was not true

## Fix
- Only measure width when `fitContent` is true
- Read `clientWidth` via outer `span` `inputWrap` ref to avoid unmounted access

## Attribution
- Source session: b7e96737-7bf9-4f61-9517-70baf4f0966c
- Project: 苏州市房地产监测V3
- Files: contract/components/formInput.vue, hashTitle.vue, chapter2.vue, formComp.js, originalTip.vue, contractContent.vue, chapter3.vue, index.vue

## 验证与归属
- 所属项目：苏州市房地产监测V3
- 验证证据：extracted source=cursor project=苏州市房地产监测V3
- 来源会话：b7e96737-7bf9-4f61-9517-70baf4f0966c

<!-- MEMORY_FIELDS
{
  "category": "bug_fix",
  "name": "form_input_fit_content",
  "source_extraction_id": "6c363dc7a77448a1a17cc850c32df4b1",
  "version": 1,
  "memory_type": "entities"
}
-->