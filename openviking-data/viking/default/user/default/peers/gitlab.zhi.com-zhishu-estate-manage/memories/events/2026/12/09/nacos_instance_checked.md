# Summary
On 2026-12-09, Nacos namespace `wuxi-xishan-benefit` listed zhi2-autonomy instance `192.168.1.129:9606` as healthy and enabled with weight 1.0 and metadata `register.source=SPRING_CLOUD`; local logs showed Nacos connections and registration finished at 16:36:46.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 接受你的判断，从我这边查起——不再归因远程环境。先拿一个关键事实：nacos 上 `wuxi-xishan-benefit` 里 zhi2-autonomy 的实例列表，看网关实际路由到的实例和我启动的实例是否一致。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== nacos login ===
token_len=108
=== instances in wuxi-xishan-benefit ===
ip=192.168.1.129 port=9606 healthy=True enabled=True weight=1.0 metadata={'preserved.register.source': 'SPRING_CLOUD'}
=== local service registration log lines ===
25:2026-12-09 16:36:30.165 [main] INFO  - traceId[] parentSpanId[] spanId[] - c.alibaba.nacos.common.remote.client [printIfInfoEnabled,60] - [eb9b149f-1895-430c-a59c-ca0253ae5721_config-0] Success to connect to server [nacos.dev.zhi.com:8848] on start up, connectionId = 1796805391137_192.168.1.129_53001
310:2026-12-09 16:36:44.760  INFO 5072 --- [           main] com.alibaba.nacos.common.remote.client   : [bd8c1363-480d-46d0-83f7-4cad78961fa6] Success to connect to server [nacos.dev.zhi.com:8848] on start up, connectionId = 1796805405784_192.168.1.129_53321
321:2026-12-09 16:36:46.512  INFO 5072 --- [           main] c.a.c.n.registry.NacosServiceRegistry    : nacos registry, DEFAULT_GROUP zhi2-autonomy 192.168.1.129:9606 register finished

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "nacos_instance_checked",
  "goal": "Check registered instances",
  "summary": "On 2026-12-09, Nacos namespace `wuxi-xishan-benefit` listed zhi2-autonomy instance `192.168.1.129:9606` as healthy and enabled with weight 1.0 and metadata `register.source=SPRING_CLOUD`; local logs showed Nacos connections and registration finished at 16:36:46.",
  "ranges": "12-20",
  "source_extraction_id": "ef3c0d627df648048cda27ad0dfa0f23",
  "version": 1,
  "memory_type": "events"
}
-->