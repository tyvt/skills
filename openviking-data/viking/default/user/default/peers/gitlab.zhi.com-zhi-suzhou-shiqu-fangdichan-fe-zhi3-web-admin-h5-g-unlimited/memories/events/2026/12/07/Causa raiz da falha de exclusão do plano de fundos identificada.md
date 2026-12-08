# Summary
Em 2026-12-07, foi identificado que a exclusão de detalhes do plano de fundos falhava por incompatibilidade no nome do campo de chave primária: o componente frontend AppropriateTable.vue lê row.planDetailId (e item.planDetailId na seleção múltipla), enquanto o backend FundPlanDetailVo retorna fundPlanDetailId. Assim, o frontend enviava [undefined]; o endpoint POST /prefund/planDetail/delete aceita uma lista nua List<Long> e, com ID nulo, não excluía nenhum registro, mas respondia 200 e a linha permanecia. A mudança da API de exclusão para POST com corpo de array nu (commit 98151e3f, 2026-10-25) é anterior ao problema e não é a causa. O backend fica em D:\repository\苏州市房地产检测V3后端仓库, módulo zhi3-prefund.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
98151e3f4 2026-10-25 04:25:08 +0800 fix(api): 删除接口统一为 POST + 裸数组 body...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...ids = selection.map((item) => item.planDetailId)
0a5ade037 (ty          2026-08-27 13:34:52 +0800 289)       this....
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...0a5ade037 (ty          2026-08-27 13:34:52 +0800 292)     handleDelete(row) {
0a5ade037 (ty          2026-08-27 13:34:52 +0800 293)       const planDetailIds = row.planDetailId || this.ids
0a5ade037 (ty          2026-08-27 13:34:52 +0800 294)       this.confirm({})...
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The delete API change predates this bug. The 200-with-no-delete pattern strongly suggests `[undefined]` is sent — i.e. a PK field mismatch. Let me verify the actual field name in the page response from backend source.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...71 |         return JsonResult.success(fundPlanDetailService.update(dto));
72 |     }
73 |
74 |     @Operation(summary = "批量删除用款计划明细")
75 |     @RequiresPermissions("capital:plan:remove")
76 |     @Log(title = "用款计划明细", businessType = BusinessType.DELETE)
77 |     @PostMapping("/delete")
78 |     public JsonResult<Boolean> deleteByIds(@RequestBody List<Long> fundPlanDetailIds) {...
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The backend delete accepts a bare `List<Long>` — so the frontend payload format is correct. Let me check the page VO field name and the query DTO (in case `params` vs `data` matters).
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...21 |
22 |     @Schema(description = "用款计划明细主键ID")
23 |     private Long fundPlanDetailId;
24 |     @Excel(name = "用款计划ID")...
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: Found the root cause. The backend `FundPlanDetailVo` returns `fundPlanDetailId`, but `AppropriateTable.vue` reads `planDetailId` — so `item.planDetailId` is `undefined`, `[undefined]` is sent, backend no-ops but returns 200, and the row persists. Let me confirm the shared component is also used by `planChange` and check its VO field name before deciding scope.
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The backend clearly returns `fundPlanDetailId`, while the frontend reads `planDetailId`. Let me confirm the delete no-ops on null and check what `planChange` passes to this shared table, to scope the fix correctly.

<!-- MEMORY_FIELDS
{
  "event_name": "Causa raiz da falha de exclusão do plano de fundos identificada",
  "goal": "Identificar causa da falha",
  "summary": "Em 2026-12-07, foi identificado que a exclusão de detalhes do plano de fundos falhava por incompatibilidade no nome do campo de chave primária: o componente frontend AppropriateTable.vue lê row.planDetailId (e item.planDetailId na seleção múltipla), enquanto o backend FundPlanDetailVo retorna fundPlanDetailId. Assim, o frontend enviava [undefined]; o endpoint POST /prefund/planDetail/delete aceita uma lista nua List<Long> e, com ID nulo, não excluía nenhum registro, mas respondia 200 e a linha permanecia. A mudança da API de exclusão para POST com corpo de array nu (commit 98151e3f, 2026-10-25) é anterior ao problema e não é a causa. O backend fica em D:\\repository\\苏州市房地产检测V3后端仓库, módulo zhi3-prefund.",
  "ranges": "0,3,5-6,10,62-64,71,79,143,172",
  "source_extraction_id": "07105135d0934cfa812be65622fa8a26",
  "version": 1,
  "memory_type": "events"
}
-->