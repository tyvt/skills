# Summary
On 2026-12-07, after HTTP verification of the fund backtest panel technically passed (protocol http:, cards:1, basis:7, live price line, screenshot saved at advice-verify-20261207-110753.png), the user rejected the static-server access method that required running serve_advice.bat and visiting http://localhost:8000/trade_inception_present.html, stating the browser can be authorized to read local SQLite files and selecting file-picker authorization. This overturned the approved plan's local-static-service acceptance criterion and meant a new plan was needed before committing.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 验证证据（http 路径，最终改动后重出）：

![验证证据](<C:/Users/Administrator/AppData/Local/Temp/advice-verify-20261207-110753.png>)

- 卡片渲染正常：`NDX 纳斯达克100 / 买入`，三条条件逐条展开，实时价 `盘中 26,895.39（-2.59%）` 由前端实时拉取。
- `eval` 确认：`protocol:"http:"`、`cards:1`、`basis:7`（7 指数 SQLite 基准齐全，卡随下拉重算）。
- 上一张被驳回的 `file://` 跨域截图未复用；本张为静态服务下新出。

请确认验证是否通过。
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"verify_confirm","selected":[],"custom":"浏览器禁止从 file:// 读取本地 SQLite；请双击 serve_advice.bat 后访问 http://localhost:8000/trade_inception_present.html\n我不接受这种访问方式，可以授权读取的"}]}
**assistant [peer=github.com-tyvt-fund]**: 用户驳回了验证，并提出了新要求：不接受"静态服务 + 访问 http"这种方式，认为浏览器可以授权读取本地文件。这是对已批准计划中"运行形态＝本地静态服务"这一验收口径的变更，超出了原计划范围。

我不能直接进入提交——需要先明确"授权读取"具体指哪种方式，才能决定改动方案（且很可能需要新计划）。
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"auth_method","selected":["文件选择器授权（推荐）"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "http_verification_rejected",
  "goal": "Reject static-server verification",
  "summary": "On 2026-12-07, after HTTP verification of the fund backtest panel technically passed (protocol http:, cards:1, basis:7, live price line, screenshot saved at advice-verify-20261207-110753.png), the user rejected the static-server access method that required running serve_advice.bat and visiting http://localhost:8000/trade_inception_present.html, stating the browser can be authorized to read local SQLite files and selecting file-picker authorization. This overturned the approved plan's local-static-service acceptance criterion and meant a new plan was needed before committing.",
  "ranges": "60-63",
  "source_extraction_id": "11ef7e3ce3a24ac987af8a8d43bd8a48",
  "version": 1,
  "memory_type": "events"
}
-->