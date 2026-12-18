# 可观测信号盘点：本仓规划/issue 类任务的结果与过程信号

- 地图：[#1 量化 OpenViking 记忆对 agent 工作的实际助力](https://github.com/tyvt/skills/issues/1)
- 票：[#3 可观测信号盘点](https://github.com/tyvt/skills/issues/3)（wayfinder:research）
- 基线时间：2026-12-18（Asia/Shanghai）
- 范围：`tyvt/skills` 仓库（`D:\repository\skills`）+ 本机 DSH 数据（`~/.dsh`、`~/.openviking`）

## 口径

- 「现成可采集」＝磁盘上已存在、或工具/API 已直接返回，无需新增埋点。
- 「结果信号」＝交付/关闭/完成率；「过程信号」＝会话步数/成本、工具错误、返工、审计等。
- 只认一手来源：本机文件实际读取与统计、deck 工具实时返回、GitHub API、git 历史。

## 结论

五类信号全部现成可采集，但强弱不同：

1. **结果信号最强**：GitHub issue 字段（state/state_reason/created_at/closed_at/labels/comments/timeline）与 deck map 统计（total/open/closed/frontier/claimed/blocked）直接可算完成率与关闭记录。
2. **过程信号丰富**：会话原始事件流 `session.v4.jsonl.zstd`、投影缓存 `session_projcache`、OpenViking `dsh-session-*` 全文，能取步数/turns/token/工具错误/compaction/goal 轮数；deck 本地存档把票与 `session-<sid>` 关联起来。
3. **质量代理**：git 提交可算 fix 占比与 72h 返工，但当前提交信息 **0 条引用 `#N`**，无法直接把 commit 归因到票。
4. **记忆审计是记忆质量信号**：`memory_audit.py` 的 `audit_status` 只判记忆条目 valid/invalid，不度量任务 outcome。
5. **样本薄**：GitHub 仅 7 张票（1 map + 6 子票），全部 2026-12-18 新建、全部 OPEN、0 关闭记录；`docs/agents` 之外本仓尚无历史 issue 关闭样本。

## 信号清单

### 1. GitHub issue 状态与关闭记录

- **可采集字段**：`number`、`state`（OPEN/CLOSED）、`state_reason`（completed/not_planned）、`created_at`、`closed_at`、`labels[].name`、`comments`、`timeline` 事件（`labeled`/`sub_issue_added`/`closed`/`cross-referenced` 等）、`issue_dependencies_summary.blocked_by`。
- **采集方式**（`gh` CLI，仓内约定见 `docs/agents/issue-tracker.md:3,8-15`）：
  ```powershell
  gh issue list --repo tyvt/skills --state all --limit 100 `
    --json number,title,state,stateReason,labels,createdAt,closedAt,comments
  gh api repos/tyvt/skills/issues/1 --jq '{number,state,state_reason,created_at,closed_at,labels:[.labels[].name],comments}'
  gh api repos/tyvt/skills/issues/1/timeline --jq '.[] | {event,created_at,actor:.actor.login}'
  gh api repos/tyvt/skills/issues/<n> --jq .issue_dependencies_summary.blocked_by
  ```
- **当前基线**（2026-12-18 实测）：7 个 issue（#1 map + #2–#7 子票），全部 `OPEN`，`createdAt` 2026-12-18T02:03:03Z–02:03:22Z，`closedAt` 全 null，`stateReason` 全 null，评论 0 条；#1 timeline 为 1 条 `labeled` + 6 条 `sub_issue_added`。
- **限制**：closed ≠ delivered；须与 labels、notes、commit 交叉核对（`wayfinder-research-ticket-closeout/SKILL.md:21`）。

### 2. Map 子票完成率与 deck 进度

- **`deck_map_snapshot(key="1", detail="thin")`**：返回 `stats{total, open, closed, frontier, claimed, blocked, indeterminate, levels[]}` 与 `children[]{key,state,labels,assignees,blockedBy}`。
  - 基线（关票前）：`total=6, open=6, closed=0, frontier=1, claimed=2, blocked=3`。
- **`deck_issue_get(key=<n>, body="full", blocking=false)`**：返回 `progress{percent, note, updatedAt, entries[]}`、`commentCount`、`relations{parentKey, blockedBy, blocking}`、`originalWords`。当前 6 张子票的 `progress` 均为空（字段已存在，可写）。
- **`deck_issue_list(state, labels, assignee, query, limit)`**：按状态/label/认领人/关键词列薄行。
- **本地存档**：`~/.dsh/mattskillsdeck/work-path/5421f4afbd93ff59.json`（本工作区）记录 `workers[].session`（如 `session-4e27ed4a-b774-417a-acc4-5aa22a9ca718`）与 `entries[]{ticketKey, action(report|plan), actionAt(epoch ms), source(reported|auto), hasWork}`；`deck_work_route` 读取该存档（保留 30 天、上限 2MB，见工具返回 `limits`）。**这是现成的「票 ↔ 会话」关联信号。**
- **限制**：本地存档只含本机 30 天内动过的条目，远端 GitHub 才是真相源（`deck_context` 返回 `backend=github`）。

### 3. 会话日志（dsh-session-* / dsh-context-*）

**(a) 原始事件流**：`~/.dsh/sessions/<encoded-cwd>/session-<sid>/session.v4.jsonl.zstd`

- 本工作区目录 `--D-repository-skills--` 下有 1452 个 `session-*` 目录；当前会话文件实测 184,397 bytes。
- 事件含 `tool/call`、`tool/result`、`compaction/*`、`user/message`、`goal/change`、`assistant/message.data.usage` 等；证据：`token-frugal/SKILL.md:26-30,48-49`。
- 坑：多帧 zstd 追加格式，须按 magic `28 B5 2F FD` 切帧逐帧解（`token-frugal/SKILL.md:30-44`）；`tool/result` 的工具名不在 `data` 上，要回查 `data.message.toolCallId`（`token-frugal/SKILL.md:48`）。

**(b) 会话投影缓存**：`~/.dsh/storages/session_projcache/sessions/session-<sid>.json`

- 实测 1132 个文件；字段值包在 `{ver,seq,val}` 里（`token-optimizer/SKILL.md:17-28`）：
  - `record.rows.tokenUsage.val.totals{uncachedInputTokens, outputTokens, cacheReadTokens, cacheWriteTokens}`
  - `record.rows.sessionStats.val{turns, steps, llmMs, toolMs}`
  - `record.rows.modelSelection.val.lastUsed{provider, model}`
  - `record.rows.contextBreakdown.val.breakdown`、`contextPressure.val`、`title.val`
- 实测当前会话：`turns=2, steps=17, uncachedInputTokens=68,761, cacheReadTokens=1,014,784, outputTokens=11,688`。
- 注意：`sessionListMetadata` 只有 `blank`/`lastPromptAt`，**无 cwd 字段**；按工作区分组需用 `~/.dsh/sessions/<encoded-cwd>/` 目录。

**(c) OpenViking 会话全文**：`~/.openviking/data/viking/default/user/default/sessions/dsh-session-<sid>/`

- 实测 4029 个会话目录；每目录含 `.meta.json`（`session_id, created_at, updated_at, message_count, commit_count, memories_extracted, llm_token_usage, pending_tokens, last_commit_at`）、`messages.jsonl`（`id, role, parts, created_at, peer_id`）、`.overview.md`、`history/archive_*`。
- 可通过 OpenViking `session_history`（`search` / `read` / `overview`）查询会话记录（本会话系统上下文已给出该入口）。

**(d) dsh-context 存储**：`~/.dsh/storages/dsh-context/{overview-cache.v3, price-book.v1.json, recoms.v1.json}`；与 `session_projcache` 同源（`token-optimizer/SKILL.md:15`）。

- **过程信号可选项**：turns/steps、token 用量、工具错误自愈、大结果回灌、重复整读、compaction 试/成/败、goal 轮数（`token-frugal/SKILL.md:12-18,53-55`）。
- **限制**：token/steps 是过程与成本代理，不是任务结果；raw jsonl 需解码；会话→票的映射依赖 deck 本地存档的 `workers[].session`。

### 4. Commit 与返工痕迹

- **采集**：`git log --format='%h%x09%ad%x09%s' --date=iso-strict --name-only --all`
- **基线（实测）**：
  - 316 commits（all refs）；类型：`chore 107`、`feat 82`、`docs 49`、`fix 47`、`other 15`、`config 4`、`orchestrator 3`、`gate 2`、`AGENTS 2`、`refactor 1`、`snapshot 1`、`verifyLoop 1`、`cost 1`、`DESIGN 1`。
  - fix 占比 47/316 = 14.9%；`revert` 提交 0；提交信息引用 `#N` = 0；merge 提交 0。
  - 返工代理：同一非快照文件 72 小时内再次被提交 = 667 次；被改 >1 次的文件 25,976/95,406（`openviking-data/`、`openviking-memory/`、`memory-migration-archive/`、`mnemon-documents/` 快照会放大，应排除）；最高频 `dsh/AGENTS.md` 46 次。
  - 分支：本地 13 个、远端 4 个（含 `fix/*`、`feat/*`、`refactor/*` 一次性分支）。
- **限制**：无 commit→issue 引用，当前无法直接把 commit 归因到票；需新增约定（如 commit body 写 `Refs #n`）或靠 deck 存档/会话记录关联。

### 5. 记忆审计日志（`memory_audit.py` / `audit_status`）

- **工具**：`scripts/memory_audit.py`（307 行），子命令 `select` / `apply` / `stats`（`:5-8`）。
- **记忆 frontmatter 三字段**：`audit_status` / `last_checked` / `verdict_note`（`:33`）；合法值 `{valid, invalid}`（`:37`）。
  - `apply` 写前重读比对正文哈希，不一致则跳过并记 `body_changed`（`:250-260`）；写入后回读确认 `audit_status` 一致才算成功（`:280-289`）。
- **审计日志**：`~/.dsh/cache/memory-audit/audit.jsonl`（`:31-32`），记录 `{at, uri, action, verdict, note}`（`:299-303`）。
  - 基线（实扫）：7,147 行，2026-11-25T16:58:37+08:00 → 2026-12-10T15:27:46+08:00。
  - 分布：`apply/valid 6033`、`apply/invalid 1097`、`apply/suspect 6`、`skip/body_changed 11`。
  - 按天：11-25 92、11-26 989、11-27 2270、11-28 2185、11-29 1588、11-30 3、12-10 20。
- **现状扫描**（live memories，排除 `_archive`）：18,513 个 md → `unchecked 12,993`、`valid 5,519`、`conflict 1`（`entities/.../dsh_pwsh_local.md`，2026-12-15 人工写入 `conflict`，超出脚本二态）。
  - 日志 `apply valid 6033` 与现存 `valid 5519` 的差额来自已删除/迁出的记忆（抽查一条 invalid URI 在 live 盘上不存在）。
- **覆盖率命令**：`python scripts/memory_audit.py stats`（`:306-329`）→ `total / checked / coverage_pct / breakdown`；`stats` 把非 valid/invalid 状态（如 `conflict`）计入 `unchecked`（`:319-322`）。
- **口径差异**：`AGENTS.md` 写「同一 URI 24h 内不重复抽检」，脚本 `select` 默认 `--cooldown-days=7`（`:344`）。
- **限制**：`audit_status` 度量的是记忆条目质量，不是任务 outcome；且只能回答「记忆是否可信」，不能回答「任务是否被记忆帮助」。

### 6. 额外现成过程信号

- **agent-guard 台账**：`~/.dsh/reports/agent-guard-ledger.jsonl`，34,117 行，2026-10-29T02:20:55Z → 2026-12-18T03:01:06Z；字段 `{ts, kind, rule, detail, turn, step}`；rule 分布：`warn 20,339`、`pwsh-buffering 5,851`、`block 2,447`、`drop-undeclared-arg 1,477`、`pwsh-at-brace 961`、`foreground-build 804`。可作过程摩擦/返工代理（按 turn/step 定位）。
- **每日报告**：`~/.dsh/reports/daily-report-YYYY-MM-DD.md`、`morning-triage-*.md`（近 25 个文件），可作汇总索引（未深入验证内容）。

## 证据表

| 需求点 | 来源 | 是否生效 | 依据 |
|---|---|---|---|
| GitHub issue 状态/关闭记录 | GitHub API（`gh` CLI） | 生效 | `gh issue list`/`gh api` 实测；`docs/agents/issue-tracker.md:8-15` |
| issue 依赖/阻塞计数 | GitHub API `issue_dependencies_summary` | 生效 | `docs/agents/issue-tracker.md:11-12`；#1 timeline `sub_issue_added` 实测 |
| map 子票完成率 | `deck_map_snapshot` stats | 生效 | 实测 `total 6/open 6/closed 0/frontier 1/claimed 2/blocked 3` |
| 票级进度 | `deck_issue_get` progress | 生效（字段在，当前全空） | 返回 `progress{percent,note,updatedAt,entries}` |
| 票-会话关联 | deck 本地存档 `workers[].session` | 生效 | `~/.dsh/mattskillsdeck/work-path/5421f4afbd93ff59.json:1` |
| 会话原始事件 | `session.v4.jsonl.zstd` | 生效 | 文件存在（184,397B）；`token-frugal/SKILL.md:26-30` |
| 会话用量/步数 | `session_projcache` JSON | 生效 | 1132 文件；`token-optimizer/SKILL.md:17-28`；实测字段 |
| 会话全文 | OpenViking `dsh-session-*` | 生效 | 4029 目录；`.meta.json`/`messages.jsonl` 实测 |
| dsh-context 缓存 | `~/.dsh/storages/dsh-context` | 生效 | 目录存在；`token-optimizer/SKILL.md:15` |
| commit/返工 | `git log` | 生效（无 issue 引用） | 316 commits / 47 fix / 0 revert / 667 次 72h 返工 |
| 记忆审计状态 | `audit.jsonl` + frontmatter | 生效（仅记忆质量） | `scripts/memory_audit.py:31-37,299-329`；7147 行实测 |
| 过程摩擦 | `agent-guard-ledger.jsonl` | 生效 | 34,117 行实测 |

## 口径变化

- 本票只盘点「现成信号」，不定义最终 outcome 指标（留给 G2「实验协议与判读口径」）。
- 实测发现：GitHub 仅 7 票且全开 → 本仓当前没有历史关闭记录样本；commit 无 `#N` 引用 → 无法直接 commit→票关联；`audit_status` 是记忆质量而非任务结果。
- 记忆审计文档口径（`AGENTS.md` 24h）与脚本默认（7 天冷却）不一致，采集时以显式参数为准。
