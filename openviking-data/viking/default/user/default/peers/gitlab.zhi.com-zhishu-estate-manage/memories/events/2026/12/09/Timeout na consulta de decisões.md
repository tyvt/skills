# Timeout na consulta de decisões（记录）
Em 2026-12-09, a chamada `listDecisionView` com o token `682a876a` pelo gateway não retornou em 20s (HTTP=000, EXIT=28); a raiz do gateway respondeu 200 em 6ms, mas o backend remoto `172.10.6.1:8080` e o serviço local 9606 também expiraram, e os logs locais mostraram `RedisCommandTimeoutException` e falha de reconexão a `redis:6379` após a remoção das alterações Redis.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: curl 'http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com/api/v2.0/autonomy/AppDecision/listDecisionView' \
  -H 'Authorization: Bearer eyJhbGciOiJIUzUxMiJ9.eyJ0ZXJtaW5hbF90eXBlIjoiQyIsInVzZXJfaWQiOjIxMjgzMDAwMDAwMDAwMDAwMDEsInVzZXJfbmFtZSI6IjEzOTAwMDAwMDAxIiwidG9rZW5fdHlwZSI6InVzZXIiLCJ0b2tlbiI6IjY4MmE4NzZhLTMzZDQtNGUzYS05NTU4LTMxZjMxZWEyZDhiNiJ9.fGNbtOH7YdnqHfFyC5nIprB4h4gXxJUEv09A4CMI9a2zO0DyBoYrBdCbkCT0q6dDWh0JIkaaw0jnWUkj66WOfw' \
  -H 'Referer: http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com/' \
  -H 'User-Agent: Mozilla/5.0 (iPhone; CPU iPhone OS 18_5 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/18.5 Mobile/15E148 Safari/604.1' \
  -H 'Content-Type: application/json' \
  --data-raw '{"idNumber":"320205199001010015","decisionTypeList":["NORMAL","OPTION","SORT"],"complexId":"2016093095374884865","businessTypeList":["1","3","4","20","21"],"isDoing":1}'
现在直接卡住了
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 新 token（`682a876a...`）实测，看是仍 401 还是通了/卡住。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== listDecisionView with --max-time 20 ===
HTTP=000 TIME=20.003895s
EXIT=28
-- body(head) --
head: cannot open '/tmp/gw-t3.txt' for reading: No such file or directory

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 新 token 不是 401 了，而是**请求挂住超时**（20s 无响应，EXIT=28）——网关或后端实例卡死。先分辨卡在哪一层。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== gateway TCP/首页连通 ===
root HTTP=200 connect=0.004587s total=0.006594s
EXIT=0
=== 网关解析IP ===
Address:  192.168.1.80
Address:  192.168.1.30
=== 另一个无token接口(验证码)看是否也卡 ===
captcha HTTP=404 total=0.014753s
EXIT=0

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 网关本身通（首页 200、6ms）。卡的是这个 API 的后端处理。看网关转发目标 `172.10.6.1:8080` 是否可达，并对比本地 9606 同 token 同样的请求。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== remote backend 172.10.6.1:8080 direct ===
HTTP=000 connect=0.014481s total=8.012840s
EXIT=28
=== LOCAL 9606 same request ===
HTTP=000 total=10.007358s
EXIT=28
head: cannot open '/tmp/local-t3.txt' for reading: No such file or directory

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 本地 9606 和远程后端都超时，而之前旧 token 是秒回 401。差异点：删掉 redis 改动后，本地服务的 redisson 查会话连不上 `redis` 主机，请求挂住。查本地日志确认。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== tail 20 ===
	at io.seata.common.util.NetUtil.toStringAddress(NetUtil.java:76) ~[seata-all-1.8.0.jar:1.8.0]
	at java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:193) ~[na:1.8.0_504]
	at java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1384) ~[na:1.8.0_504]
	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:482) ~[na:1.8.0_504]
	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472) ~[na:1.8.0_504]
	at java.util.stream.ReduceOps$ReduceOp.evaluateSequential(ReduceOps.java:708) ~[na:1.8.0_504]
	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234) ~[na:1.8.0_504]
	at java.util.stream.ReferencePipeline.collect(ReferencePipeline.java:566) ~[na:1.8.0_504]
	at io.seata.core.rpc.netty.NettyClientChannelManager.getAvailServerList(NettyClientChannelManager.java:254) ~[seata-all-1.8.0.jar:1.8.0]
	at io.seata.core.rpc.netty.NettyClientChannelManager.reconnect(NettyClientChannelManager.java:168) ~[seata-all-1.8.0.jar:1.8.0]
	at io.seata.core.rpc.netty.AbstractNettyRemotingClient$1.run(AbstractNettyRemotingClient.java:115) [seata-all-1.8.0.jar:1.8.0]
	at java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:511) [na:1.8.0_504]
	at java.util.concurrent.FutureTask.runAndReset(FutureTask.java:308) [na:1.8.0_504]
	at java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.access$301(ScheduledThreadPoolExecutor.java:180) [na:1.8.0_504]
	at java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:294) [na:1.8.0_504]
	at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1149) [na:1.8.0_504]
	at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:624) [na:1.8.0_504]
	at io.netty.util.concurrent.FastThreadLocalRunnable.run(FastThreadLocalRunnable.java:30) [netty-common-4.1.73.Final.jar:4.1.73.Final]
	at java.lang.Thread.run(Thread.java:750) [na:1.8.0_504]

=== redis errors after startup ===
4210:	at org.springframework.data.redis.core.DefaultValueOperations$1.inRedis(DefaultValueOperations.java:58) ~[spring-data-redis-2.6.1.jar:2.6.1]
4211:	at org.springframework.data.redis.core.AbstractOperations$ValueDeserializingRedisCallback.doInRedis(AbstractOperations.java:61) ~[spring-data-redis-2.6.1.jar:2.6.1]
4212:	at org.springframework.data.redis.core.RedisTemplate.execute(RedisTemplate.java:223) ~[spring-data-redis-2.6.1.jar:2.6.1]
4213:	at org.springframework.data.redis.core.RedisTemplate.execute(RedisTemplate.java:190) ~[spring-data-redis-2.6.1.jar:2.6.1]
4214:	at org.springframework.data.redis.core.AbstractOperations.execute(AbstractOperations.java:97) ~[spring-data-redis-2.6.1.jar:2.6.1]
4215:	at org.springframework.data.redis.core.DefaultValueOperations.get(DefaultValueOperations.java:54) ~[spring-data-redis-2.6.1.jar:2.6.1]
4216:	at com.zhishu.common.redis.service.RedisService.getCacheObject(RedisService.java:98) ~[common-utils-2.6.1-SNAPSHOT.jar:na]
4270:Caused by: io.lettuce.core.RedisCommandTimeoutException: Command timed out after 1 minute(s)
4271:	at io.lettuce.core.internal.ExceptionFactory.createTimeoutException(ExceptionFactory.java:59) ~[lettuce-core-6.1.6.RELEASE.jar:6.1.6.RELEASE]
4274:	at org.springframework.data.redis.connection.lettuce.LettuceConnection.await(LettuceConnection.java:1061) ~[spring-data-redis-2.6.1.jar:2.6.1]
4347:2026-12-09 16:47:54.612  INFO 5072 --- [xecutorLoop-2-8] i.l.core.protocol.ConnectionWatchdog     : Reconnecting, last destination was redis:6379
4371:2026-12-09 16:47:56.640  WARN 5072 --- [ioEventLoop-7-5] i.l.core.protocol.ConnectionWatchdog     : Cannot reconnect to [redis:6379]: Connection refused: no further information: redis/127.0.0.1:6379

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 本地日志给出事实：我删掉 redis 改动后，本地服务 token 校验查会话报 `RedisCommandTimeoutException`（1分钟超时）、`Cannot reconnect to [redis:6379]: Connection refused: redis/127.0.0.1:6379` —— 所以你 curl 的**远程网关**卡住，而我本地 9606 现在也因 redis 被删而卡。但两者原因不同。做一次区分测试：新 token 打几个不同接口，判断卡在 token 校验还是业务逻辑。

<!-- MEMORY_FIELDS
{
  "event_name": "Timeout na consulta de decisões",
  "goal": "Investigar timeout da API",
  "summary": "Em 2026-12-09, a chamada `listDecisionView` com o token `682a876a` pelo gateway não retornou em 20s (HTTP=000, EXIT=28); a raiz do gateway respondeu 200 em 6ms, mas o backend remoto `172.10.6.1:8080` e o serviço local 9606 também expiraram, e os logs locais mostraram `RedisCommandTimeoutException` e falha de reconexão a `redis:6379` após a remoção das alterações Redis.",
  "ranges": "93-142",
  "source_extraction_id": "d098c05c76ce4cbd8e3e4b9d4c4a2287",
  "version": 1,
  "memory_type": "events"
}
-->