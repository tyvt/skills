---
audit_status: valid
last_checked: 2026-11-29T02:44:58+08:00
verdict_note: 委托代售E2E的fixtures/entrust-sale-helpers.js存在，测试要求类记忆所涉文件与现状一致。
---
- 委托代售 E2E 委托期限日期选择当月单元格，避免面板不稳定
- E2E 中 textarea 填写方式需调整
- 楼幢批量删除按钮定位需与行内删除按钮区分
- 天印接口 createSignFlowByBizTemplate 返回 401 系环境账号未登录，与详情页布局改动无关
- 相关 E2E 维护文件：e2e/fixtures/entrust-sale-helpers.js 与 entrust-sale-real-api-flow.spec（来源：苏州市房地产监测V3/062.md）

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "委托代售E2E测试要求",
  "source_extraction_id": "15e73d7c490144d293af21898583d1ae",
  "version": 1,
  "memory_type": "preferences"
}
-->