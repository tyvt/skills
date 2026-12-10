# estate-manage POM parent（记录）


# estate-manage POM parent
O repositório Maven estate-manage teve em 2026-12-09 um build falsamente verde causado por pais de POM incompatíveis e por um script de CI que escondeu a falha.

## Diagnóstico do build
- Em 2026-12-09, `maven-v2.0.1-build.sh` engoliu erros FATAL do Maven, continuou empacotando e enviando artefatos enquanto o GitLab mostrava `success`.
- O tar.gz enviado tinha apenas 171 bytes e `cp: missing file operand` indicou ausência dos arquivos de origem do pacote.
- A falha era `Non-resolvable parent POM`; 13 projetos não conseguiam ler seus POMs.

## POMs envolvidos
- A raiz `D:\repository\estate-manage\pom.xml` declara `com.zhishu:zhi2-be-parent:2.5-SNAPSHOT` (linhas 7-8) e lista os módulos `zhi2-autonomy`, `zhi2-credit`, `zhi2-evaluation`, `zhi2-external`, `zhi2-maintenance`, `zhi2-property`, `zhi2-benefit-api`, `zhi2-benefit-server`, `common-utils`, `common-flowable`, `common-gateway`, `common-framework`, `data-property` e `service-expand`.
- A raiz também declara Java 1.8, compilação 8, UTF-8, spring-boot 2.6.3, spring-cloud 2021.0.0, spring-cloud-alibaba 2021.1, mybatis-plus 3.5.3.1, mybatis-plus-join 1.4.12 e velocity 2.3.
- 13 submódulos (zhi2-benefit-api, zhi2-benefit-server, zhi2-credit, zhi2-evaluation, zhi2-external, zhi2-maintenance, zhi2-property, common-flowable, common-framework, common-gateway, common-utils, data-property e service-expand) declaram parent `com.zhishu:common-parent:2.6.1-SNAPSHOT` com `relativePath` para o POM superior; `zhi2-credit` apareceu com `./pom.xml` e os demais exemplos com `../pom.xml`.
- `zhi2-autonomy` declara parent `com.zhishu:zhi2-be-parent:2.5-SNAPSHOT` com `relativePath=./zhi2-be-parent/pom.xml`; a contagem foi 13 módulos esperando `common-parent` e 2 esperando `zhi2-be-parent`.
- Não havia diretório ou entrada `.gitmodules` para `parent`, nenhum POM declarava `artifactId=common-parent`, e o histórico da raiz nunca teve `common-parent`.

## Histórico e direção
- O 提交 `6b54e17` (liqiang, 2026-06-09 14:41:47+0800, `feat:所有子模块切到feature/feat-327`) mudou o artifactId raiz de `zhi2-backend` para `zhi2-be-parent`, mantendo `2.5-SNAPSHOT`.
- O histórico também mostrou `13e09fe` e `a27c4a9` removendo módulos, `ef88818` removendo `service-expand`, `3c7af82` removendo `data-property`, e `06a6e81`/`5583267` atualizando o projeto principal.
- Em 2026-12-09, o usuário escolheu corrigir a inconsistência do parent dos POMs e confirmou que submódulos e módulo pai estavam em `develop/v2.6.2`.

## Estado dos worktrees
- Em 2026-12-09, `D:/repository/estate-manage` estava em `develop/v2.6.2`, `dirty=1`, HEAD `092601d4c38e`; `D:/repository/estate-manage-v3` estava `DETACHED`, `dirty=5`, HEAD `9974855d9cc2`.
- Os submódulos estavam em `develop/v2.6.2-yuanqu-wg` com HEADs `c87a7e0ad3be` (common-flowable), `d0a6841375ca` (common-framework), `02d450045305` (common-gateway), `7068865bf4e9` (common-utils), `117268048e95` (data-property), `ebcaebd7d706` (service-expand), `a69ebd6ed969` (zhi2-benefit-api), `dbc1e5839280` (zhi2-benefit-server), `1d0d61a7a092` (zhi2-credit), `d8b17ebd1cdb` (zhi2-evaluation), `cd7decf40110` (zhi2-external), `f8804020f68a` (zhi2-maintenance) e `1f283a68a52e` (zhi2-property, `dirty=1`); `zhi2-autonomy` estava em `develop/v2.6.2`, `dirty=0`, HEAD `38d71a9b2856`.

## Correção do POM e rollback (2026-12-09)
- Em 2026-12-09, após o rollback de `092601d` para `a417922` em `develop/v2.6.2`, os POMs dos submódulos voltaram a declarar parent `com.zhishu:zhi2-be-parent:2.5-SNAPSHOT` (contagem: 0 com `common-parent`, 10 com `zhi2-be-parent`), eliminando a causa raiz do build falsamente verde; o assistente corrigiu sua afirmação anterior de que o problema persistia.
- `zhi2-autonomy/pom.xml` usa `relativePath=../zhi2-be-parent/pom.xml` (sem esse diretório localmente), mas as coordenadas coincidem com o POM raiz e o Maven resolve via reactor/Nexus; os demais submódulos usam `relativePath=../pom.xml`.
- A conclusão foi por checagem estática de coordenadas; nenhuma compilação foi executada na sessão.


<!-- MEMORY_FIELDS
{
  "category": "projeto",
  "name": "estate_manage_pom",
  "source_extraction_id": "243c177938a445d086bd56a7dbb58996",
  "version": 2,
  "memory_type": "entities"
}
-->