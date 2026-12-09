# 家园区C端须知来源映射
记录 zhi2-mobile-shimin（家园区市民C端）中表决、选举、倡议、民意调查、安全五类须知的本地代码与接口来源。

## 本地硬编码
- 决策须知/选举须知/表决须知三者正文相同，硬编码于 `src/pages-decision/components/index.vue:114` 的 `content` 常量（114-135 行），由 `rich-text :nodes="content"` 渲染并含 `<br>` 换行。
- 正文四节：一、决策方式（通过"家园区"线上决策）；二、决策时间（发起人设定的表决发起至截止时间）；三、投票细则（依据《民法典物权编》2021-01-01施行、国务院《物业管理条例》、《江苏省物业管理条例》，共7条）；四、注意事项（5条）。
- 表决须知即决策投票前须知，点击"去表决"时 `goForm → openModal` 触发（index.vue:207-213）；弹窗需滑到底部才能点"我已阅读并了解"。
- 安全须知：标题与弹窗逻辑写死于 `src/pages/home.vue:27`，首次进入弹出，会话内仅显示一次（`app.safetyNoticeShown`）。

## 接口返回
- 民意调查须知：`src/pages-survey/cover.vue:70` → `SmQuestionnaireDescriptionApp.description`。
- 倡议须知：代码中不存在该须知弹窗；"倡议说明"来自接口 `SmSuggestLaunchDetail.sugEplain`（`src/pages-suggest/detail.vue:115`），属接口字段而非本地须知。

## 关键机制
- `index.vue:142` 的 `typeLabel` 仅两种取值：`decision` → "决策"、其他 → "选举"。
- 弹窗标题渲染为 `{{ typeLabel }}须知`（index.vue:74），实际显示"决策须知"与"选举须知"，正文共用同一份 `content`。
- 倡议模块 `src/pages-suggest/` 无须知弹窗；两个 `zs-modal` 是详情/响应页输入撤回原因的"提示"（detail.vue:71、response.vue:119）。
- 排查用字节级 `grep -rl` 覆盖全部 `.vue/.js/.ts/.json`，确认全项目仅 4 个文件含"须知"；`iconv` 检测不可靠（UTF-8 误报），254 个跳过文件为静态资源。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "shimin_notice_source",
  "source_extraction_id": "495c2955dd8d4a07afbe6cfe4908c247",
  "version": 1,
  "memory_type": "entities"
}
-->