# common-framework（实体记录）
common-framework é um submódulo do sistema 园区V2H5 que expõe APIs comuns de mensagens para os demais serviços.

## API de mensagens
- `RemoteNoticeService.java` em `common-framework-api` declara `@PostMapping("/addFinishedMsg")` e `JsonResult<Long> addFinishedMsg(@RequestBody @Validated(Insert.class) SysMsgDto sysMsgDto)`.
- `RemoteNoticeFallbackFactory.java:46` fornece fallback para `addFinishedMsg` retornando `JsonResult<Long>`.
- `SysMsgApiImpl.java:185-186` em `common-framework-server` implementa a API e chama `sysMsgService.addFinishedMsg(sysMsgDto)`.
- `SysMsgService.java:71` declara `Long addFinishedMsg(SysMsgDto sysMsgDto)` e `SysMsgServiceImpl.java:369` contém a implementação.

## Codificação de conteúdo
- Comentários em callbacks de `zhi2-autonomy` afirmam que `SysMsgServiceImpl#addFinishedMsg` decodifica `msgContent` em base64.
- Quando o conteúdo não vinha codificado em base64, a decodificação falhava e o valor era persistido como NULL; os comentários citam BUG #5799/#6200.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "serviço",
  "name": "common_framework",
  "source_extraction_id": "853f119cf624473f867c95a1d8f4f5c5",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "serviço",
  "name": "common_framework",
  "source_extraction_id": "853f119cf624473f867c95a1d8f4f5c5",
  "version": 1,
  "memory_type": "entities"
}
-->