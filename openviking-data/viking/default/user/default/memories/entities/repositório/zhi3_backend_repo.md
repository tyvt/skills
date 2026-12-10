# 苏州市房地产检测V3后端仓库
Repositório Maven multi-módulo do backend V3 em `D:/repository/苏州市房地产检测V3后端仓库`, usado na integração local da story1546 e nas verificações de rotas do projeto 苏房V3.

## Módulos e entradas Spring Boot
- `common-api` → `CommonApiApplication`; `common-flowable` → `FlowableApplication`; `common-framework` → `CommonFrameworkApplication`.
- `common-gateway` → `GatewayApplication`; `data-property` → `DataPropertyApplication`; `zhi3-external` → `Zhi3ExternalApplication`.
- `zhi3-prefund` → `ZhishuPrefundApplication`; `zhi3-presale` → `ZhishuPresaleApplication`.
- `pom.xml` na raiz é o agregador Maven; cada módulo tem sua classe de entrada sob `src/main/java/com/zhishu/...`.

## Contexto de integração
- Na story1546, `zhi3-presale` foi tratado como o módulo mais provável para o controller `/leaseContract/c`, mas a busca ainda era refinada quando a sessão terminou.
- A integração local usou JDK21 `D:/sdk/apps/temurin21-jdk/21.0.13-9.0`, jars existentes de `common-gateway` e `zhi3-presale`, Nacos 8848 acessível e `target/classes` presente.


<!-- MEMORY_FIELDS
{
  "category": "repositório",
  "name": "zhi3_backend_repo",
  "source_extraction_ids": [
    "c7a702b5fadd4ae2a1e68b36f63588da",
    "fe24d887fe5342169556eb7cb71eb47a"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->