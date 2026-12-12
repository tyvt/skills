# dsh skills repo
DSH skills 与插件仓库位于 D:/repository/skills，运行目录 `C:\Users\Administrator\.dsh\skills` 指向它；截至 2026-11-27T12:28:29+08:00 审计有效，`skills/README.md` 与 `dsh/AGENTS.md-100` 确认 worktree-snapshot、submodule-commit、memory_audit 事实一致。

## 结构与插件
- 2026-11-14：dsh-token-guard、dsh-cost-meter、dsh-orchestrator、agent-guard 软链到 `~/.dsh/`，零依赖；规则/参数/升级见 agent_guard 与 cost_meter 实体卡。
- 2026-11-09 增 dsh-context v0.83.0、含 audit-tokens.mjs 的 token-frugal、新 token-optimizer；2026-11-11 增 agent-cost-hygiene（大文件/grep 保护）、zentao-analyzer（数据查询阻断门）、submodule-commit（commit→build→resolve 顺序）。
- 2026-11-26 增独立 skill deploy-dashboard-audit：audit_dashboard.py 只读 C1-C4 审计 + SKILL.md，软链进 catalog，README.md:25 引用；agent-guard 增 decideDashboardAudit 规则与 dashboardAudit=warn 配置。

## 脚本与规则
- `submodule-commit/scripts/git-ab.mjs` 包装 `git rev-list --left-right --count` 为 ahead=X behind=Y（实测 ahead=8 behind=0），SKILL.md 步骤 0/5 使用（2026-11-11）。
- AGENTS.md 为软链（2026-11-10）；2026-11-11 增开工前 worktree-snapshot、提交用 submodule-commit、Option 1/2/3 用 one-command checks、修改/验证/提交前用 todo_write；DBX.md、SKILL.md、tool-call-hygiene 同步；`~/.dsh/AGENTS.md` 要求文件修改前计划审查并人工确认（2026-11-14）。
- `zentao-resolve.mjs` 增 `--comment-file <path>`/`--comment-b64 <base64>`，保留位置参数兼容，内部转义单引号并去尾随换行，消除 PowerShell 引号问题（审计 P5-19）。
- 2026-11-03 `tool-call-hygiene/audit.mjs` 第 27 行 dayLabel 用 UTC `toISOString` 导致 +08:00 午夜回退前一天，已改 Asia/Shanghai 的 shanghaiYMD；显式日期过滤正确，morning-report.mjs 已正确；提交 cfac153 快进本地 main、删 worktree、未推送。

## 提交与审计
- 关键提交（除注明外均已提交未推送）：86279dd0（bug6369，10 files +245/−12）、832ae94a（reasoning 1.5k brake、DBX manual、SKILL slimming、worktree precheck、cost-meter 10k threshold）、0f3f30e5（bug6401 report increment）、bcab4712（bug6402 P0，领先 origin/main 1）、db769807（cost-meter bareReasoningEscalate、agent-guard repairPwshAtBrace、agent-cost-hygiene）、da9a1757（agent-guard warnPwshBuffering、zentao-resolve 经 file/base64 处理长文本）、6e78f365（session.v4 审计优化，13 files +600/−48，含 git-ab.mjs 与 optimization-landing-2026-11-11.md）（2026-11-10/11）。
- 2026-11-26 提交 dfabac27（8 files：README.md、两 deploy-dashboard-audit 文件、五 agent-guard 文件）已推送 origin/main，ahead/behind=0/0，不同于早期仅本地提交。
- 第二轮审计 2026-11-11 落地（bug6470-like，区别于 bug6452）：14 改 + 2 增文件，含新增 `mcp-gateway/lib/precheck.js`；报告 optimization-landing-2026-11-11-v2.md；token-guard/cost-meter/agent-guard/mcp-gateway 自测通过；未提交未推送，待用户选择（仅提交/提交并推送/暂缓）；细节见“会话审计优化项落地” session event。
- 会话审计：82f91e66（64 tools，86,349 字符）、9bbaca36（51 steps，84 tools，仅 3 steps accounted，199,012）、bug6401（43 steps，约 167k）、门户 H5（23 steps，约 150k）、session.v4.json（bug6452 成功但约 158k 浪费于 repeated reads、大文件 full reads、invalid grep、self-debate；turn1 把 portal compile failure 留给 turn2）（2026-11-10/11）。

## 未结项
- cost-meter 10k 阈值线上仍报 15k；Web 部署需重启以应用 cordis.patch；`dsh/cost-meter/selftest.mjs` 仍有 +52 未提交行但 2026-11-11 自测通过，已安装副本仍需重启。
- `worktree-snapshot/scripts/snapshot.ps1` 成功，输出 `main | dirty=5 | 6e166ee91796`；`submodule-commit/SKILL.md` 仅 7 步清单（2026-11-10/11）。
- 2026-11-26 agent-guard gate 仍需 dsh web 重启才运行时生效，warn 灰度，稳定后 promote 到 block；违规登记清理（C3=32/C4=7）本轮未做，需单独计划（dry-run→apply + credential backfill）。

<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "dsh_skills_repo",
  "source_extraction_id": "5122d0ee1faf4e3db0e402f0ec145dcc",
  "version": 11,
  "memory_type": "entities"
}
-->