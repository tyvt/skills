# agent-browser MSYS 操作注意事项
在 Windows MSYS/Bash 环境使用 agent-browser 做实机验证时有若干易踩的操作陷阱。

## 命令与输出
- 对 agent-browser 输出用 `head -c` 截断会触发 SIGPIPE，连带搞乱/终止浏览器进程；应改为输出重定向到文件再读
- `timeout` 命令在 MSYS 环境不可执行（退出码 126），不要用它包裹 agent-browser 命令
- `job_kill` 结束后台任务会连带终止浏览器进程，导致会话状态损坏
- eval 中 `JSON.stringify` 表达式在 MSYS 引号下易语法错，读验证码改用截图识别更稳

## 浏览器拦截与恢复
- dev 域名报 `ERR_BLOCKED_BY_CLIENT` 多为浏览器扩展或白名单拦截，curl 不受该拦截影响
- 浏览器守护进程进入坏状态时，CLI 仍能生成 session id 但操作静默返回空，需换新 session 或谨慎 close 清理

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "agent_browser_msys",
  "source_extraction_id": "d74d2e2d78e2454b852b8ecaf4c7d2d2",
  "version": 1,
  "memory_type": "entities"
}
-->