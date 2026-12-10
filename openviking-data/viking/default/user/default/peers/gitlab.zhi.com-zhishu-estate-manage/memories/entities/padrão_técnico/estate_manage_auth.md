# estate manage auth（实体记录）
O fluxo de autenticação do estate-manage valida tokens JWT consultando a sessão de login no Redis antes de aceitar chamadas de API.

## Fluxo de validação
- O `HeaderInterceptor` lê `userToken`, `userId` e `userName` dos cabeçalhos por `SecurityConstants` e grava esses valores no `SecurityContextHolder`.
- `AuthUtil.getLoginInfo()` delega a `AuthLogic` e depois a `TokenService.getLoginInfo()`; `verifyLoginInfoExpire()` também delega a `AuthLogic`.
- `TokenService.getLoginInfo()` remove o prefixo do token, faz parse do JWT com `JwtUtils`, obtém `tokenType` e `token`, e retorna null se algum estiver vazio.
- Para `TokenType.USER`, a sessão é lida no Redis pela chave `login_tokens:user:<uuid>`; sem objeto em cache, `SecurityUtils` lança `无效的Token` em `SecurityUtils.java:68`.

## Endpoints e estado observado
- O gateway frontend usado nos testes foi `unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com`.
- O backend remoto do gateway encaminha para `172.10.6.1:8080`; o serviço local `zhi2-autonomy` escuta na porta 9606 e ficou registrado no Nacos como `wuxi-xishan-benefit` com PID 5072.
- `listDecisionView` e `getMaintainResult` retornaram HTTP 401 com corpo `{"code":401,"msg":"无效的Token","data":null}` quando testados com tokens sem sessão no Redis; uma chamada posterior com `682a876a` passou a expirar em 20s em vez de retornar 401.

## Diagnóstico operacional
- Em 2026-12-09, os tokens `0fd415cb` e `1bd40baf` tinham assinatura JWT válida, mas suas sessões não existiam no Redis conectado ao gateway e ao serviço local; a causa foi ambiente de emissão/session Redis diferente, não expiração do token nem código do zhi2-autonomy.
- Para evitar 401 nesse cenário, é necessário fazer login pela página frontend correspondente ao gateway, para que a sessão do novo token seja gravada no mesmo Redis usado pelo backend.
- O usuário corrigiu que o serviço iniciado localmente não precisa de alterações Redis; alterações locais de hosts e portproxy feitas para depuração foram revertidas, e os logs locais subsequentes mostraram `RedisCommandTimeoutException` e falha de reconexão a `redis:6379` após essa remoção.




<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "padrão técnico",
  "name": "estate_manage_auth",
  "source_extraction_id": "d098c05c76ce4cbd8e3e4b9d4c4a2287",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "padrão técnico",
  "name": "estate_manage_auth",
  "source_extraction_id": "d098c05c76ce4cbd8e3e4b9d4c4a2287",
  "version": 1,
  "memory_type": "entities"
}
-->