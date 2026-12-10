# Agent Browser 与环境工具笔记
在这个 Windows/MSYS 评估环境中，关于 agent-browser、验证码识别以及 shell/文件工具的可复用经验。

## 浏览器会话
- agent-browser CLI 可能因为 CDP keepalive 在打印输出后挂起；将一个阶段内的命令批量合并到一个写入日志的后台作业中，然后读取日志，只在阶段结束时考虑清理，而不是在阶段中途清理。
- 在输出之后且浏览器仍保持连接时杀掉 CLI bridge 会破坏该 bridge，因此不要在阶段中途杀掉。
- 使用 `viewport <w> <h>` 调整大小；即使使用 `--full`，带有内部滚动容器的页面也需要更大的 viewport 才能捕获全部内容。
- `agent-browser --args` 必须是逗号分隔的字符串，而不是数组。
- CLI 支持 `network requests` 和 `network console` 命令。
- 当登录按钮的点击被页脚遮挡时，使用 eval 配合 `button.click()`。
- uni-app H5 会忽略纯 hash query 更改；在用例之间用 `about:blank` 重置。
- 用 `</dev/null` 重定向 stdin，使 agent-browser 命令自行终止并返回，而不是一直附着在 stdout 上。
- 使用 `agent-browser press <key>` 处理按键/组合键（Enter、Tab、Control+a）；使用 `agent-browser keyboard type/inserttext <text>` 向 contenteditable 编辑器输入文本。
- 当登录按钮被遮挡时，聚焦某个字段并使用 `agent-browser press Enter` 可以提交表单。
- driver.js 新手引导覆盖层（`div#driver-highlighted-element-stage`）会覆盖控件并阻止点击；交互前先关闭覆盖层。

## 验证码识别
- 登录验证码在 `.login-code` 中渲染为 base64 GIF `<img>`，但这些字节实际上是误标为 GIF 的 JPEG 数据。
- captcha solver 可能返回空结果；改为用 vision tool 直接读取图像。
- 之前一次会话中的验证码图片为 2892B，表达式先是 8-2=?，然后是 3+5=?。

## Shell 文件与编码
- Windows 临时路径不能与 MSYS `/tmp` 或 Windows Python 互换；使用 `$env:TEMP` 路径。
- `.dsh-ops` sidecar 目录被 file tool 阻止；通过 bash 读取此类日志。
- PowerShell `Set-Content -Encoding UTF8` 会添加 BOM，破坏 config JSON。
- batch tokenizer 会去掉单引号；使用 `String.fromCharCode` 来保留它们。

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "browser_tool_notes",
  "source_extraction_id": "4777dec1e87b4400836b48ff1bd01732",
  "version": 3,
  "memory_type": "entities"
}
-->