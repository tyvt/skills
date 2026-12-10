# agent-browser（实体记录）
一个从 D:\repository\fund 使用的浏览器自动化 CLI，用于截取屏幕截图、执行 JavaScript 并检查本地 HTML 页面。

## 截图基础
- `agent-browser screenshot [selector] [path]` 截取当前页面；不提供路径时，截图会保存到临时目录并使用生成的文件名。
- 使用 Headless Chromium 截取的截图会隐藏原生滚动条以保持一致的输出；启动时传入 `--hide-scrollbars false` 可保持原生滚动条可见。

## 截图选项
- `--full/-f` 截取整页；`--screenshot-dir <path>` 设置默认输出目录，并且可以通过 `AGENT_BROWSER_SCREENSHOT_DIR` 设置。
- `--if-changed` 跳过未变化的图片；`--threshold <0-1>` 设置被视为未变化的最大变化像素比例，隐含启用 `--if-changed`，默认值为 `0`。
- `--annotate` 会在交互元素上叠加编号标签；每个 `[N]` 都对应快照中的 ref `@eN`，`--json` 中包含图例；Chromium 和 Lightpanda 支持该功能。
- `--screenshot-quality <0-100>` 设置 JPEG 质量，并且可以通过 `AGENT_BROWSER_SCREENSHOT_QUALITY` 设置；`--screenshot-format <fmt>` 接受默认的 png 或 jpeg，并且可以通过 `AGENT_BROWSER_SCREENSHOT_FORMAT` 设置。

## Eval
- `agent-browser eval [options] <script>` 在浏览器上下文中执行 JavaScript 并返回结果。
- 对于 JSON 无法表示的顶层 Chrome 结果，纯文本输出会打印 JavaScript token，JSON 输出会包含 `"unserializable"`。
- `-b/--base64` 从 base64 解码脚本；`--stdin` 从 stdin 读取脚本，适用于 heredocs 或多行脚本。
- 示例包括 `agent-browser eval "document.title"`、`agent-browser eval "window.location.href"`、`agent-browser eval "document.querySelectorAll('a').length"` 和 `agent-browser eval -b "ZG9jdW1lbnQudGl0bGU="`。

## 全局选项
- `--json` 输出 JSON；`--session <name>` 设置会话名称，仅允许 Unicode 字母/数字、连字符和下划线。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "browser_automation",
  "name": "agent_browser",
  "source_extraction_id": "5bc73943486748a7b72207e8323ced92",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "browser_automation",
  "name": "agent_browser",
  "source_extraction_id": "5bc73943486748a7b72207e8323ced92",
  "version": 1,
  "memory_type": "entities"
}
-->