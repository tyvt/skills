# Summary
Em 2026-12-09, o mesmo token retornou `无效的Token` tanto no gateway remoto quanto no 9606 local, indicando sessão de login expirada no servidor, não problema de código ou rota; sem token retorna `令牌不能为空` e token falso retorna 500. O usuário foi orientado a relogar e forneceu novo token para retestar `decisionId=2130548898501509120` na URL de listagem.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== SAME token -> LOCAL 9606 ===
HTTP=401
-- body(head) --
{"code":401,"msg":"无效的Token","data":null}

[exit code: 0]
...
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...- 你贴的网关把 `/api/v2.0/*` 代理到远程实例 `172.10.6.1:8080`（见响应头 `x-proxy-url`），**不是**本地 9606。
- 对照实验：无 token→`令牌不能为空`；假 token→500；**你给的真实 token 在远程网关和本地 9606 都返回 `无效的Token`**。
- `无效的Token` 来自 `SecurityUtils.getLoginInfo()`（`SecurityUtils.java:68`），由 `HeaderInterceptor.java:34` 注入登录态——说明这个 token 的登录会话在服务端已失效/过期（你贴的 curl 是几小时前的）。

**结论**：接口本身和部署代码没问题，是 token 过期。请**重新登录拿新 token** 再测 `decisionId=2130548898501509120`。

## 链路状态
第 4 节两项（启动注册、401 定位）均已完成，剩余验证卡在 token 重登——需你操作，非本链可推进，故本跳收尾、**不排下一跳**。若你换新 token 后仍异常，贴新 curl 我再接手。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: Bearer eyJhbGciOiJIUzUxMiJ9.eyJ0ZXJtaW5hbF90eXBlIjoiQyIsInVzZXJfaWQiOjIxMjgzMDAwMDAwMDAwMDAwMDEsInVzZXJfbmFtZSI6IjEzOTAwMDAwMDAxIiwidG9rZW5fdHlwZSI6InVzZXIiLCJ0b2tlbiI6IjFiZDQwYmFmLTgyNjktNDE1Yy04NjM1LWUzOTk4Y2NiNzYyYSJ9.D5Frzflz657PqvKRt3l5qHC49VLfUryljZBNU8q3iqNlYA7nnszL_Hw7wHCjX_3lPkqZ2ZSKQ7dWuCOOoA2drQ
token传了http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com/api/v2.0/autonomy/AppDecision/listDecisionView

<!-- MEMORY_FIELDS
{
  "event_name": "Expiração do token identificada",
  "goal": "Diagnosticar falha de autenticação",
  "summary": "Em 2026-12-09, o mesmo token retornou `无效的Token` tanto no gateway remoto quanto no 9606 local, indicando sessão de login expirada no servidor, não problema de código ou rota; sem token retorna `令牌不能为空` e token falso retorna 500. O usuário foi orientado a relogar e forneceu novo token para retestar `decisionId=2130548898501509120` na URL de listagem.",
  "ranges": "0,31-36",
  "source_extraction_id": "7f07fd04da754c429edc8d719551fdce",
  "version": 1,
  "memory_type": "events"
}
-->