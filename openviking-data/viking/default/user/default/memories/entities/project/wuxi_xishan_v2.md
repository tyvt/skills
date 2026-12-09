# Wuxi Xishan V2 zhi2-web-admin
Wuxi Xishan V2 zhi2-web-admin é um submódulo administrativo de imóveis usado para corrigir defeitos frontend/backend e escrever resultados no ZenTao.

## Build e ferramental
- Comando de compilação backend: `mvn -pl zhi2-autonomy/zhi2-autonomy-server -am compile -DskipTests`; ambiente com Maven 3.9.16 e Java 8; sem wrapper `mvnw`; o `npm run build` do build gate mapeia para essa linha de base Maven.
- Mudança em produção exige baseline aprovado primeiro; o baseline de 2026-12-03 foi rc=0/BUILD SUCCESS às 10:09:32 e a rechecagem teve exitCode 0; sem script watchdog, use `pwsh run_in_background` com arquivo `.task-state` próprio.
- `DecisionRangeMapper.xml` modificado compilou com rc=0; a mudança nginx do hop9 não exigiu rebuild frontend porque `dist` já estava construído e servido estaticamente.

## Ambiente de verificação e rede
- agent-browser foi recuperado removendo daemons obsoletos e o doctor ficou responsivo; falhas relacionadas ao Chrome eram irrelevantes porque a configuração usa Edge; `localhost:8193` e example.com estavam alcançáveis, enquanto gateways `*.zhi.com` ficavam consistentemente com `ERR_BLOCKED_BY_CLIENT` entre sessões, rotas e allowlists.
- Plano de roteamento local: o `backend_gateway` do painel de deploy mudou do gateway de teste antigo para o gateway de desenvolvimento novo; como o parser do gerador falhou e sobrescreveria o WAF ajustado à mão `X-Forwarded-For ""`, nginx.conf e headers Host foram editados diretamente, nginx foi validado e recarregado, e `x-proxy-url` mostrou o gateway de desenvolvimento fazendo proxy para `172.10.6.1:8080`.
- Login via `http://localhost:8193/` funcionou; o captcha foi reconhecido por ferramenta visual depois que a auto-detecção MSYS CLI do solver falhou; o data URI declarado GIF era na verdade JPEG; um clique JavaScript foi necessário porque o rodapé cobria o botão de login.
- O backend requer Nacos em `192.168.1.110:18848`.

## Diagnóstico de login e Redis
- Redis de login informado em 2026-12-09: `192.168.1.12:6379`, db `0`, sem senha; consultas por `login_tokens:user:*` e `GET` retornaram, respectivamente, `b'*0\r\n'` e `b'$-1\r\n'`.
- Antes da conclusão, foi necessário conferir o valor real de `TheState.VALID`: o registro em questão tinha `theState=2`; se VALID≠2, o fallback já consultaria vazio. O payload JWT continha apenas `terminal_type`, `user_id`, `user_name`, `token_type` e `token`, sem `idNumber`.
- `TokenService.getLoginInfo(String accessToken)` lê `tokenType`/`token` do JWT e obtém `AppLoginInfo` ou `UserLoginInfo` via `redisService.getCacheObject(getRedisTokenKey(tokenType, token))`; exceções são registradas como info e retornam `null`.
- `getRedisTokenKey` usa `CacheConstants.REDIS_APP_TOKEN_KEY + token` para APP e `CacheConstants.REDIS_USER_TOKEN_KEY + token` para USER; `getRedisTokenKeyByUserId` consulta `getRedisUserIdKey(userId) + ":*"` e faz `multiGetCacheObject`.
- `SecurityUtils.getCtUserLoginInfo()` converte `UserLoginInfo` com `AuthUtil.convert2Ct`; `convert2Ct` copia `extensions` para `CtUserLoginInfo`, incluindo `realName`, `realNameStatus`, `phone`, `idType` e `idNumber` vindo de `UserExtensionName.ID_NUMBER` (`AuthUtil.java:79`).

## Causa de decisionRangeIds vazio
- Em `APPDecisionServiceImpl.java:984,1000-1027`, `decisionRangeIds` é produzido por `selfDecisionRangeIds()`, que usa `ctUser.getIdNumber()` do login, não confia no parâmetro do frontend, consulta duas tabelas e faz fail-closed para lista vazia, inclusive quando `StrUtil.isBlank` na primeira linha falha.
- No banco dev de autonomia, `T_DECISION_PLAYER` tinha 0 linhas para o `decisionId`, enquanto `T_DECISION_RESPONSE` tinha 1 linha com `DECISION_RANGE_ID=2130548907108220989` e `DECISION_PLAYER_ID_NUMBER` cifrado começando `9AAD7F29...`.
- A conclusão registrada foi que a busca de fallback compara o número de documento do login, em texto claro, com o número armazenado cifrado no banco; sem correspondência, retorna `decisionRangeIds: []`, sem warn de exceção no log local.
- O serviço local foi reiniciado e registrado no Nacos em `192.168.1.129:9606`, com Tomcat na porta `9606` e PID `19572`; a verificação hop3 terminou e o serviço local permaneceu em execução para teste; chamada direta com o mesmo token e parâmetros retornou HTTP 200 e `decisionRangeIds: []`, indicando que não era problema de rota/deploy.
- O gateway usado pelo curl resolvia para `192.168.1.80/.30`, diferente da máquina local, mas a chamada direta local reproduziu o resultado vazio; para tornar `decisionRangeIds` não vazio seria necessário alterar a lógica de correspondência do documento no self-check, o que mexe na segurança reforçada na cadeia anterior e dependia de confirmação do usuário; Zentao 7192 sobre busca fuzz de número de prédio em detalhes de votação fica em `zentao_bug_7192`, e Zentao 7194 sobre dupla cifragem de números de documento fica em `zentao_bug_7194`.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "wuxi_xishan_v2",
  "source_extraction_id": "f5af9c6245ef43b59d8e6cdd32f167a7",
  "version": 7,
  "memory_type": "entities"
}
-->