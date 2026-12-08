# Summary
Em 2026-12-08 17:10:32.620+08:00, uma chamada Feign de `zhi2-autonomy` para `zhi2-maintenance` em `GET http://zhi2-maintenance/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162` retornou 404; a exceção foi registrada em `autonomy-run2.log`, passou por `PublicityOwnerServiceImpl.java:114` e `PublicityOwnerController.java:43`, e autonomy retornou `{"code":500,"msg":"系统异常"}`.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== autonomy-run2.log last 80 lines ===
feign.FeignException$NotFound: [404] during [GET] to [http://zhi2-maintenance/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162] [RemoteMaintenanceOwnerService#listProjectApplyByProjectId(Long)]: [{"timestamp":"2026-12-08T17:10:32.620+08:00","status":404,"error":"Not Found","path":"/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId"}]
	at feign.FeignException.clientErrorStatus(FeignException.java:219)
	at feign.FeignException.errorStatus(FeignException.java:194)
	at feign.FeignException.errorStatus(FeignException.java:185)
	at feign.codec.ErrorDecoder$Default.decode(ErrorDecoder.java:92)
	at feign.AsyncResponseHandler.handleResponse(AsyncResponseHandler.java:96)
	at feign.SynchronousMethodHandler.executeAndDecode(SynchronousMethodHandler.java:138)
	at feign.SynchronousMethodHandler.invoke(SynchronousMethodHandler.java:89)
	at com.alibaba.cloud.sentinel.feign.SentinelInvocationHandler.invoke(SentinelInvocationHandler.java:109)
	at org.springframework.cloud.openfeign.FeignCachingInvocationHandlerFactory$1.proceed(FeignCachingInvocationHandlerFactory.java:66)
	at org.springframework.cache.interceptor.CacheInterceptor.lambda$invoke$0(CacheInterceptor.java:54)
	at org.springframework.cache.interceptor.CacheAspectSupport.execute(CacheAspectSupport.java:351)
	at org.springframework.cache.interceptor.CacheInterceptor.invoke(CacheInterceptor.java:64)
	at org.springframework.cloud.openfeign.FeignCachingInvocationHandlerFactory.lambda$create$1(FeignCachingInvocationHandlerFactory.java:53)
	at com.sun.proxy.$Proxy307.listProjectApplyByProjectId(Unknown Source)
	at com.zhishu.autonomy.publicity.service.impl.PublicityOwnerServiceImpl.listProjectApply(PublicityOwnerServiceImpl.java:114)
	at com.zhishu.autonomy.publicity.controller.PublicityOwnerController.listProjectApply(PublicityOwnerController.java:43)
	at sun.reflect.GeneratedMethodAccessor920.invoke(Unknown Source)
	at sun.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)
	at java.lang.reflect.Method.invoke(Method.java:498)
	at org....
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: **Root cause found** — not the 401 the handoff assumed: local autonomy got the request, but its Feign call to maintenance returns **404**:

`GET http://zhi2-maintenance/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162` → 404 → autonomy wraps as `{"code":500,"msg":"系统异常"}`.

Let me check whether local maintenance has this mapping or Feign routed to a stale remote instance.

<!-- MEMORY_FIELDS
{
  "event_name": "falha_feign_list_project_apply",
  "goal": "Diagnosticar falha de rota",
  "summary": "Em 2026-12-08 17:10:32.620+08:00, uma chamada Feign de `zhi2-autonomy` para `zhi2-maintenance` em `GET http://zhi2-maintenance/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162` retornou 404; a exceção foi registrada em `autonomy-run2.log`, passou por `PublicityOwnerServiceImpl.java:114` e `PublicityOwnerController.java:43`, e autonomy retornou `{\"code\":500,\"msg\":\"系统异常\"}`.",
  "ranges": "110-127,144",
  "source_extraction_id": "3de8e796bc944bdeb983257e54d18789",
  "version": 1,
  "memory_type": "events"
}
-->