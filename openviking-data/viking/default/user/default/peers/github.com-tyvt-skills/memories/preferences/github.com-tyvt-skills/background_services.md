
- 使用 run_in_background: true 启动常驻服务；每次 pwsh 调用都是独立进程，因此前台启动会在调用结束后退出，不留下监听端口。
- 对于启动较慢的服务（例如 get_state 探测 34 行），根据预估延长等待并反复探测端口；不会因输出缓冲或超时而误判为崩溃。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "background_services",
  "source_extraction_id": "7f7eb3911112412b8e0c07cf29567ff3",
  "version": 1,
  "memory_type": "preferences"
}
-->