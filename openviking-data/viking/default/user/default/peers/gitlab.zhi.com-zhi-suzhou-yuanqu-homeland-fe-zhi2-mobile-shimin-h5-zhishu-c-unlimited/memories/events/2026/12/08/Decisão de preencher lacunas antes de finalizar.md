# Decisão de preencher lacunas antes de finalizar（记录）
Em 2026-12-08, o usuário decidiu primeiro preencher as lacunas potenciais identificadas e só depois finalizar o trabalho no dev-v2. A principal lacuna: o aviso de fundos de manutenção (维修资金公示) recebe do backend o msgUrl `/pages_sinking_fund/detail`, mas o dev-v2 não tem essa página nem a registrou no pages.json, podendo causar tela branca ao clicar. A decisão veio após o assistente confirmar que o dev-v2 já implementou a cadeia central (1497 links), que a suposição do documento de handover de que o dev-v2 precisaria ser implementado do zero estava errada, e que o endpoint backend getByMsgId existe em ownerCandidateApply. O workspace estava no dev-v2 (a50d085, limpo), com duas alterações do dev-v0 guardadas em stash@{0}.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 核查完成，得到一个与交接文档假设冲突的决定性事实，按文档第 22 行「与用户核对是否只需切换/合入」的指示，必须先与你确认方向，不能盲目实施（文档明令禁止重复开发）。

**结论**：dev-v2 已实现 1497 前端核心链路，交接文档第 22 行「dev-v2 需从头实施」的假设不成立（实测冲突，以文档第 22 行指示为准 → 与你核对，非重跑）。

**关键证据**
- 消息跳转分流已实现：`message/index.vue:193-217` 按后端下发的 `msgUrl` 通用跳转（含 `/pages/`→`/pages_common/` 路径修正），无 `msgUrl` 则降级通用详情。
- 后端契约已闭环：后端 `40e9e956` 的 `DecisionServiceImpl`/`DecisionManageServiceImpl` 已为表决/选举公示下发 `ResultStatistics`/`detail` 的 `msgUrl`；前端 4 类 `ResultStatistics` 页存在且 `pages.json:439-554` 已注册。
- 公告筛选/详情/已读未读均已实现（`announcement/index.vue`、`detail.vue`、`message/index.vue`）。
- 禅道 106206 真实未实现清单仅：⑥⑧⑩→表决结果统计页（后端 msgUrl 已覆盖）、②③预算/决算（你已定走通用详情）、B 公告已读未读（已实现）。交接文档第 23 行「④⑤⑦⑨⑩ 详情页复用聚合接口」与禅道原文不符，以禅道为准。

**潜在缺口（需实测确认，未改任何代码）**：维修资金公示后端下发 `msgUrl=/pages_sinking_fund/detail?...`，但 dev-v2 无该页、`pages.json` 未注册 → 点击可能白屏；候选人/业委会/规约公示未下发 msgUrl，走通用详情（`getByMsgId` 仅对候选人报名有效，其余靠 `getDetail` 显示正文，不受影响）。

工作区现状：已切 dev-v2（a50d085，干净），dev-v0 的两处改动已 stash@{0} 保留。按 clarify-first，请你定方向：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-homeland-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: {"answers":[{"id":"direction","selected":["先补潜在缺口再收尾"]}]}

<!-- MEMORY_FIELDS
{
  "event_name": "Decisão de preencher lacunas antes de finalizar",
  "goal": "Definir direção de implementação",
  "summary": "Em 2026-12-08, o usuário decidiu primeiro preencher as lacunas potenciais identificadas e só depois finalizar o trabalho no dev-v2. A principal lacuna: o aviso de fundos de manutenção (维修资金公示) recebe do backend o msgUrl `/pages_sinking_fund/detail`, mas o dev-v2 não tem essa página nem a registrou no pages.json, podendo causar tela branca ao clicar. A decisão veio após o assistente confirmar que o dev-v2 já implementou a cadeia central (1497 links), que a suposição do documento de handover de que o dev-v2 precisaria ser implementado do zero estava errada, e que o endpoint backend getByMsgId existe em ownerCandidateApply. O workspace estava no dev-v2 (a50d085, limpo), com duas alterações do dev-v0 guardadas em stash@{0}.",
  "ranges": "19-20",
  "source_extraction_id": "9f5e06165dac4d8fbfc0658f8ff68d3e",
  "version": 1,
  "memory_type": "events"
}
-->