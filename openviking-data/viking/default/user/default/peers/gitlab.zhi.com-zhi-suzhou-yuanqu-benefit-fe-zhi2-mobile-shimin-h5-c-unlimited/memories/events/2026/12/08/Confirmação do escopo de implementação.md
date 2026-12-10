# Confirmação do escopo de implementação（记录）
Em 2026-12-08, o usuário confirmou a implementação da alteração de msgUrl, da API do lado C para consultar solicitações por projeto, da página de seleção e da interface de anúncios lidos/não lidos; o front-end do lado G não deve ser alterado.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...m=story&f=view&id=1497 ... 公告没有已读未读功能，这个需要加表和接口。根据维修项目查维修申请只有G端接口，本次C端可以仿照写一个新的接口。前端这边如果是跳转到预算维修资金使用公告或者决算维修资金使用公告时，拿到的业务ID可能是维修项目，需要先选择维修申请，然后跳转到对应的维修资金使用详情页面的对应预算或者决算tab。排查一下前端要实现哪些页面，和后端需要改动什么`；后续 `继续实施`。
7 | - 范围经 ask 确认：①msgUrl 改造 ②C端按项目查申请接口 ③选择页 ④公告已读未读 UI 一并做。G 端前端不改。
8 |
9 | ## 已完成
10 | - 排查结论与方案见计划 `D:/plan/园区V2H5/zt1497-msgurl-select-apply-20261208-1115.md`（review pass 86/100，approved_version=2，status=approved/human_confirmed=true，approved_sha256=`a52cb1b4c87ab69bb44e287f7fbceb7b4036a26de82d018bdea0da64b646d077`）。**用户已确认三项（实施+已读UI+后端分支 yuanqu-wg），禁止再问。**
11 | - 后端 msgUrl 改动（hop1 已完成并复核）：`zhi2-autonomy/.../PublicityMaintenanceCallBackServiceImpl....
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...24 |
25 | ## 关键决策与约束
26 | - chain_id=zt1497预算决算深链, hop=3。完成判定=预算/决算公告点击→选申请→跳详情对应 tab + 公告已读 UI 生效 + build 通过 + 用户确认后提交回写。
27 | - 链路终止只以第 4 节「未完成」清空为准，与跳数无关；不设 maxHops、不标最后一跳。未完成非空且再次触顶 → 继续 hop+1 交接；清空 → 回报终止、不排程。
28 | - 计划已 approved/human_confirmed=true，用户已确认三项，**禁止再问**。禅道任务确认通过即默认提交推送+回写，禁止二次问。
29 | - 前端验证门 P0：实机截图+内嵌+用户确认前禁止提交/推送/回写；回写 comment 必须附图。
30 | - G 端前端零改动；概算深链逐字不变；...

<!-- MEMORY_FIELDS
{
  "event_name": "Confirmação do escopo de implementação",
  "goal": "Confirmar escopo",
  "summary": "Em 2026-12-08, o usuário confirmou a implementação da alteração de msgUrl, da API do lado C para consultar solicitações por projeto, da página de seleção e da interface de anúncios lidos/não lidos; o front-end do lado G não deve ser alterado.",
  "ranges": "5-8,52-54",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->