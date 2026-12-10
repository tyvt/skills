# Definição dos critérios de conclusão（记录）
Em 2026-12-08, o chain `zt1497预算决算深链` ficou com conclusão condicionada a clique em anúncio de orçamento/balanço final, seleção de solicitação, navegação para a aba correspondente, interface de leitura ativa, compilação aprovada e confirmação do usuário antes de commit, push e atualização do ZenTao.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...24 |
25 | ## 关键决策与约束
26 | - chain_id=zt1497预算决算深链, hop=3。完成判定=预算/决算公告点击→选申请→跳详情对应 tab + 公告已读 UI 生效 + build 通过 + 用户确认后提交回写。
27 | - 链路终止只以第 4 节「未完成」清空为准，与跳数无关；不设 maxHops、不标最后一跳。未完成非空且再次触顶 → 继续 hop+1 交接；清空 → 回报终止、不排程。
28 | - 计划已 approved/human_confirmed=true，用户已确认三项，**禁止再问**。禅道任务确认通过即默认提交推送+回写，禁止二次问。
29 | - 前端验证门 P0：实机截图+内嵌+用户确认前禁止提交/推送/回写；回写 comment 必须附图。
30 | - G 端前端零改动；概算深链逐字不变；...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...listProjectApply(projectId, null)`（`MaintenanceApplyServiceImpl.java:226-259`，已做公示/表决过滤、只取未关联项目的申请），映射为 VO；projectId 空/查不到返回空列表不报错。
39 |   4. `PublicityOwnerServiceImpl` 注入 Feign，新增 `listProjectApply(projectId)` 调 Feign；`PublicityOwnerService` 加签名；`PublicityOwnerController` 加 `@GetMapping("/listProjectApply")` 返回 `JsonResult<List<VO>>`（业主登录态，无 @RequiresPermissions）。
40 |   5. 用户范围校验：优先复用 maintenance 侧按 idNumber/complexCode 过滤；若 plan 要求「projectId 校验当前用户所属小区/项目 dept 范围」，在 maintenance endpoint 用 `projectService.getById(projectId).getComplexCode()` 与当前用户可见 complexCode 比对，无权返回空列表。
41 | - **若 Hop=3 判定必须改落点到 zhi2-maintenance**：属偏离 approved 计划，须先 plan_review + 用户确认，不可静默改。
42 |
[Notice: 21 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=43; omitted=25; matched=67; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "Definição dos critérios de conclusão",
  "goal": "Definir conclusão",
  "summary": "Em 2026-12-08, o chain `zt1497预算决算深链` ficou com conclusão condicionada a clique em anúncio de orçamento/balanço final, seleção de solicitação, navegação para a aba correspondente, interface de leitura ativa, compilação aprovada e confirmação do usuário antes de commit, push e atualização do ZenTao.",
  "ranges": "52-54,64-69",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->