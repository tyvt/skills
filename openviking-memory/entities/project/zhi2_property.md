# zhi2-property（实体记录）
zhi2-property é um submódulo backend de imóveis em `D:\repository\estate-manage\zhi2-property`, usado pela consulta de avisos do projeto 家园区一网通办.

## Visão geral
- Consulta de avisos, registro de leitura e contrato de propriedade têm cartões separados: `msg_query`, `msg_read_record` e `property_contract_feign`.

## Build e execução
- Build autonomy: `mvn.cmd -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests`, Maven em `D:\sdk\apps\maven\current\bin\mvn.cmd`, JDK Temurin8 em `D:\sdk\apps\temurin8-jdk\current\bin\java.exe`; scripts `.task-state/autonomy-build.cmd` e `.task-state/run-autonomy.cmd`.
- JAR: `D:/repository/estate-manage/zhi2-property/zhi2-property-server/target/zhi2-property-server.jar`; compile `mvn -pl zhi2-property-server -am clean package -DskipTests -q`.
- `clean` é obrigatório por `target/PubLedgerMapper.xml` obsoleto referenciando `PubLedgerListDto`.
- startup `java -Dfile.encoding=UTF-8 -Dspring.cloud.nacos.discovery.register=false -jar <jar> --server.port=9604`; UTF-8 evita `MalformedInputException`; discovery com `register=false` é necessário para Feign achar `common-framework`, senão `/page` retorna 503; Nacos dev `192.168.1.71:8848` legível.
- Em 2026-12-08 o JAR reiniciou em background e começou em cerca de 35s no Tomcat `http-nio-9604`; 404 era esperado sem parâmetros.

## Branches e ponteiros (2026-12-09)
- HEADs atuais: `develop/v2.6.2` = `797c6738aa35b1a836418318ca848bc2e006c485`, `develop/v2.6.2-yuanqu-wg` = `1f283a68a52e1f77c2c2555261626363d4d769dd`, `develop/v2.6.2-yulin` = `d4283e00a8b3a889dad9b8a6aa0d0451540278b0`.
- O commit `1f283a68` (2026-12-09, `feat(msg): 禅道1497公告已读未读-新增已读记录表与标记已读接口`) é requisito do 园区 e pertence apenas a `develop/v2.6.2-yuanqu-wg`.
- O commit `092601d` ("同步14个子模块指针至最新(7418修复+yuanqu-wg拉取+公告已读+维修深链)") trouxe `1f283a68` erroneamente para o gitlink do branch principal; o rollback para `a417922` restaurou o gitlink de `zhi2-property` para `797c6738`, e o commit enviado `e6f1e4f` mantém `797c6738`.
- Histórico do gitlink pai: `a417922` → `797c6738`, `092601d` → `1f283a68`, `e6f1e4f` → `797c6738`.
- `zhi2-property/_review.json` é arquivo não rastreado preservado, sem entrar no commit.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_property",
  "source_extraction_id": "7d65effb61d14d71bc582446df25307e",
  "version": 8,
  "source_extraction_ids": [
    "439179e3d85b4a9492e35ff8c9c1243f",
    "b34e5a0815994a718b457c7add92b74a"
  ],
  "memory_type": "entities"
}
-->