# common-framework（serviço de autenticação）（记录）
Módulo do repositório backend Suzhou Real Estate Detection V3 que é um aplicativo Spring Boot executável standalone e concentra a autenticação do sistema.
## Descrição
- Localizado no repositório principal `D:/repository/苏州市房地产检测V3后端仓库`, com classe inicial `CommonFrameworkApplication` e jar `common-framework-3.0.0-SNAPSHOT.jar`.
- Contém classes completas de autenticação sob `com/zhishu/security/auth/`: `AuthController` (endpoint `/security/auth`), `AuthService`/`AuthServiceImpl`, domínios de login/registro/SMS e `util/LoginLimitUtil`.
- Inclui também `appAuth` (AppAuthController/AppAuthService/AppAuthServiceImpl), `ctAuth` (CtAuthController/CtAuthService/CtAuthServiceImpl/RemoteAuthServiceV1) e `weChatAuth` (WeChatAuthService/WeChatAuthServiceImpl).
## Relações
- O jar `common-gateway` contém `com/zhishu/gateway/auth/` (AuthFilter, property/IgnoreProperties, utils/AuthUtils) e `GatewayApplication`; o gateway roda na porta 8080 (PID 29508 em 2026-12-09).
- `LeaseContractCendController` (zhi3-presale) importa `com.zhishu.common.security.utils.SecurityUtils` e chama `SecurityUtils.isLogin()`; apenas o endpoint 3.1 lê currentUserId(), os endpoints 3.2–3.11 não exigem login.
## Estado em 2026-12-09
- Em 2026-12-09, apenas gateway (porta 8080) e zhi3-presale (porta 9213) estavam rodando; nenhum serviço de auth separado estava ativo.
- O worktree `苏州市房地产检测V3后端仓库-wt-story1546-cend` gerou apenas os jars common-api, common-utils e zhi3-presale, excluindo common-framework e common-gateway — por isso a porta 9213 não tem endpoint de auth.
- Causa provável do erro '请求失败' do frontend: presale sem endpoint de auth e gateway 8080 sem rota de auth; build do frontend fixado em 9213 (não reexecutar).

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "módulo_backend",
  "name": "common_framework",
  "source_extraction_id": "5160043c66244f0e928633fc068348f4",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "módulo_backend",
  "name": "common_framework",
  "source_extraction_id": "5160043c66244f0e928633fc068348f4",
  "version": 1,
  "memory_type": "entities"
}
-->