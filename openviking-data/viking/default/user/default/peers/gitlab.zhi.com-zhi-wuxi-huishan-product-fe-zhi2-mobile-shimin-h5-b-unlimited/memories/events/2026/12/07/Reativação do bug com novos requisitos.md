# Reativação do bug com novos requisitos（记录）
Em 2026-12-07 17:54:54, zhunan reativou o bug do ZenTao 7315 (activatedCount=1) com dois novos requisitos: a dica 「现场拍照」 deve ser vermelha, não rosa, e a dica de upload original deve ser removida agora que a dica 现场拍照 existe. O bug permanece ativo e atribuído a tiany, e iniciou-se o novo chain de handoff bug7315-redtip (hop=2/10) para a re-revisão.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...11 |
12 | > http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7315
13 |
14 | 禅道 bug 7315（【苏住房手持端H5】报事报修工单相关需要上传图片的地方都缺少现场照片提示词），status=active，被 zhunan 激活（activatedCount=1，2026-12-07 17:54:54），激活备注原文：
15 |
16 | > 1.现场拍照用红色 不是粉色
17 | > 2.有现场拍照提示词了  原来的上传的提示词需要去除
18 |
19 | 验收口径（zt_bug.steps [期望]）：报修工单、报事工单在退单/反馈进度/回复/完成操作时；巡检、维保、年检维护年检内容时，上传图片旁边都加「现场拍照」，**且原有的上传提示词需要去除**。
20 |
21 | ## 已完成
22 |
23 | 1. 禅道取数（DBX「新禅道」`4027e274-2f63-49e6-8a8d-5f25eb1e6c5e`）：steps、5 张附件（26043/26045/26051/26065/26108）、4 条 action；...

<!-- MEMORY_FIELDS
{
  "event_name": "Reativação do bug com novos requisitos",
  "goal": "Reativar bug de upload",
  "summary": "Em 2026-12-07 17:54:54, zhunan reativou o bug do ZenTao 7315 (activatedCount=1) com dois novos requisitos: a dica 「现场拍照」 deve ser vermelha, não rosa, e a dica de upload original deve ser removida agora que a dica 现场拍照 existe. O bug permanece ativo e atribuído a tiany, e iniciou-se o novo chain de handoff bug7315-redtip (hop=2/10) para a re-revisão.",
  "ranges": "14-16",
  "source_extraction_id": "6227c5cf1b7b4405a1b03059d5c5a835",
  "version": 1,
  "memory_type": "events"
}
-->