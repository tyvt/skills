---
audit_status: valid
last_checked: 2026-11-27T22:14:24+08:00
verdict_note: skills orchestrator 命中 stallMs/warnCapMs/orchestrate/timeout/callPython，插件配置属实
---
# dsh orchestrator 插件
dsh（DeepSeek Harness）的编排插件，提供 callPython 能力并管理 Python 调用的超时、停滞与预警。
## 配置项
- stallMs：硬停滞超时，由 45000 改为 120000，解锁 plan_review 静默推理误杀
- timeoutMs：调用硬超时；warnCapMs：预警阈值，默认 240000（P90 依据），设为 0 可禁用
## 拒绝与预警标记
- 超时 reject 前置 `[orchestrate/timeout] elapsed=Ns op=...`，停滞 reject 前置 `[orchestrate/stall]`
- callPython 透传 payload.op（`const op = payload?.op || 'full'`），原消息主体保留
- warnCapMs 到点只打 `[orchestrate/warn] elapsed=Ns op=...`，不终止调用、不改返回
- 2026-12-11：宿主直跑 grep 绝对路径被编排门禁拦截（ORCHESTRATION_REQUIRED），须走 orchestrate op:"full" 才真实执行 pwsh/命令/检索；op:"tool" 仅做纯文本加工、不执行命令；单文件窄查询可豁免。
- 2026-12-11：任何项目、任何 cwd 下首次落地代码/样式改动前必须先 todo_write 列计划，否则 edit 被 guard 拦截。
## 已知问题
- plan_review 机器审核通道曾不可用：reviewer 的 Flash 模型（网关仅有 Flash 级）返回空（model:null, ok:false）；2026-11-25 改用 workbuddy/hy4flash-free 作审核模型跑 plan_review，86 分通过
## 验证与归属
- 假 bridge 超时实测 `[orchestrate/timeout]`、warnCapMs=500 实测 `[orchestrate/warn]` 均通过
- 涉及文件：orchestrator/lib/index.js、orchestrator/lib/config.js、orchestrator/cordis.patch.yml
- 所属项目：dsh；来源会话：2026-11-12

<!-- MEMORY_FIELDS
{
  "category": "程序工具",
  "name": "dsh_orchestrator_plugin",
  "source_extraction_id": "7c78efaa001a4144b389a3033bee5b49",
  "version": 3,
  "memory_type": "entities"
}
-->