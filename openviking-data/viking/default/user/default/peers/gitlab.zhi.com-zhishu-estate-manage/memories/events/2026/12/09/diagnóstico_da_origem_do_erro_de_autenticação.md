# Summary
Em 2026-12-09, a chamada direta local à porta 9606 do endpoint /v2.0/autonomy/AppDecision/getMaintainResult sem token retornou HTTP 401 com corpo {"code":401,"msg":"未提供Token"}, confirmando que o erro vem do interceptor de token do próprio serviço, não de problema de roteamento do gateway.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== local 9606 direct call (no token) ===
HTTP=401
-- body --
{"code":401,"msg":"未提供Token","data":null}
=== check security/auth config in service ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 本地直调也返回 `{"code":401,"msg":"未提供Token"}` —— 说明 401 来自服务自身的 token 拦截器（不带 token 的预期行为），不是网关路由问题。定位拦截器配置，看本地如何带 token 测试。

<!-- MEMORY_FIELDS
{
  "event_name": "diagnóstico_da_origem_do_erro_de_autenticação",
  "goal": "diagnosticar origem do erro",
  "summary": "Em 2026-12-09, a chamada direta local à porta 9606 do endpoint /v2.0/autonomy/AppDecision/getMaintainResult sem token retornou HTTP 401 com corpo {\"code\":401,\"msg\":\"未提供Token\"}, confirmando que o erro vem do interceptor de token do próprio serviço, não de problema de roteamento do gateway.",
  "ranges": "45-47",
  "source_extraction_id": "a0417a1e0fb54d5c88d62e1c759ee7fc",
  "version": 1,
  "memory_type": "events"
}
-->