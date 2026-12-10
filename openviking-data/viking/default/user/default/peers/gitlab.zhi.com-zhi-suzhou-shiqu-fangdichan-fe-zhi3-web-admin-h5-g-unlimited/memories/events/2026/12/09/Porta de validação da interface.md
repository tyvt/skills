# Porta de validação da interface（记录）
Em 2026-12-09, o documento exigiu que mudanças de UI/interação usem agent-browser, capturas em $env:TEMP com timestamp, caminho absoluto com barras normais, colchetes angulares e extensão .png/.jpg, apresentação e incorporação das imagens, confirmação do usuário, atualização do ZenTao com imagem e limpeza final.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...43 | - P0 前端任务验证门：UI/交互改动必须 agent-browser 实机验证 + 截图落 $env:TEMP（带时间戳、正斜杠绝对路径、尖括号包裹、.png/.jpg 后缀）→ present + 内嵌同发 → 用户确认 → 才回写禅道（comment 必须附图）→ 最后清理产物。顺序硬约束。
44 | - 并行 worktree 隔离：用户指定落地为当前主工作区 `develop/v3.0.0`；dirty=3 的证书模块文件属其它任务，禁止触碰。
45 | - 后端仓位置未知：需先定位（OpenViking search / git 配置 / 询问用户），禁止在本前端仓硬找。...

<!-- MEMORY_FIELDS
{
  "event_name": "Porta de validação da interface",
  "goal": "validar mudanças de interface",
  "summary": "Em 2026-12-09, o documento exigiu que mudanças de UI/interação usem agent-browser, capturas em $env:TEMP com timestamp, caminho absoluto com barras normais, colchetes angulares e extensão .png/.jpg, apresentação e incorporação das imagens, confirmação do usuário, atualização do ZenTao com imagem e limpeza final.",
  "ranges": "15-16",
  "source_extraction_id": "99bb2fb2d00846a580479fda912d3ca4",
  "version": 1,
  "memory_type": "events"
}
-->