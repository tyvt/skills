# zhi2-autonomy-server（实体记录）
Serviço backend citado na integração de mensagens do projeto 家园区一网通办.

## Decisões e eleições
- No commit 40e9e956, DecisionServiceImpl usa msgUrl para mensagens de decisão e eleição e chama deptMsgSendDto.setMsgUrl(msgUrl) nas linhas 1323-1381.
- As URLs geradas incluem /pages_owner/elect/ResultStatistics?id=<decisionId>, /pages_owner/elect/detail?id=<decisionId>, /pages_owner/decision/common/ResultStatistics?id=<decisionId>, /pages_owner/decision/sort/ResultStatistics?id=<decisionId>, /pages_owner/decision/optional/ResultStatistics?id=<decisionId> e /pages_owner/decision/detail?id=<decisionId>.
- Em DecisionServiceImpl linhas 2300-2301, outra mensagem usa /pages_owner/elect/detail?id=<decisionId> com msg.setMsgUrl(msgUrl).
- DecisionManageServiceImpl linhas 1074-1132 gera as mesmas variantes de msgUrl com decisionManageId e também chama deptMsgSendDto.setMsgUrl(msgUrl).

## Publicidade
- PublicityBenefitCallBackServiceImpl, PublicityCandidateConfirmCallbackServiceImpl, PublicityCommitteeVersionCallbackServiceImpl, PublicityMaintenanceCallBackServiceImpl e PublicityRegulationCallbackServiceImpl chamam remoteNoticeService.addFinishedMsg(msg).
- Comentários nesses callbacks exigem codificação base64 do conteúdo do anúncio; sem ela, addFinishedMsg decodifica msgContent e o valor pode virar NULL, conforme BUG #5799/#6200.
- PublicityMaintenanceCallBackServiceImpl linha 78 define msgUrl /pages_sinking_fund/detail?applyId=<applyNo>&stage=<stage>; no frontend foi localizado pages_maint_fund.
- PublicityMaintenanceCallBackServiceImpl também registra que o título vem do tema da publicidade, o escopo é o departamento da comunidade e o status é publicado diretamente.
- PublicityCandidateConfirmCallbackServiceImpl, PublicityCommitteeVersionCallbackServiceImpl e PublicityRegulationCallbackServiceImpl definem msgType=1 e displayLocation=1.


<!-- MEMORY_FIELDS
{
  "category": "serviço backend",
  "name": "zhi2_autonomy_server",
  "source_extraction_id": "aa1d28d56c084ecea4a9aa9932d26a11",
  "version": 1,
  "memory_type": "entities"
}
-->