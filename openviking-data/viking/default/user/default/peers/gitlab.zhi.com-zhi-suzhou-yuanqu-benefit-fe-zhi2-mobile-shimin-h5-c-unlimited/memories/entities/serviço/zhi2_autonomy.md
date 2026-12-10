# zhi2-autonomy（实体记录）
zhi2-autonomy é um serviço backend Java Spring Boot do sistema 园区V2H5 que fornece APIs de autonomia, 公示 e decisões para o C-end.

## Controller de proprietário
- `PublicityOwnerController.java` em `zhi2-autonomy-server/.../publicity/controller/` usa `@Api(tags = "C端公示详情")` e `@RequestMapping("/v2.0/autonomy/publicity/owner")`.
- `GET /detail` recebe `publicityId: Long` e retorna `JsonResult<PublicityOwnerDetailVo>` por meio de `publicityOwnerService.detail(publicityId)`.
- `GET /listProjectApply` recebe `projectId: Long` e retorna `JsonResult<List<OwnerProjectApplyVo>>` por meio de `publicityOwnerService.listProjectApply(projectId)` para深链 de公告.
- O controller usa login de proprietário e não aplica validação G-end `@RequiresPermissions`; as páginas ④⑤⑦⑨⑩ compartilham a agregação e renderizam conforme `publicityType`.

## Integração com mensagens
- `DecisionServiceImpl.java` chama `remoteNoticeService.addFinishedMsg(msg)` nas linhas 2305, 2351 e 2378.
- `PreparatoryGroupServiceImpl.java:595` chama `remoteNoticeService.addFinishedMsg(msg)`.
- `PublicityBenefitCallBackServiceImpl.java:81` e `PublicityCandidateConfirmCallbackServiceImpl.java:110` chamam `remoteNoticeService.addFinishedMsg(msg)`.
- `PublicityCommitteeVersionCallbackServiceImpl.java:59` e `PublicityMaintenanceCallBackServiceImpl.java:88` chamam `remoteNoticeService.addFinishedMsg(msg)`.
- `PublicityRegulationCallbackServiceImpl.java:77` chama `remoteNoticeService.addFinishedMsg(msg)`.

## Codificação de公告
- Comentários em `PublicityBenefitCallBackServiceImpl:68`, `PublicityCandidateConfirmCallbackServiceImpl:96`, `PublicityCommitteeVersionCallbackServiceImpl:46`, `PublicityMaintenanceCallBackServiceImpl:59` e `PublicityRegulationCallbackServiceImpl:64` exigem conteúdo de公告 codificado em base64.
- Os comentários afirmam que `SysMsgServiceImpl#addFinishedMsg` decodifica `msgContent`; sem base64 a decodificação falha e o valor é persistido como NULL, citando BUG #5799/#6200.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "serviço",
  "name": "zhi2_autonomy",
  "source_extraction_id": "853f119cf624473f867c95a1d8f4f5c5",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "serviço",
  "name": "zhi2_autonomy",
  "source_extraction_id": "853f119cf624473f867c95a1d8f4f5c5",
  "version": 1,
  "memory_type": "entities"
}
-->