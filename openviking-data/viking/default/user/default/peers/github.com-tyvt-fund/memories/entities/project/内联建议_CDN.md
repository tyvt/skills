# 内联建议 CDN
fund 仓库的内联建议 CDN 工作将 `advice_engine.js` 嵌入生成的回测面板，并验证 ECharts 的 BootCDN 资源。

## 计划
- 计划文件是 `D:\plan\fund\20261207-1147-inline-advice-cdn.md`；orchestrator gate 要求在第一次写入之前提供 todo_write 列表。
- 计划审查通过，得分 88/100，approved_sha256 为 `9ab5d2300cffb9ea6194939046bba938d2d82356c0010539e1eceebbb60be7b7`，approved_version 为 1，且没有 P0 阻碍项。
- 审查者要求显式设置 `verify.kind=e2e+ui_screenshot`，对 `</script>`、`<!--` 和 `-->` 进行不区分大小写的检查，并提供生成输出与打补丁后产物之间的 diff。
- 用户选择了推荐的确认选项；随后助手更新了计划状态并开始代码更改。

## 已验证事实
- 一个可用的 ECharts 5.6.0 资源是 `https://cdn.bootcdn.net/ajax/libs/echarts/5.6.0/echarts.min.js`，HTTP 200。
- `https://www.bootcdn.cn/ajax/libs/echarts/5.6.0/echarts.min.js` 和 `https://cdn.bootcdn.net/ajax/libs/echarts/5.5.1/echarts.min.js` 返回 404；`www.bootcdn.cn` 是该站点，而不是该路径下可用的资源主机。
- `DATA_SOURCES.md:179` 已从 jsDelivr URL 更新为 `https://cdn.bootcdn.net/ajax/libs/echarts/5.6.0/echarts.min.js`，并且 BootCDN script tag 在 `backtest_html.py` 中替换了 jsDelivr tag。

## 实现状态
- 在 2026-12-07，`backtest_html.py` 在实现期间成功更新了三次。
- 创建了位于 `C:\Users\Administrator\AppData\Local\Temp\patch_inline_advice.py` 的临时 patch script，然后用 10,003 个 JavaScript 字符对 `output\backtest\trade_inception_present.html` 打了补丁。
- 文档更新、静态检查（`py_compile`、`node --check`、grep 残留外部链接）和 agent-browser 截图验证均在用户确认下通过；该工作于 2026-12-07 以 `7688e99` 提交（参见 `inline_advice_commit` 事件）。仅包含 2 个 tracked files，且 commit 未被 push。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "inline_advice_cdn",
  "source_extraction_id": "1847f79994164238becc22722987b4e6",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->