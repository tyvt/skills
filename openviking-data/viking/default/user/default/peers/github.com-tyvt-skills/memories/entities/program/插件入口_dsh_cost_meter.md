# dsh/cost-meter（实体记录）
DSH 成本计量插件（在 dsh/ 树中是 orchestrator-gate 和 plan-gate 的同级插件），由 github.com-tyvt-skills 维护。包含 lib/index.js、selftest.mjs，以及一个遗留的脏 cordis.patch.yml（不属于当前生效代码）。

## 设计
- lib/index.js：插件入口；跟踪每个会话的使用量、`bigMissStreak`（连续步骤中 uncached > perStepUncachedBudget=10000）。
- selftest.mjs：行为测试框架，使用 mock `ctx`（只有 `on`）；包含 LRU + B2 强制阻断。
- 时序：已验证 dsh-agent-loop/lib/index.js 第 949 行追加 `assistant/message`（usage 更新 `bigMissStreak`）在第 961 行 `tools.execute` 之前（guard 读取更新后的 streak）；不存在 off-by-one。

## B1 和 B2 实现（2026-11-14 落地）
- B1：从 lib/index.js 移除了 `inspectSize` 导出（原在第 105-108 行）；selftest 的 LRU 断言改为行为化（hot-A 保留、s0 为 undefined、s2499 存在）。
- B2：首次通过 `apply()` 内的 `ctx.tools.guard((exec) => ...)` 实施强制拦截，并按 sessionId 读取 `acc`。
- B2 配置：`enforceBigMiss`（默认 true）、环境变量 `DSH_COST_METER_ENFORCE=0` 可禁用、`enforceLedgerPath` 写入 greylist ledger。
- B2 行为：`bigMissStreak >= 2` 时，对不带 offset/limit 的 `read`、不带 path 的 `grep`、`pwsh` 全量 dump（`git log` 不带 `-n`）进行软阻断；edit/write/paged read/path grep/verify/glob/bash 列入白名单。
- B2 清理：通过 `ctx.on('dispose', ...)` 注册 disposer。

## 激活修复：inject（2026-11-16）
- 启动日志报告 cost-meter 出现 `1 entry did not activate`，错误为 lib/index.js:325:17 处的 `Error: cannot get property "tools" without inject`，因此整个插件从未加载。
- 根本原因：lib/index.js:20 声明了 `export const inject = []`，但 apply() 读取 `ctx?.tools?.guard`（:325）并调用 `ctx.tools.guard(...)`（:351）；cordis 对任何未注入服务的访问都会抛错，即使使用 optional chaining。
- 修复：在 lib/index.js:20 使用 `inject = ['tools']`，并在 selftest.mjs 中增加断言，检查 inject 包含 'tools'（旧 selftest 使用的是带普通 tools 对象的裸 mock ctx，从未触发 cordis 的 inject 规则）。
- 同级先例：orchestrator、agent-guard、orchestrator-gate、token-guard、plan-gate 和 mcp-gateway 都声明 inject=['tools']；cost-meter 是唯一的例外。与 orchestrator-gate（2026-11-12）和 token-guard 的 provide 修复（2026-11-13）属于同一类 bug。
- lib/index.js 是真正的源文件：没有 src/ 目录，也没有 build script，package main/exports 直接指向它，因此不会有 build step 覆盖这次修改。
- 验证：node --check lib/index.js = CHECK_OK；node selftest.mjs = ALL PASS，exit 0；plan_review verdict PASS（82/100）；eslint N/A（dsh 树没有 package.json，也没有安装 eslint，因此 node --check + selftest 就是验证方式）。
- Commit 99a0e514 只包含 lib/index.js 和 selftest.mjs，并已推送到 origin/main（ls-remote refs/heads/main 与该 SHA 一致）；cost-meter/cordis.patch.yml 中预先存在且无关的 A2 修改（stepReminderThreshold/askUserLongWaitMs）被有意排除。
- dsh 不是 skills repo 的经典 git submodule（没有 .gitmodules 条目），因此不需要更新父级 gitlink。
- 待确认：DSH Web 重启后，启动日志不应再显示 `1 entry did not activate: cost-meter`。

## 状态（截至 2026-11-14）
- B1 + B2 已实现并验证：node --check exit 0，inspectSize 在 js/mjs 中出现 0 次，selftest 全部通过。
- B1 + B2 的改动仅限于 lib/index.js + selftest.mjs（+149/-8），当时已提交评审，且未进行 auto-commit。

<!-- MEMORY_FIELDS
{
  "category": "program",
  "name": "dsh_cost_meter",
  "source_extraction_id": "bc770cd55b1d44cbbbac2f7efddbb30b",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "program",
  "name": "dsh_cost_meter",
  "source_extraction_id": "bc770cd55b1d44cbbbac2f7efddbb30b",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->