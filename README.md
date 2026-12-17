# skills

本地技能库与 DSH 插件集合（DeepSeek Harness / WorkBuddy）。

## 技能（skills，每个含 `SKILL.md`）

### 通用 / 工作流
- `decision-options` — 需用户决定的事项一律转成可点击选项框
- `tdd` — 测试驱动开发红绿重构纪律
- `dsh-explore` — 把定位探索外包给只读子代理，主会话只收 ≤30 行结论
- `worktree-snapshot` — 开工前一次性拉全 worktree/子模块快照
- `repo-safety` — Git 提交/推送/worktree 隔离安全底线
- `submodule-commit` — 子模块改动固定提交顺序
- `plan-review-jsonbridge` — 计划经 jsonbridge 直连 plan_reviewer 送审与审批回填
- `matt-pocock-skills-gitlab-init` — 为 GitLab 仓库初始化 Matt Pocock skills 结构

### Token / 成本治理
- `dsh-token-policy` — DSH 会话 token 与编排器路由阈值细则
- `agent-cost-hygiene` — 会话 token/成本卫生（读文件、反空转、构建止损）
- `token-frugal` — 会话 token 用量审计（按未命中/工作流根因）
- `token-optimizer` — token/成本降本清单
- `vite-build-profiler` — 打包慢/包大时先出可视化报告定位真凶

### 前端交付 / 工具
- `web-deploy` — 前端本地交付：禁 dev server，构建后用 nginx UI 部署
- `deploy-env` — 多环境本地端口/网关代理查询（`query_env.py <project> <env>`，端口=port_base+env_index）
- `deploy-dashboard-audit` — 部署看板强制合规审计（缺 conf／网关槽位错配／凭据缺失／网关不通；退出码即门禁）
- `captcha-recognizer` — 图片验证码 OCR（算术/文本型）用于自动化登录
- `tool-call-hygiene` — 工具调用失败自愈手册 + 失败率审计
- `backend-live-verify-cleanup` — 本地后端接口实测与过程产物清理
- `frontend-form-state-forensics` — Vue 表单加载值不一致/Pinia 状态残留排查
- `frontend-layout-geometry-repro` — 后台列表页右侧留白按截图视口复现
- `frontend-live-evidence-verify-cleanup` — 前端修复后实机验证取证与清理
- `dist-served-bundle-forensics` — 判别浏览器实际运行构建产物新老版本
- `maven-local-backend-classpath-boot` — Maven 多模块后端隔离启动与 classpath 引导
- `liquibase-dameng-column-change` — 达梦库幂等新增可空列的 Liquibase changeSet

### 禅道 / 协作
- `zentao-analyzer` — 禅道 Bug/任务分析与回写、批量查询、周报
- `deck-issue-triage` — 用 deck 工具对 GitLab issue 查重、新建 BUG/规划
- `deck-issue-handoff-closeout` — 接续 handoff 时同步 deck issue 分诊状态并收口
- `glab-cross-repo-issue-create` — deck 绑定仓与目标仓不一致时用 glab 建 issue

### OpenViking 记忆
- `openviking-memory` — OpenViking 记忆库文件级快照备份（git 内，换机可恢复）
- `openviking-autostart` — OpenViking 服务不可用时检测并拉起本机服务

## 其它目录

- `dsh/` — DSH harness 的 cordis 插件集合（agent-guard、cost-meter、mcp-gateway、orchestrator、orchestrator-gate、plan-gate、token-guard、token-models 等）。详见各插件 `README.md` / `DESIGN.md`。
- `controller-bench/` — controller 评测基准（非 skill，含运行/打分脚本）。
- `cursor-model-routing/` — Cursor 模型分流测试集与实测矩阵。
- `scripts/` — OpenViking 记忆快照同步等仓库级脚本。
- `openviking-memory/` — 记忆快照（随 git 同步，换机拉取即可用）。
- `openviking-data/` — OpenViking data 全量异地备份（含 memories/peers/sessions/skills/resources + vectordb；`scripts/snapshot-openviking-data.mjs` 每日同步 `--commit --push`）。恢复时复制回 `~/.openviking/data/` 并重启服务。
- `memory-migration-archive/` — 历史迁移归档。
- `data/` — 本地数据。

## 插件链接纪律（单一真相源）

`dsh/` 下插件是唯一源码。web / headless profile 的 `node_modules/dsh-*` 用 junction 指向本目录源码，不保留 C 盘副本。

- **每次 `pnpm install` 之后必须重跑**（pnpm 会把 junction 冲回实体副本）：

  ```powershell
  pwsh -File dsh\scripts\link-plugins.ps1
  pwsh -File dsh\scripts\link-plugins.ps1 -NodeModules "$env:USERPROFILE\.dsh\profiles\headless\node_modules"
  ```

- 必须用 `pwsh`（PS7 / UTF-8），不能用 `powershell`（PS5.1 会把中文串按 GBK 读成乱码）。
- 改完插件源码后需重启 dsh web 才生效。
- 回滚：删掉 junction 再跑 `pnpm install --force` 恢复实体副本。
