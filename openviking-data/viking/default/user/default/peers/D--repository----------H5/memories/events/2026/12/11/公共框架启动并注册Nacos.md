# Summary
2026-12-11 19:51:43，common-framework 以 JDK 21 作为后台任务 pwsh-8e4039df6b0140ed 在本地启动，连接 Nacos（nacos.dev.zhi.com:8848，gRPC 9848，namespace suzhou-shiqu-fangchanzonghe）并注册实例 192.168.1.129:9211；日志显示 common-framework 192.168.1.129:9211 register finished 和 Started CommonFrameworkApplication in 19.277 seconds。
# 2026-12-11 (Friday) ChatLog:
**assistant [peer=D--repository----------H5]**: BUILD SUCCESS. Now let me check port 9211 availability before starting common-framework.
**user [peer=D--repository----------H5]**: === port 9211 ===
=== cf jar ===

Length        : 314577334
LastWriteTime : 2026/12/11 19:50:59
**assistant [peer=D--repository----------H5]**: Port 9211 is free, jar built (314MB). Let me start common-framework in background with JDK 21, logging to TEMP.
**user [peer=D--repository----------H5]**: started background job pwsh-8e4039df6b0140ed
**assistant [peer=D--repository----------H5]**: Job `pwsh-8e4039df6b0140ed` is starting the service. Let me wait for startup (Nacos registration) and check the log.
**user [peer=D--repository----------H5]**: === log size/time ===

Length        : 72875
LastWriteTime : 2026/12/11 19:52:06

=== Started / Nacos / ERROR markers ===
19:51:42.780 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [520dc273-2362-46a9-8a0e-23482fc18586] Try to connect to server on start up, server: {serverIp = 'nacos.dev.zhi.com', server main port = 8848}
19:51:42.780 [main] INFO  c.a.n.c.r.c.g.GrpcClient - traceId[] parentSpanId[] spanId[] - [createNewManagedChannel,210] - grpc client connection server:nacos.dev.zhi.com ip,serverPort:9848,grpcTslConfig:{"sslProvider":"","enableTls":false,"mutualAuthEnable":false,"trustAll":false}
19:51:42.889 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [520dc273-2362-46a9-8a0e-23482fc18586] Success to connect to server [nacos.dev.zhi.com:8848] on start up, connectionId = 1796989903412_192.168.1.129_64072
19:51:42.889 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [520dc273-2362-46a9-8a0e-23482fc18586] Register server push request handler:com.alibaba.nacos.common.remote.client.RpcClient$ConnectResetRequestHandler
19:51:42.889 [com.alibaba.nacos.client.remote.worker.0] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [520dc273-2362-46a9-8a0e-23482fc18586] Notify connected event to listeners.
19:51:42.889 [main] INFO  c.a.n.c.r.client - traceId[] parentSpanId[] spanId[] - [printIfInfoEnabled,63] - [520dc273-2362-46a9-8a0e-23482fc18586] Register server push request handler:com.alibaba.nacos.common.remote.client.RpcClient$$Lambda/0x000001d2d151f4a0
19:51:42.889 [com.alibaba.nacos.client.remote.worker.0] INFO  c.a.n.client.naming - traceId[] parentSpanId[] spanId[] - [onConnected,90] - Grpc connection connect
19:51:42.890 [main] INFO  c.a.n.client.naming - traceId[] parentSpanId[] spanId[] - [registerService,133] - [REGISTER-SERVICE] suzhou-shiqu-fangchanzonghe registering service common-framework with instance Instance{instanceId='null', ip='192.168.1.129', port=9211, weight=1.0, healthy=true, enabled=true, ephemeral=true, clusterName='DEFAULT', serviceName='null', metadata={IPv6=null, preserved.register.source=SPRING_CLOUD}}
19:51:42.903 [main] INFO  c.a.c.n.r.NacosServiceRegistry - traceId[] parentSpanId[] spanId[] - [register,76] - nacos registry, DEFAULT_GROUP common-framework 192.168.1.129:9211 register finished
19:51:43.043 [main] INFO  c.z.CommonFrameworkApplication - traceId[] parentSpanId[] spanId[] - [logStarted,56] - Started CommonFrameworkApplication in 19.277 seconds (process running for 20.573)
19:51:43.058 [main] INFO  c.a.n.c.c.i.CacheData - traceId[] parentSpanId[] spanId[] - [<clinit>,99] - nacos.cache.data.init.snapshot = true
19:51:43.060 [main] INFO  c.a.n.c.c.i.ClientWorker - traceId[] parentSpanId[] spanId[] - [addCacheDataIfAbsent,416] - [fixed-suzhou-shiqu-fangchanzonghe-nacos.dev.zhi.com_8848] [subscribe] common-framework.yml+DEFAULT_GROUP+suzhou-shiqu-fangchanzonghe
19:51:43.070 [main] INFO  c.a.n.c.c.i.CacheData - traceId[] parentSp
[token-guard] 结果已截断；logRef=968225afcde54a8ba0d55ad5b1270521，用 p0_log_read 窄读（2000字符/40行）。
**assistant [peer=D--repository----------H5]**: common-framework is **UP and registered to Nacos**: `common-framework 192.168.1.129:9211 register finished`, `Started CommonFrameworkApplication in 19.277 seconds`. Now let me re-fetch a fresh captcha and trigger login to verify 200+token.

<!-- MEMORY_FIELDS
{
  "event_name": "公共框架启动并注册Nacos",
  "goal": "确认服务启动注册",
  "summary": "2026-12-11 19:51:43，common-framework 以 JDK 21 作为后台任务 pwsh-8e4039df6b0140ed 在本地启动，连接 Nacos（nacos.dev.zhi.com:8848，gRPC 9848，namespace suzhou-shiqu-fangchanzonghe）并注册实例 192.168.1.129:9211；日志显示 common-framework 192.168.1.129:9211 register finished 和 Started CommonFrameworkApplication in 19.277 seconds。",
  "ranges": "39-63",
  "source_extraction_id": "5ae9961e326a4f71af8ae2c5e04d7b94",
  "version": 1,
  "memory_type": "events"
}
-->