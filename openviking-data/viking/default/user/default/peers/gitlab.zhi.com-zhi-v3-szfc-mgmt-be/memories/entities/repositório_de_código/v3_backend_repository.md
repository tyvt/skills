# Repositório Backend de Detecção Imobiliária V3 de Suzhou（记录）
É a base de código backend usada no workspace resolvido do par.

## Localização e módulos
- O cwd resolvido foi D:\repository\苏州市房地产检测V3后端仓库, com cwdSource=workingDirectory.
- O repositório contém os módulos common-api e zhi3-presale; o pom.xml raiz tem packaging=pom.
- O pom.xml raiz lista common-utils, common-api, common-gateway, common-framework, common-flowable, data-property, zhi3-external, zhi3-presale e zhi3-prefund.
- O worktree usado na tarefa story1546 foi 苏州市房地产检测V3后端仓库-wt-story1546-cend.

## Áreas de código observadas
- Código de contrato de locação fica em zhi3-presale\src\main\java\com\zhishu\presale\leaseContract.
- Constantes Flowable ficam em common-api\src\main\java\com\zhishu\commonApi\flowable\api\constant\FlowableConstants.java.
- Em 2026-12-09, o common-framework do repositório principal era um app Spring Boot executável com CommonFrameworkApplication e AuthController em /security/auth; o worktree story1546 excluiu common-framework e common-gateway, então a porta 9213 não tinha endpoint de auth (detalhes na ficha common_framework).

<!-- MEMORY_FIELDS
{
  "category": "repositório de código",
  "name": "v3_backend_repository",
  "source_extraction_id": "edb18236561e499992f88e011e0b589c",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 7,
  "memory_type": "entities"
}
-->