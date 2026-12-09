# 园区V2H5
O 园区V2H5 é um projeto frontend H5 localizado em `D:\repository\园区V2H5`, associado a funcionalidades de anúncios e solicitações de msgUrl.

## Estrutura
- Frontend local em `D:\repository\园区V2H5`; planos em `D:\plan\园区V2H5\`.
- Componente de lista de anúncios em `src\components\NoticeList.vue`, com itens clicáveis, estados de carregamento/vazio e ícone `svg/bell.svg`.
- Backend associado em `D:\repository\estate-manage\zhi2-property\zhi2-property-server`, com `MsgController.java` e `MsgServiceImpl.java`.

## Tarefa zt1497
- A tarefa zt1497 trata da seleção/aplicação de `msgUrl` para solicitações; plano `zt1497-msgurl-select-apply-20261208-1110.md`.
- O branch de implementação escolhido foi `yuanqu-wg`, com a interface de status de leitura/não leitura incluída no escopo.

## APIs de Anúncios
- `MsgController.java`: `GET /page` (consulta de anúncios do App) e `POST /read` com `List<Long> msgIds` para marcar como lido.
- `MsgServiceImpl.java`: `markRead` grava `userId`, `msgId` e `readTime` via `msgReadRecordMapper.insert`; conflito de chave única por concorrência é tratado como sucesso.

<!-- MEMORY_FIELDS
{
  "category": "projeto",
  "name": "yuanqu_v2h5",
  "source_extraction_id": "dc6a8153b64046a19e190b3eecfdf4b1",
  "version": 1,
  "memory_type": "entities"
}
-->