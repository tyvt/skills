# 汛中巡检紧急求救提交 eventId 透传修复
禅道 bug7236 中工作台汛中巡检紧急求救提交报「请选择预警事项」，需自动补充汛中巡检所选的预警事项。

## 问题根因
- 求救提交未透传汛中巡检所选预警事项对应的 eventId，后端校验缺少 eventId 时报「请选择预警事项」。

## 修复方案
- src/pages/rescue/index.vue 的 submit 透传 eventId。
- src/stores/flood.ts 的 payload 携带 eventId。
- 新增 E2E spec 与 playwright.bug7236.config.ts 覆盖该场景。

## 验证与归属
- 基线/改后 bun run build:h5 均 EXIT=0，E2E 2 passed；实机截图入会话并经用户确认。
- commit bf302e6 已推送 origin/dev；禅道 bug7236 resolved/fixed，comment 附图 fileID=25603。
- ESLint 未执行：本仓未装 eslint 且 npx 无包，由 build+E2E 覆盖。
- 来源会话 2026-12-03，chain_id=bug7236-rescue-eventid 第 1 跳完成并终止。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "rescue_eventid_passthrough",
  "source_extraction_id": "ac41ec108c744754b9a4fbe96f6e27b0",
  "version": 1,
  "memory_type": "entities"
}
-->