# agent-browser（实体记录）


# agent-browser
agent-browser 是一个通过 CDP 驱动 Chrome 的命令行浏览器自动化工具。

## 用法
- 快照返回页面无障碍树及紧凑的 `@eN` 引用，操作在这些引用上执行。
- 对文档和文本页面使用 `read`；带 URL 的 read 通过 HTTP 抓取，无需启动 Chrome。
- 当多个会话通过 `--cdp <port>` 共用一个 Chrome 时，添加 `--pin-tab`，使每个会话保留自己的标签页。
- 详细参数、边界情况和专用工作流位于 references 及其他 skill 中；`Load more when you need it` 指明应加载哪一个。

## 参考资料
- `references/commands.md` 涵盖命令与参数、全局选项、环境变量、命令 JSON 键、MCP 服务器配置、eve 集成、网络 mock 与 HAR、无障碍审计、React 与 Web Vitals、仪表盘、WebMCP 命令以及 `doctor`。
- `references/proxy-support.md` 涵盖代理与 CA 证书。
- `references/webgpu.md` 涵盖 Linux 和 Windows 的 WebGPU 指南。

## 故障排查
- 遇到 `Unknown command`、`Failed to connect`、守护进程残留、`upgrade` 后版本不匹配或缺少 Chrome 等意外故障时，先运行 `agent-browser doctor`；`doctor --fix` 会执行破坏性修复。
- `page_wedged` 表示页面停止响应；若标签页由 agent-browser 启动且连续两次超时，它会被替换为空白标签页，需重新导航并快照。
- 使用 `--cdp`、`--auto-connect` 或受策略门禁的 `tab_new`/`tab_close` 时，卡死的标签页不会被自动处理；需手动关闭或切换标签页。
- `Target closed: CDP session ... detached` 表示命令执行期间标签页被关闭，例如执行 `window.close()` 之后；运行 `agent-browser tab`，切换到剩余标签页并快照。
- 若 WebGPU 截图为黑屏，使用 `--webgpu` 重启，等待首帧渲染后再截图。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "browser_tool",
  "name": "agent_browser",
  "source_extraction_id": "120580729bfa429ab635b2536303b136",
  "version": 1,
  "memory_type": "entities"
}
-->