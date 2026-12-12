# Summary
2026-12-11，用新 jar 后台重启 presale（APP_START=2026-12-11T18:32:19），ZhishuPresaleApplication 于 2026-12-11T18:32:34 启动成功，耗时 14.653 秒，服务端口 9213，Nacos 注册 zhi3-presale 192.168.1.129:9213 完成。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: started background job pwsh-ad34c23292744ec5
...
**user [peer=D--repository----------H5]**: APP_START=2026-12-11T18:32:19
18:32:19,750 |-INFO in ch.qos.logback.classic.LoggerContext[default] - This is logback-classic version 1.4.14...
...
**user [peer=D--repository----------H5]**: ...2026-12-11 18:32:34.783 [main] INFO  c.a.n.client.naming - traceId[] parentSpanId[] spanId[] - [registerService,133] - [REGISTER-SERVICE] suzhou-shiqu-fangchanzonghe registering service zhi3-presale with instance Instance{instanceId='null', ip='192.168.1.129', port=9213, weight=1.0, healthy=true, enabled=true, ephemeral=true, clusterName='DEFAULT', serviceName='null', metadata={IPv6=null, preserved.register.source=SPRING_CLOUD}}
2026-12-11 18:32:34.797 [main] INFO  c.a.c.n.r.NacosServiceRegistry - traceId[] parentSpanId[] spanId[] - [register,76] - nacos registry, DEFAULT_GROUP zhi3-presale 192.168.1.129:9213 register finished
2026-12-11 18:32:34.813 [main] INFO  c.z.p.ZhishuPresaleApplication - traceId[] parentSpanId[] spanId[] - [logStarted,56] - Started ZhishuPresaleApplication in 14.653 seconds (process running for 15.551)...
...
**assistant [peer=D--repository----------H5]**: 服务已启动（Started，端口 9213，Nacos 注册完成）。更新 todo，进入触发登录取证。先了解登录接口与验证码调用格式。

<!-- MEMORY_FIELDS
{
  "event_name": "presale服务重启成功",
  "goal": "确认服务就绪",
  "summary": "2026-12-11，用新 jar 后台重启 presale（APP_START=2026-12-11T18:32:19），ZhishuPresaleApplication 于 2026-12-11T18:32:34 启动成功，耗时 14.653 秒，服务端口 9213，Nacos 注册 zhi3-presale 192.168.1.129:9213 完成。",
  "ranges": "59,63,130-132,146",
  "source_extraction_id": "c48be3a388444a829f2bfed2f2778896",
  "version": 1,
  "memory_type": "events"
}
-->