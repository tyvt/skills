# Summary
On 2026-12-09, a background job started the local common-gateway; GatewayApplication reported startup in 5.707 seconds, Nacos connection succeeded, and port 8080 was LISTENING with PID 25652.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
started background job bash-e1c65e97b37c4a90 ("后台启动本地common-gateway网关")
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
=== gateway log tail ===
14:52:50.549 [main] INFO  c.a.n.client.naming - traceId[] parentSpanId[] spanId[] - [lambda$initNamespaceForNaming$1,73] - initializer namespace from namespace attribute :null
14:52:50.556 [main] INFO  c.a.n.client.naming - traceId[] parentSpanId[] spanId[] - [<init>,74] - FailoverDataSource type is class com.alibaba.nacos.client.naming.backups.datasource.DiskFailoverDataSource
14:52:50.560 [main] INFO  c.a.n.p.a.s.c.ClientAuthPluginManager - traceId[] parentSpanId[] spanId[] - [init,56] - [ClientAuthPluginManager] Load ClientAuthService com.alibaba.nacos.client.auth.impl.NacosClientAuthServiceImpl success.
14:52:50.560 [main] INFO  c.a.n.p.a.s.c.ClientAuthPluginManager - traceId[] parentSpanId[] spanId[] - [init,56] - [ClientAuthPluginManager] Load ClientAuthService com.alibaba.nacos.client.auth.ram.RamClientAuthServiceImpl success.
14:52:50.679 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [lambda$createClient$0,118] - [RpcClientFactory] create a new rpc client of 088622e9-a613-4984-9be0-120812371ec5
14:52:50.680 [main] INFO  c.a.n.client.naming - traceId[] parentSpanId[] spanId[] - [<init>,109] - Create naming rpc client for uuid->088622e9-a613-4984-9be0-120812371ec5
14:52:50.680 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [088622e9-a613-4984-9be0-120812371ec5] RpcClient init, ServerListFactory = com.alibaba.nacos.client.naming.core.ServerListManager
14:52:50.680 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [088622e9-a613-4984-9be0-120812371ec5] Registry connection listener to current client:com.alibaba.nacos.client.naming.remote.gprc.redo.NamingGrpcRedoService
14:52:50.681 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [088622e9-a613-4984-9be0-120812371ec5] Register server push request handler:com.alibaba.nacos.client.naming.remote.gprc.NamingPushRequestHandler
14:52:50.681 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [088622e9-a613-4984-9be0-120812371ec5] Try to connect to server on start up, server: {serverIp = 'nacos.dev.zhi.com', server main port = 8848}
14:52:50.681 [main] INFO  c.a.n.c.r.c.g.GrpcClient - traceId[] parentSpanId[] spanId[] - [createNewManagedChannel,210] - grpc client connection server:nacos.dev.zhi.com ip,serverPort:9848,grpcTslConfig:{"sslProvider":"","enableTls":false,"mutualAuthEnable":false,"trustAll":false}
14:52:50.804 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [088622e9-a613-4984-9be0-120812371ec5] Success to connect to server [nacos.dev.zhi.com:8848] on start up, connectionId = 1796799171

[...]

ata - traceId[] parentSpanId[] spanId[] - [<clinit>,99] - nacos.cache.data.init.snapshot = true
14:52:50.896 [main] INFO  c.a.n.c.c.i.ClientWorker - traceId[] parentSpanId[] spanId[] - [addCacheDataIfAbsent,416] - [fixed-suzhou-shiqu-fangchanzonghe-nacos.dev.zhi.com_8848] [subscribe] common-gateway.yml+DEFAULT_GROUP+suzhou-shiqu-fangchanzonghe
14:52:50.905 [main] INFO  c.a.n.c.c.i.CacheData - traceId[] parentSpanId[] spanId[] - [addListener,236] - [fixed-suzhou-shiqu-fangchanzonghe-nacos.dev.zhi.com_8848] [add-listener] ok, tenant=suzhou-shiqu-fangchanzonghe, dataId=common-gateway.yml, group=DEFAULT_GROUP, cnt=1
14:52:50.905 [main] INFO  c.a.c.n.r.NacosContextRefresher - traceId[] parentSpanId[] spanId[] - [registerNacosListener,131] - [Nacos Config] Listening config: dataId=common-gateway.yml, group=DEFAULT_GROUP
14:52:50.906 [main] INFO  c.a.n.c.c.i.ClientWorker - traceId[] parentSpanId[] spanId[] - [addCacheDataIfAbsent,416] - [fixed-suzhou-shiqu-fangchanzonghe-nacos.dev.zhi.com_8848] [subscribe] common-gateway-dev.yml+DEFAULT_GROUP+suzhou-shiqu-fangchanzonghe
14:52:50.906 [main] INFO  c.a.n.c.c.i.CacheData - traceId[] parentSpanId[] spanId[] - [addListener,236] - [fixed-suzhou-shiqu-fangchanzonghe-nacos.dev.zhi.com_8848] [add-listener] ok, tenant=suzhou-shiqu-fangchanzonghe, dataId=common-gateway-dev.yml, group=DEFAULT_GROUP, cnt=1
14:52:50.906 [main] INFO  c.a.c.n.r.NacosContextRefresher - traceId[] parentSpanId[] spanId[] - [registerNacosListener,131] - [Nacos Config] Listening config: dataId=common-gateway-dev.yml, group=DEFAULT_GROUP
14:52:50.907 [main] INFO  c.a.n.c.c.i.ClientWorker - traceId[] parentSpanId[] spanId[] - [addCacheDataIfAbsent,416] - [fixed-suzhou-shiqu-fangchanzonghe-nacos.dev.zhi.com_8848] [subscribe] common-gateway+DEFAULT_GROUP+suzhou-shiqu-fangchanzonghe
14:52:50.907 [main] INFO  c.a.n.c.c.i.CacheData - traceId[] parentSpanId[] spanId[] - [addListener,236] - [fixed-suzhou-shiqu-fangchanzonghe-nacos.dev.zhi.com_8848] [add-listener] ok, tenant=suzhou-shiqu-fangchanzonghe, dataId=common-gateway, group=DEFAULT_GROUP, cnt=1
14:52:50.907 [main] INFO  c.a.c.n.r.NacosContextRefresher - traceId[] parentSpanId[] spanId[] - [registerNacosListener,131] - [Nacos Config] Listening config: dataId=common-gateway, group=DEFAULT_GROUP
(????)??  ���������ɹ�   ?(??`?)?
 .-------.       ____     __
 |  _ _   \      \   \   /  /
 | ( ' )  |       \  _. /  '
 |(_ o _) /        _( )_ .'
 | (_,_).' __  ___(_ o _)'
 |  |\ \  |  ||   |(_,_)'
 |  | \ `'   /|   `-'  /
 |  |  \    /  \      /
 ''-'   `'-'    `-..-'
=== 8080 LISTEN ===
  TCP    0.0.0.0:8080           0.0.0.0:0              LISTENING       25652
  TCP    [::]:8080              [::]:0                 LISTENING       25652

[exit code: 0]

(Omitted 1957 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-ed109634d100\4e049fb9f9ca-ops_bash.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 网关已启动成功（8080 LISTENING，PID 25652，已连上 nacos）。关键下一步：确认网关路由期望的路径前缀，避免改 nginx 后 404。拉 nacos 网关路由配置并确认启动完成状态。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
=== Started? ===
14:52:50.892 [main] INFO  c.z.g.GatewayApplication - traceId[] parentSpanId[] spanId[] - [logStarted,56] - Started GatewayApplication in 5.707 seconds (process running for 6.511)...

<!-- MEMORY_FIELDS
{
  "event_name": "gateway_started",
  "goal": "start local gateway",
  "summary": "On 2026-12-09, a background job started the local common-gateway; GatewayApplication reported startup in 5.707 seconds, Nacos connection succeeded, and port 8080 was LISTENING with PID 25652.",
  "ranges": "8,36-78",
  "source_extraction_id": "e2bb7c00c65a4dae84441dfe1b6a81e2",
  "version": 1,
  "memory_type": "events"
}
-->