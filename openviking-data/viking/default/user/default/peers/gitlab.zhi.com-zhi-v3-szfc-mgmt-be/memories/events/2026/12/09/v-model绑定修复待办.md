# Summary
交接记录列出 P0 待办：按定位行号把 `v-model` 从 input 闭合 `>` 后移入 `<input ...>` 标签内并紧邻 `>` 之前，随后执行 `build:h5`（EXIT=0），用 `set viewport 390 844 --session <s>`、`?cb=<随机>#/...` 与 `reload` 重截 12 页，拼图 present、正斜杠 `$env:TEMP` 图内嵌、`read_image`/`analyze_image` 自检后，通过 `ask_user_question` 等待用户确认。
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...xxx"` 从 `>` 之后移入 `<input ...>` 标签内（紧邻 `>` 之前）。
33 |
34 | ## 未完成
35 | 按优先级：
36 | 1. **【P0】修 7 处 v-model 字面量外露 + 重建验证门**：按第 6 节行号把 `v-model` 移入 input 标签内 → `build:h5`（EXIT=0）→ `set viewport 390 844` + `?cb=<随机>#/...` + `reload` 重截 12 页 → 拼图 present + 正斜杠 `$env:TEMP` 图内嵌 → `read_image`/`analyze_image` 自检 → `ask_user_question` 确认。**务必用 390×844 移动视口图；用户两次打回，须确认字面量外露已消失且布局还原**。用户确认前禁提交/推送/回写。
37 | 2. **修 toggle 展开缺口**：stepHouseInfo `verify-info-body` 保留 `class="hidden ....

<!-- MEMORY_FIELDS
{
  "event_name": "v-model绑定修复待办",
  "goal": "修复并重验",
  "summary": "交接记录列出 P0 待办：按定位行号把 `v-model` 从 input 闭合 `>` 后移入 `<input ...>` 标签内并紧邻 `>` 之前，随后执行 `build:h5`（EXIT=0），用 `set viewport 390 844 --session <s>`、`?cb=<随机>#/...` 与 `reload` 重截 12 页，拼图 present、正斜杠 `$env:TEMP` 图内嵌、`read_image`/`analyze_image` 自检后，通过 `ask_user_question` 等待用户确认。",
  "ranges": "7-9",
  "source_extraction_id": "2adfe846840c475382fe86b9051c8f9e",
  "version": 1,
  "memory_type": "events"
}
-->