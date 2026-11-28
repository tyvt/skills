---
audit_status: invalid
last_checked: 2026-11-28T22:50:12+08:00
verdict_note: 记忆所指 src/components/Map/index.vue 不存在；getProjectNameLabelWidth 实际位于 benefit/statisticsMap/components/map.vue，涉及文件路径与描述不符，判无效。
---
- `src/components/Map/index.vue` 的 `doMapMark()` 将 TMap.LabelStyle 固定 `width:140` 改为 `getProjectNameLabelWidth()` 动态计算（`56+text.length*12`，限制 `128~260`）避免遮挡溢出。
- 验证证据：extracted source=cursor session=1cb883d4-8750-4517-a22e-737c45bc8eab；涉及文件：src/components/Map/index.vue；来源会话：1cb883d4-8750-4517-a22e-737c45bc8eab

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "TMap标签宽度动态估算",
  "source_extraction_id": "521472eab75e4ad389f3eebfdb229651",
  "version": 1,
  "memory_type": "preferences"
}
-->