# Registro de leitura de mensagens（记录）


# Registro de leitura de mensagens
O componente de registro de leitura do zhi2-property marca avisos e anúncios já lidos para o cliente.

## Objetivo e mudanças
- Objetivo em 2026-12-08 (tarefa `zt1497`): preencher `readFlag` nas linhas paginadas de avisos/anúncios para o cliente saber quais mensagens foram lidas.
- O changelog Liquibase `v2.6.2-zt1497-msg-read.sql` fica em `zhi2-property-server/src/main/resources/liquibase/dm/sql/changelog/`; `master.xml` foi atualizado para registrá-lo.
- Novos arquivos: `MsgReadRecord.java` (entidade, `com.zhishu.property.msg.domain`), `MsgReadRecordMapper.java` (mapper, `com.zhishu.property.msg.mapper`) e `AnnouncementVo.java` (VO, `com.zhishu.property.msg.domain`).

## Serviço e convenções
- `MsgService.java` e `MsgServiceImpl.java` foram modificados para preencher `readFlag` em `page()`; em 2026-12-08 a implementação ainda estava sendo reestruturada após a abertura de um bloco `else`.
- O DDL seguiu convenções Dameng de `liquibase/dm/sql/changelog/知识库表新增.sql`; `BaseDO` (`com.zhishu.mybatis.domain`) fornece campos de auditoria e `@TableLogic`; `PageResult.getRows()`/`setRows()` manipula as linhas.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "componente_de_software",
  "name": "msg_read_record",
  "source_extraction_id": "7d65effb61d14d71bc582446df25307e",
  "version": 1,
  "memory_type": "entities"
}
-->