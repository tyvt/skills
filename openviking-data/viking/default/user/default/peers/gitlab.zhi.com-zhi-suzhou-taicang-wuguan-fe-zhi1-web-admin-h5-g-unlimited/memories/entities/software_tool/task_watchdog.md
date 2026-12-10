# task-watchdog.ps1（实体记录）


# task-watchdog.ps1
task-watchdog.ps1 用强制日志、心跳更新和停滞警告来包装长时间运行的命令。

## 用途
- 为可能超过约一分钟的命令而设计，例如构建、完整测试套件、批量查询和长时间编排。
- 应以 run_in_background: true 启动，以便控制器用 job_output 大约每 30 秒轮询一次。

## 文件
- 默认日志路径为 .task-state\<Name>.log。
- 默认状态路径为 .task-state\<Name>.state.json。
- 状态 JSON 字段为 name、pid、startTs、lastHeartbeat、status、logPath、exitCode 和 endTs。

## 参数
- 必填参数是 Name 和 Command。
- 可选的 LogPath 和 StatePath 覆盖默认日志和状态文件。
- IntervalSeconds 默认为 30，控制心跳频率。
- StallSeconds 默认为 120，控制何时打印无输出的 STALL 警告。

## 输出
- 每次心跳打印 [watchdog HH:mm:ss] <Name> running <elapsed>s 并刷新 lastHeartbeat。
- 停滞时打印 [watchdog] STALL <Name> no output for <n>s ....

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "software_tool",
  "name": "task_watchdog",
  "source_extraction_id": "49ef61e7ee484c46b6b2e9cfdbdb6a77",
  "version": 1,
  "memory_type": "entities"
}
-->