
- 通过 `cmd.exe /c "agent-browser ..."` 调用；直接在 MSYS 下执行会返回 126。
- 对于带外部请求的大页面，先打开空白页，用网络路由中止 fetch/XHR，再导航到目标 URL；直接带 URL 打开永远不会进入 idle。
- 每条浏览器命令都从独立 shell 单独传入 `--session`。
- 不要 kill 浏览器任务，因为杀掉守护进程会中断 CDP 会话。
- 前端验证证据用整页截图；当悬停提示会因 `--full` 遗漏而丢失时改用视口截图。
- 截图保存到 `$env:TEMP` 下，用规范化为正斜杠的绝对路径引用，用户确认前不要删除。


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-fund",
  "topic": "agent_browser_workflow",
  "source_extraction_id": "624cfc720b04467c8385c3ef3c911067",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "preferences"
}
-->