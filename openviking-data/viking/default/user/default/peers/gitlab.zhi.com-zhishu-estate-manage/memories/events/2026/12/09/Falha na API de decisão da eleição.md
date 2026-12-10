# Falha na API de decisão da eleição（记录）
Em 2026-12-09 17:29:45, o usuário relatou uma exceção na requisição ao endpoint `api/v2.0/autonomy/ownerCommitteeElection/decision` com `complexId` 2016093095374884865, `complexName` 花海家园, `businessType` 2, `relBusinessName` YWSQ20261209000001, `decisionTitle` e `decisionMatter` iguais a 业委会选举20261209测试9, `decisionType` OPTION, `decisionStartTime` 2026-12-10 00:00:00, `decisionEndTime` 2026-12-11 00:00:00, `decisionBusinessType` 2, `regionCode` 320205 e `committeeElectionId` 2130595203788898304.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: 张国坚 12/9 17:29:45
{{ov_privacy:default:viking://~/privacy/credential/deploy_env-xishan-v2-g-local#/values/backend_gateway}}api/v2.0/autonomy/ownerCommitteeElection/decision

张国坚 12/9 17:29:52
{"complexId":"2016093095374884865","complexName":"花海家园","businessType":"2","relBusinessName":"YWSQ20261209000001","decisionTitle":"业委会选举20261209测试9","decisionMatter":"业委会选举20261209测试9业委会选举20261209测试9","decisionType":"OPTION","decisionStartTime":"2026-12-10 00:00:00","decisionEndTime":"2026-12-11 00:00:00","decisionBusinessType":"2","regionCode":"320205","committeeElectionId":"2130595203788898304"}
接口异常了，查一下原因

<!-- MEMORY_FIELDS
{
  "event_name": "Falha na API de decisão da eleição",
  "goal": "Registrar falha reportada",
  "summary": "Em 2026-12-09 17:29:45, o usuário relatou uma exceção na requisição ao endpoint `api/v2.0/autonomy/ownerCommitteeElection/decision` com `complexId` 2016093095374884865, `complexName` 花海家园, `businessType` 2, `relBusinessName` YWSQ20261209000001, `decisionTitle` e `decisionMatter` iguais a 业委会选举20261209测试9, `decisionType` OPTION, `decisionStartTime` 2026-12-10 00:00:00, `decisionEndTime` 2026-12-11 00:00:00, `decisionBusinessType` 2, `regionCode` 320205 e `committeeElectionId` 2130595203788898304.",
  "ranges": "0-1",
  "source_extraction_id": "2ea04787348a4f3899832d24a40e8c84",
  "version": 1,
  "memory_type": "events"
}
-->