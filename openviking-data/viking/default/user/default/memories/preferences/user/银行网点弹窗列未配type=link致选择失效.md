---
audit_status: valid
last_checked: 2026-11-29T17:21:20+08:00
verdict_note: 苏州V3 存在 YhwdDialog.vue 且大量 zs-table-column type="link" -function 用法，与记忆一致
---
- 银行网点弹窗（BranchOneDialog.vue、YhwdDialog.vue）表格「网点名称」「联行名称」「联行号」列使用 type="link" :function 回调而非 :index 绑定事件
- onOpen() 在 getList() 前设置 defalutStr 以正确回填银行编码，调整赋值顺序
- 验证证据：src=苏州市房地产监测V3/087.md；来源会话：a2fde687-3089-488b-83f1-704448411d98

## 验证与归属
- 所属项目：苏州市房地产监测V3
- 验证证据：extracted source=cursor project=苏州市房地产监测V3

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "银行网点弹窗列未配type=link致选择失效",
  "source_extraction_id": "416326e03e7e457281311354c8cfc876",
  "version": 1,
  "memory_type": "preferences"
}
-->