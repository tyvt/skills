# Contrato de leitura de mensagens da demanda 1497
Cartão técnico sobre o suporte de `readFlag` para anúncios no backend property da demanda 1497 do ZenTao.

## Limitações Do Contrato
- `SysMsgVo` (`common-framework-api/.../SysMsgVo.java:27-198`) não tem `readFlag` nem `msgRangeId`.
- `updateReadFlag` (`MsgRangeServiceImpl.java:138-145`) pertence ao domínio MsgRange e o `msgId` de anúncio não é a mesma entidade, então não pode ser aplicado diretamente a anúncio.

## Implementação Local
- O domínio property cria a tabela de leitura anúncio-usuário `T_MSG_READ_RECORD` com `UK(USER_ID,MSG_ID)`, `/property/msg/page` preenche `readFlag` para o usuário atual e adiciona interface específica para marcar anúncio como lido, sem alterar o domínio MsgRange.
- O código B1 já foi implementado localmente e não está commitado: script Liquibase `v2.6.2-zt1497-msg-read.sql` registrado em `master.xml`, `MsgReadRecord.java`, `MsgReadRecordMapper.java`, `AnnouncementVo.java` (`extends SysMsgVo+readFlag`), alterações em `MsgService`/`MsgServiceImpl` (`page` com `readFlag` e `markRead` idempotente) e `MsgController` (`GET /page` retorna `AnnouncementVo`; `POST /read`).


<!-- MEMORY_FIELDS
{
  "category": "padrão técnico",
  "name": "zt1497_msg_read_contract",
  "source_extraction_id": "eda5fd6812734ec5a5fa9cfc8e74be9f",
  "version": 1,
  "memory_type": "entities"
}
-->