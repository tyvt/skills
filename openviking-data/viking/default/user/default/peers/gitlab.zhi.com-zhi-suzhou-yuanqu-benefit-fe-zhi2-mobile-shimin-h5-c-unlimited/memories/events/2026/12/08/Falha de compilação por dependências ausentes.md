# Falha de compilação por dependências ausentes（记录）
Em 2026-12-08, a compilação do front-end não foi concluída porque `node_modules` estava vazio e `npm run build` retornou `'uni' is not recognized`; era necessário executar `npm install` antes de validar os quatro arquivos alterados.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...缺依赖记「未执行+原因」。
22 | 3. **前端 build**：`node_modules` 为空（0 条，`@dcloudio`/`.bin/uni` 均缺失），`npm run build` 报 `'uni' is not recognized`。需先 `npm install`（长

[...]

e/miniapp/`，已有 `SecurityUtils`+`remoteCtUserService` 取 idNumber 的业主可见性范式，见 `:86-110`）加 endpoint，内部 `maintenanceApplyService.listProjectApply(projectId, null)`（`MaintenanceApplyServiceImpl.java:226-259`，已做公示/表决过滤、只取未关联项目的申请），映射为 VO；...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...[Notice: revision=905690d40f70509f30ac7cc49df6f1de0c01c68bae5ba4eb1a15c8bbd3f83ab0; bytes=10348.]
22 | 3. **前端 build**：`node_modules` 为空（0 条，`@dcloudio`/`.bin/uni` 均缺失），`npm run build` 报 `'uni' is not recognized`。需先 `npm install`（长任务，后台+watchdog），再 build。**4 个前端文件已改但未验证编译。**
23 | 4. **前端验证门**：agent-browser 实机 → 截图证据 → 用户确认 → 提交推送 + 禅道 1497 回写附图 → 清理过程产物。...

<!-- MEMORY_FIELDS
{
  "event_name": "Falha de compilação por dependências ausentes",
  "goal": "Registrar compilação pendente",
  "summary": "Em 2026-12-08, a compilação do front-end não foi concluída porque `node_modules` estava vazio e `npm run build` retornou `'uni' is not recognized`; era necessário executar `npm install` antes de validar os quatro arquivos alterados.",
  "ranges": "21-23,49-51",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->