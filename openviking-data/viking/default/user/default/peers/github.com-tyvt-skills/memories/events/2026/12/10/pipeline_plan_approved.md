# Summary
On 2026-12-10, the extract pipeline optimization plan was approved with human_confirmed=true, review_verdict=pass, and review_score=88. The plan covered removing the fake write timeout with readback verification, adding root-cause changed-files signals, and adding category filtering. Its approved_sha256 was bfa1863da810f0c1854039064c567057fc257233f9a5eeb514bda8ddbdd5f49a.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ---
status: approved
session_id: session-a43cc2b1-add8-4b66-94df-74843c1a6a4d
workdir: D:\repository\skills
human_confirmed: true
review_verdict: pass
review_score: 88
approved_sha256: bfa1863da810f0c1854039064c567057fc257233f9a5eeb514bda8ddbdd5f49a
---

# 提取管道优化：去假超时 + 根因文件列表信号 + 按类过滤

## 1. 前因后果
三类扩展已落地并单仓验证（commit 6ff2471fd），但距 141 仓批量有两个硬阻塞：写入每条走 `ov write --wait`，实测 120s 假超时（1 万条候选不可行）；根因类仅 36 条候选、纯 message 召回缺证据链。需在批量前修写入策略、补轻量 diff 信号、支持按类小批验证。

## 2. 现状与证据
- `extract_decisions.py:186` `_write_with_retry` 调 `ov(["write", uri, "--from-file", tmp, "--wait"])`；`write_memory.py:31` subprocess `timeout=120`；单仓验证命中 Request Timeout，回读确认落库（假超时）。
- `extract_decisions.py:28` 从 write_memory 导入 `ov/check/URI_PREFIX`；`:136 make_memory` 可选分类字段；`:209 process_repo` decision 优先 + 分类路径。
- 本地全量计数（无网络）：decision=1934、bug_fix=7232、config=2193、deploy_env=697、bug_root_cause=36（源：临时脚本 import 模块、stub ov，读 141 仓 git log）。
- `git` 可用：`_git(path, "log"/"show", ...)` 现成（`:91`）。
- 硬约束：decision 的 `dedup_key`/`URI_PREFIX`/`done_sha`/`decisions` 语义与输出逐字不变；不改 `write_memory.py` 默认决策路径。

## 3. 实施方案
1. **去假超时**：`_write_with_retry` 去掉 `--wait`（提交即返回的异步写入），保留对真实 `RuntimeError`（非 timeout）的重试；**`TimeoutExpired` 不视为成功也不静默吞掉**：记入 `pending_uris` 交由回读判定，不直接抛错中断整批。新增分批回读 `verify_written(uris, retries=3, delay=2)`：本批写入 URI（含 `pending_uris`）分批 ≤20 `ov read`，失败项有限重试，仍未读到记入 `verify_failed` 并在 summary 打印；不静默吞掉落库失败。
2. **根因文件列表信号（仅 bug_root_cause）**：新增 `_changed_files(path, sha)` 用 `git show --stat --format= <sha>` 取变更文件列表（截断前 12 个）；解析规则明确：重命名取 `=>` 右侧新路径、路径含空格保留、合并提交（`git show -m` 无输出）回退为空列表、`git` 失败/编码异常回退为空列表并写 stderr 一行警告，绝不因此中断提取。`make_memory` 增可选 `changed_files` 入 frontmatter（键 `changed_files`，逗号分隔），仅分类路径传入；**decision 路径不传此参数，输出逐字不变**（已落库的 405 条决策不回改； Retrofit 需另行确认）。
3. **按类过滤**：`argparse` 增 `--cat`（逗号分隔，值域 bug_fix/bug_root_cause/config/deploy_env/**decision**），解析后**校验白名单**，非法值 `argparse.error` 退出。`cats_filter` 作用于两条路径：含 `decision` 才走 decision 分支、仅列分类时**跳过 decision 提交**（故按类小批不混入决策写入）；默认 None = 全类（现有行为不变）。`--check` 打印类清单。
4. `selftest` 增（均离线 stub，不联网）：`_changed_files` 解析（重命名/空格路径/合并空输出/git 失败回退并警告）、`--cat` 白名单校验、`cats_filter` 对 decision 与分类路径各自的过滤断言、`verify_written` 失败注入（stub `ov.read` 前 N 次失败）断言重试次数与 `verify_failed` 输出；decision 键不变断言沿用。

## 4. 验证计划
- `python -m py_compile extract_decisions.py` + `--selftest`（全绿）。
- 小批：`extract_decisions.py --only estate-manage-v3 --cat bug_root_cause --limit 3` 核对 frontmatter `changed_files` 与根目录落点；`verify_written` 回读本批 URI 确认落库、失败项打印。
- 单仓 `--cat config --dry-run` 抽验其它类未受影响；非法 `--cat` 值验证报错退出；`memory_audit.py stats` 无回归。
- 改动落 Git 主仓（已 push 基线），逐路径暂存、零填充核对、`GIT_EDITOR=true`，commit 后 `git push -q origin main`，核对 `ls-remote`。
- build 不适用（纯 Python）；前端验证门不适用。

<!-- MEMORY_FIELDS
{
  "event_name": "pipeline_plan_approved",
  "goal": "Record plan approval",
  "summary": "On 2026-12-10, the extract pipeline optimization plan was approved with human_confirmed=true, review_verdict=pass, and review_score=88. The plan covered removing the fake write timeout with readback verification, adding root-cause changed-files signals, and adding category filtering. Its approved_sha256 was bfa1863da810f0c1854039064c567057fc257233f9a5eeb514bda8ddbdd5f49a.",
  "ranges": "1-20",
  "source_extraction_id": "a13ccde69fe848199cbdce468584cc37",
  "version": 1,
  "memory_type": "events"
}
-->