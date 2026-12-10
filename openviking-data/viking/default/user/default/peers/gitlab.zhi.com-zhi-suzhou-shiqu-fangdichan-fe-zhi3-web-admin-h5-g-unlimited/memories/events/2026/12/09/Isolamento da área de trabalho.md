# Isolamento da área de trabalho（记录）
Em 2026-12-09, o documento definiu implementar na área principal develop/v3.0.0 e não tocar os três arquivos sujos do módulo de certificados, que pertencem a outra tarefa.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...顺序硬约束。
44 | - 并行 worktree 隔离：用户指定落地为当前主工作区 `develop/v3.0.0`；dirty=3 的证书模块文件属其它任务，禁止触碰。
45 | - 后端仓位置未知：需先定位（OpenViking search / git 配置 / 询问用户），禁止在本前端仓硬找。...

<!-- MEMORY_FIELDS
{
  "event_name": "Isolamento da área de trabalho",
  "goal": "proteger alterações concorrentes",
  "summary": "Em 2026-12-09, o documento definiu implementar na área principal develop/v3.0.0 e não tocar os três arquivos sujos do módulo de certificados, que pertencem a outra tarefa.",
  "ranges": "16",
  "source_extraction_id": "99bb2fb2d00846a580479fda912d3ca4",
  "version": 1,
  "memory_type": "events"
}
-->