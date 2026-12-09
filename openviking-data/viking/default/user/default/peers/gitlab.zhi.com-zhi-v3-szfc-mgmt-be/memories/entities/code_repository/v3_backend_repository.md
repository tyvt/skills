# Suzhou Real Estate Detection V3 Backend Repository
The repository is the backend codebase located at the peer's resolved working directory.

## Location
- The workspace cwd resolved from D:\repository\苏州市房地产检测V3后端仓库 with cwdSource=workingDirectory.
- The repository contains a common-api module and a zhi3-presale module.
- 根 pom.xml packaging=pom，模块含 common-utils、common-api、common-gateway、common-framework、common-flowable、data-property、zhi3-external、zhi3-presale、zhi3-prefund

## Observed Code Areas
- Lease contract code is under zhi3-presale\src\main\java\com\zhishu\presale\leaseContract.
- Flowable constants are in common-api\src\main\java\com\zhishu\commonApi\flowable\api\constant\FlowableConstants.java.

- C 端控制器 LeaseContractCendController 在 zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\controller\LeaseContractCendController.java，@RequestMapping("/leaseContract/c")，对齐 story1546-C端接口设计.md 3.1–3.11，仅支持个人（无企业/信用代码），从登录态取当前用户按 APPLICANT_USER_ID 隔离（作者 zhishu，2026-12-09）
- 端点：POST /user/loginByTicket（苏服办 ticket 换本地登录态，当前为桩，TODO B4 待补真实校验与令牌签发，现仅返回 currentUserId）、POST /propertyRightVerification（产权核验+建档 BIZ_STATE=0）、POST /verificationInfo（按 id 取核验建档信息）

- On 2026-12-09, static inspection found that C-end controller endpoints 3.2–3.11 had no login gate; only endpoint 3.1 called currentUserId(), a stub returning null.

## Lease Contract Mapper
- `LeaseContractMapper.xml` contém apenas dois updates customizados (`updateHasCoOwner` e `updateBdcVerifyData`), ambos com filtro `THE_STATE='0'` (exclusão lógica) para não alterar registros já limpos.
- `BDC_VERIFY_DATA` é coluna CLOB e é vinculada diretamente por parâmetro no update.
- Não há resultMap nem lista explícita de colunas no mapper; o CRUD da tabela principal usa mapeamento automático do MyBatis-Plus e as entidades usam anotações `@Schema`.
- El 2026-12-09, se registró que la DDL había añadido las columnas y que el XML del mapper no necesitaba cambios para nuevos campos; sin embargo, una consulta de solo lectura del mismo día confirmó que la tabla T_LEASE_CONTRACT de la base Dameng dev «房地产监测V3» tiene 42 columnas y no contiene APPLICANT_TYPE/applicant_type, lo que provoca HTTP 500 en selectById de los endpoints 3.3/3.5/3.10 (log hop35: 无效的列名[APPLICANT_TYPE]).

## Story1546 B3d
- `applicantType` (`LeaseContract.java:225`): 1=locador/出租人, 2=locatário/承租人, da Story1546 (C端苏服办, usuário individual); ambas as partes podem iniciar e não há checagem de propriedade do imóvel pelo iniciador (critério de verificação de três elementos).
- `LeaseContractSaveDto` tem `lessorList` e `lesseeList` (禅道2555): listas completas editadas localmente na página e substituídas em grupo no salvamento (excluir e inserir); null mantém compatibilidade.
- Em 2026-12-09, `applicantType` foi adicionado a `LeaseContractSaveDto`, `LeaseContractVerificationDto` e `LeaseContractVo` (tarefa B3d).
- El 2026-12-09, el escaneo de código también localizó applicantType en CendMineItemVo.java:34 (申请身份) y en LeaseContractServiceImpl.java:251 (entity.setApplicantType(dto.getApplicantType()); el DTO del lado administrativo no envía el campo, queda vacío y no afecta la cadena existente).
- O worktree usado foi `苏州市房地产检测V3后端仓库-wt-story1546-cend`.
- Em 2026-12-09, descobriu-se que o módulo `common-framework` do repositório principal é um app Spring Boot executável (`CommonFrameworkApplication`) com `AuthController` em `/security/auth`; o worktree de story1546 excluiu common-framework e common-gateway, por isso a porta 9213 não tem endpoint de auth. Detalhes no card `common_framework`.

<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "v3_backend_repository",
  "source_extraction_id": "f6b727e6b3184fc391c5c192e90690f8",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 6,
  "memory_type": "entities"
}
-->