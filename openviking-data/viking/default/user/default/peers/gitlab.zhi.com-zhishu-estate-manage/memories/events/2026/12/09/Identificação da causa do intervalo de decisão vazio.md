# Summary
Foi determinado que o motivo pelo qual decisionRangeIds retornava vazio é a inconsistência na criptografia do número de identificação: o estado de login no Redis contém o número em texto claro, enquanto a tabela t_decision_response armazena uma string criptografada com SM4, impedindo a correspondência na consulta de retorno.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...util.HashMap","realName":"����ҵ��","idType":"01","phone":"{{ov_privacy:default:viking://~/privacy/credential/deploy_env-xishan-owner-h5-local#/values/username}}","realNameStatus":"1","idNumber":"320205199001010015"}}

idNumber idx= 31812 -> idNumber":"320205199001010015"}}

idType idx= 31755 -> idType":"01","phone":"{{ov_privacy:default:viking://~/privacy/credential/deploy_env-xishan-owner-h5-local#/values/username}}","realNameStatus":"1","idNumber":"320205199001010015"}}

realName idx= 31737 -> realName":"����ҵ��","idType":"01","phone":"{{ov_privacy:default:viking://~/privacy/credential/deploy_env-xishan-owner-h5-local#/values/username}}","realNameStatus":"1","idNumber":"320205199001010015"}}

phone idx= 31642 -> phone":null,"deptAuthType":null,"terminalType":"C","extensions":{"@class":"java.util.HashMap","realName":"����ҵ��","idType":"01","phone":"{{ov_privacy:default:viking://~/privacy/credential/deploy_env-xishan-owner-h5-local#/values/username}}","realNameStatus":"1","idNumber":"320205199001010015"
ID_NUMBER idx= -1

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 定案。完整因果链已闭合，收尾。

**结论**：`decisionRangeIds` 为空的根因是**证件号加密口径不一致**——登录态证件号是明文，库里存的是加密串，自查回退匹配不上。

**证据链（全部实测）**
1. 登录态 Redis（192.168.1.12:6379，key `user_tokens:2a3b75ba-…`）里 `extensions.idNumber = "320205199001010015"`（明文），realName 乱码是 UTF-8 读取编码所致，不影响。
2. [APPDecisionServiceImpl.java:1006-1023](<zhi2-autonomy/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/service/impl/APPDecisionServiceImpl.java>)：先用明文 idNumber 查 `T_DECISION_PLAYER`（该 decisionId **0 行**）；再回退查 `T_DECISION_RESPONSE`，条件 `DECISION_PLAYER_ID_NUMBER = '320205199001010015'`。
3. 库中该表决唯一一条投票记录 `DECISION_PLAYER_ID_NUMBER = 9AAD7F29...`（64 位加密串），明文≠密文 → 回退查空 → fail-closed 返回 `[]`。而该记录 `DECISION_RANGE_ID=2130548907108220989` 是真实存在的。

**这解释了"部署还是不对"**：新代码按"不信任前端传参、后端自查登录人证件号"加固，但自查用的证件号是明文，与 `t_decision_response` 里加密存储的证件号格式不同，导致合法投票人也被判为无范围。这是代码逻辑缺陷，非路由/部署问题。

**待定**：修复需统一证件号口径（自查时对登录证件号按库内同规则加密后再匹配，或改查表字段）。属代码改动，需你确认后我再出计划。本机服务保持运行（9606 LISTENING，PID 19572）供你测试。

<!-- MEMORY_FIELDS
{
  "event_name": "Identificação da causa do intervalo de decisão vazio",
  "goal": "Explicar o intervalo vazio",
  "summary": "Foi determinado que o motivo pelo qual decisionRangeIds retornava vazio é a inconsistência na criptografia do número de identificação: o estado de login no Redis contém o número em texto claro, enquanto a tabela t_decision_response armazena uma string criptografada com SM4, impedindo a correspondência na consulta de retorno.",
  "ranges": "34-45",
  "source_extraction_id": "5abe8979a6a84959b77697a97072b052",
  "version": 1,
  "memory_type": "events"
}
-->