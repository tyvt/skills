# agent-browser 验证的 mock 注入与 DOM 交互技巧
用 agent-browser 做前端实机验证时，注入 mock 数据、操作 Vue 自定义组件与截图归档的实用技巧。

## 网络 mock
- `network route <url> --body <json>` 可直接注入接口响应（如 code 200 + data 含 min/max），绕过需 token 才取真实数据的限制；适合真实数据缺失或请求失败的验证场景。
- 本例 mock `GET /autonomy/AppDecision/{decisionId}`，注入 min=3/max=5 后组件成功渲染「3~5位」区间；注入前先清理旧 route。
- hash 路由下 CLI 报「file not found」只要页面正常渲染即为无害伪影。

## Vue 组件交互
- Vue 自定义组件（如 ZsCheckbox）的点击处理器在 `.checkbox-label-container` 而非外层 `.checkbox-item`；对外层 wrapper 调原生 `.click()` 不触发 v-model，须直接点 label container。
- uni-app 自定义组件的候选项可能不出现在 snapshot refs 中，需用 eval 定位精确 clickable target。
- 复杂 JS（含箭头函数）内联 eval 会被 shell 改写导致语法错误，改用 `eval --stdin` + heredoc 传入。

## 截图归档
- 截图存到 `$env:TEMP` 稳定路径，命名含业务标识与 `YYYYMMDD-HHMMSS` 时间戳，产出后用 read_image 自检有效非空。
- 呈现给验证门的图片路径格式五项自检：尖括号包裹、无反斜杠、`.png` 后缀、时间戳格式、`/Temp/` 路径。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "agent-browser验证注入技巧",
  "source_extraction_id": "dae0d27cec8949adbc1630c38e437877",
  "version": 1,
  "memory_type": "entities"
}
-->