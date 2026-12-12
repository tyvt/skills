# dsh-token-policy

DSH 技能文档，集中放 token 阈值与编排器路由规则；常驻禁止事项（全仓 grep、递归列 worktree、未验收收尾）在 AGENTS.md，本文件只放阈值。

## 位置与资源
- 基础目录 `C:\Users\Administrator\.`，相对路径 `dsh\skills\dsh-token-policy`，相对路径先按基础目录解析后再用
- 配套 references 按需读：`references/plan-contract.md`（计划审批 4 段式契约与送审/确认流程，写计划或 plan_review 时读）、`references/dual-model-prompts.md`（双模型执行/审核分工 prompt 模板与选型，跨模型编排时读）

## Token 阈值
- 命令输出先过滤或分段，禁止大段结果整段回灌；大文件一次 write 定稿，小改才用 edit
- 单会话步数尽量控制在 100 以内；上下文压力接近窗口 60% 就收尾或新开会话
- 同一会话不中途换模型、不改工具清单，否则整段缓存失效；改 MCP 工具白名单后当前会话不重拉 tools/list，新工具会报 UNKNOWN_TOOL 或 Connection closed，需新开会话而非反复重试
- 单步 reasoning 超约 1.5k tokens 即停，反复自我辩论说明缺事实，先查命令再决策；cost-meter 连续第 2 个纯推理步升级 `[reasoning-watchdog]`，下一步必须调工具
- 截图最后读、一次一张，attachment 打穿 prefix cache；多图任务把读图放上下文尾部

## 编排器路由
- 文件检索、构建与测试、账单查询走 `orchestrate`；执行类一律 `op:"full"`，`op:"tool"` 只做纯文本加工、不执行命令
- 网关 `127.0.0.1:3425` 不可用时才可直接做，须在回复写明不可用及原因，不得静默降级
- `execution:{program,args}` 的 workdir 必须是含 package.json 的前端子模块目录（如 zhi2-web-admin/），否则报 INVALID_EXECUTION
- 单文件 ≤300 行、单条窄命令（如 npx eslint <file>）可直接执行；同一工具同一错误最多重试一次，第二次换方案
- 编码/修复/重构/实现默认先 orchestrate，宿主核对摘要后写入；单行或文案微调可直接改文件

## 运行时守卫与限制
- agent-guard：工具参数形状修复、pwsh POSIX 命令预检、仓库根/容器级 grep·glob 拦截、递归列举拦截、同会话重复整读拦截、ask_user_question 缺 id 自动补 q0/q1
- token-guard：grep 文件 ≥5 且命中 ≥30 才折叠为文件清单+行号（带上下文不折叠）；read 无 offset/limit 时 vue >500 行、其余 >300 行门禁，>500 行带 range 截断兜底
- cost-meter：单步未命中/输出超预算提醒、连续纯推理升级、同 turn 多条检查合并、改文件无构建基线提示、收尾证据不齐提示
- 平台限制：流中截断无法拦截，只能下一步用 cost-meter；skill 正文被截断时保留前 2500 字按已给步骤执行，不整篇重读

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "dsh_token_policy",
  "source_extraction_ids": [
    "656ba470fb814f3a86a991bd892dc860",
    "bbe5063976fa4916a38890350971a6be"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->