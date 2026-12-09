# szfc-mgmt (苏州市房地产监测V3)
Projeto Maven multi-módulo de monitoramento imobiliário de Suzhou, localizado em D:\repository\苏州市房地产监测V3.

## Identidade
- groupId `com.zhishu`, artifactId `szfc-mgmt`, versão raiz 3.0.0
- Parent: `org.springframework.boot:spring-boot-starter-parent` 3.2.4
- Módulo `zhi3-prefund`: versão 3.0.0-SNAPSHOT, com parent `szfc-mgmt` 3.0.0

## Convenções de versão
- Ao alterar a versão base, sincronizar o `<version>` do `<parent>` de todos os submódulos (por exemplo, `mvn versions:update-child-modules`)
- Dependências entre submódulos não declaram `<version>`; são resolvidas centralmente no dependencyManagement raiz
- Ao alterar a versão de um módulo, modificar o `<version>` no pom correspondente

## Dependências e artefatos locais
- Gerencia Spring Cloud, Spring Cloud Alibaba, Seata, dynamic-datasource, MySQL e Dameng (`DmJdbcDriver18`)
- Módulos comuns versionados por propriedades: common-utils, common-api, common-gateway, common-framework, common-flowable
- Artefatos locais em `D:\maven-repo\com\zhishu\`: common-*, data-property-*, service-expand-*, zhi1-commons, zhi2-*, portal, szfc-mgmt

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "projeto de software",
  "name": "szfc_mgmt",
  "source_extraction_id": "202fe3bd4bb345fb9da2c9e51d8dc9e3",
  "version": 1,
  "memory_type": "entities"
}
-->