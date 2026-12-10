# 验证门禁 · 下一轮交接（plan-gate commit/push 门控）

> 上一轮（orchestrator-verification-gate-20261114，option 2 范围①②③④⑤）已完成并提交于 `03b35a14`。
> 本文仅交接**计划第 6 步**：plan-gate 拦截 `git commit/push/tag/reset` 等写操作。

## 一、上一轮已落地（可直接复用）
- `dsh/langgraph-orchestrator/src/verify.py` —— `compute_content_sha(workdir, paths=None)`：
  - `paths=None`：`git status --short -z` 采集（NUL 分隔、`R/C new\0old\0` 只取 new、删除记 `<DELETED>`、排除 `_review.json`）。
  - 传 `paths`：只按该固定列表读字节重算，**绝不重采 status**（commit 后文件离 status 会误判为空）。
  - 文本 LF 归一化 / 二进制加标记；返回 `(paths, sha256)`。
- `run_full` 结束时 `_write_review_marker` 成败都写 `workdir/_review.json`：
  `{verified, session_id, run_ts, paths[], content_sha, reason, gaps[]}`。
- 这三个字段（`verified` / `paths[]` / `content_sha`）就是下一轮门禁要读取并校验的凭证。

## 二、下一轮要做的（计划第 6 步原始描述）
参见 `.plan/orchestrator-verification-gate-20261114.md` 第 6 步（第 39 行附近）。要点：
1. `dsh/plan-gate/lib/index.js` 的 `guardTools` 增补 `pwsh`（当前默认只拦 `edit/write/apply_patch`，见 `plan-gate/lib/index.js:39` 区）。
2. `decideInterception` 仅当命令 token 命中 `git` 且为写子命令（`commit|push|tag|reset --…` 等）才拦。
3. 拦截时读取 `workdir/_review.json`：
   - `verified == true` 才放行；
   - 用 `compute_content_sha(workdir, paths=_review.json.paths)` 按**固化列表**重算，比对 `content_sha`；不一致 → 拒（说明验证后被改动过）。
4. 单独 selftest（本轮计划明确「plan-gate 依赖 git 凭证哈希，边界最多，单独 selftest 更稳」）。

## 三、开工前必读
- 计划审批硬门：需为第 6 步**单独出计划** → `orchestrate op:"plan_review"` 送审 → 通过后 `ask_user_question` 人工确认 → 置 `status: approved / human_confirmed: true` 才能改代码。
- 凭证哈希边界（务必覆盖）：
  - commit 后文件离开 `git status` → 必须用 `_review.json.paths[]` 而非现算。
  - `git add`/`commit`/`push` 不改文件字节 → 哈希恒定；内容再改才失效。
  - 路径含空格/引号、重命名、删除、二进制、`_review.json` 自排除 —— 已在 `verify.py` 处理，门禁侧直接复用，勿重写。
- 计划审批边界：仅变更段 + 证据送审，勿整篇重发；同一计划 >3 轮硬拒。

## 四、当前工作树状态（交接时点）
- 验证门禁代码已提交：`03b35a14`。
- 未跟踪/未提交但与本次无关：`README.md`、`tests/test_scheduling.py`（M），`docs/op-tool-execute-design.md`（??），以及本交接文档。
- 测试基线：`pytest dsh/langgraph-orchestrator/tests -q` → 159 passed。
