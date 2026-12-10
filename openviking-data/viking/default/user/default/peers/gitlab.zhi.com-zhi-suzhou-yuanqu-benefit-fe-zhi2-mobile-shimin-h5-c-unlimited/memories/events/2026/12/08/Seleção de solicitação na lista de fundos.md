# Seleção de solicitação na lista de fundos（记录）
Em 2026-12-08, `src/pages_sinking_fund/apply-list.vue` passou a receber `projectId`/`stage`, mostrar um cabeçalho de estágio, escolher automaticamente quando havia uma solicitação ou abrir `uni.showActionSheet` quando havia várias, e navegar para `detail?applyId=&stage=`.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...data||res.rows` 经 `mapApplyRow` 映射；紧邻 `fetchApplyList` 之后。原 houseId 列表保持不变。
15 |   2. `src/pages_sinking_fund/apply-list.vue`：`onLoad(options)` 接 `projectId`/`stage`；新增 `stage-hint` 头部；`loadList` 有 projectId 走 `fetchProjectApplyList` 否则 `fetchApplyList`；有 projectId 且仅 1 条直跳、多条 `uni.showActionSheet` 选择；`goDetail` 带 `&stage=` 跳 `detail?applyId=&stage=`。模板 `@tap="onCardTap(item)"`。...

<!-- MEMORY_FIELDS
{
  "event_name": "Seleção de solicitação na lista de fundos",
  "goal": "Registrar seleção",
  "summary": "Em 2026-12-08, `src/pages_sinking_fund/apply-list.vue` passou a receber `projectId`/`stage`, mostrar um cabeçalho de estágio, escolher automaticamente quando havia uma solicitação ou abrir `uni.showActionSheet` quando havia várias, e navegar para `detail?applyId=&stage=`.",
  "ranges": "13-15",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->