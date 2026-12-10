# Agent Browser MSYS 注意事项
Windows MSYS/Bash 在运行 agent-browser 进行真机验证时会带来命令、输出和浏览器状态方面的陷阱。

## 命令与输出
- 将 agent-browser 输出通过 `head -c` 管道传递可能触发 SIGPIPE，并干扰或终止浏览器进程；应将输出重定向到文件，然后读取该文件。
- 这里的 MSYS `timeout` 命令不可执行（退出码 126）；不要用其包装 agent-browser 命令。
- eval 中的 `JSON.stringify` 表达式容易出现 MSYS 引号语法错误；从截图中读取验证码更可靠。

## 阻塞与恢复
- dev 域名上的 `ERR_BLOCKED_BY_CLIENT` 通常意味着浏览器扩展或白名单拦截；curl 不受该浏览器拦截影响。
- 当浏览器守护进程处于异常状态时，CLI 仍可能生成 session id，但操作会静默返回空输出；切换到新 session，或谨慎关闭并清理。

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "agent_browser_msys",
  "source_extraction_id": "4777dec1e87b4400836b48ff1bd01732",
  "version": 2,
  "memory_type": "entities"
}
-->