# extract_decisions.py 无正文记录诊断
针对 extract_decisions.py 在无正文 commit 上无法产出决策记忆问题的诊断结论与 2026-12-12 修复进展。

## 问题现状
- 计划第2节现状：extract_decisions.py 在无正文 commit 上产不出任何记忆（园区V0 实测 2067/2084 条为空正文），扩仓批次 12 仓全部 written=0；不修 parts[3] 的 \x1f 残片清洗并补上 skipped 归因，无法判断扩仓是真无料还是缺陷。
- extract_decisions.py:290 格式串 %H%x1f%ad%x1f%s%x1f%b%x1e；无 body 时 %b 产出空，git 输出以 \x1f\x1e 结尾；:296 `parts = rec.split("\x1f", 3)` 实测并非只得 3 段（原「3 段 split 丢弃记录」不准确），:297-298 的 `len(parts) < 4` 实际不会触发；hop1 diag 脚本按「\x1f 切后段数 <4」口径与 rec.split("\x1f", 3) 不同，records_with_lt4_parts=2067 / commits_parsed=2084 实为「空正文记录数」而非被 :297 丢弃；records_hit=6（仅 6 条有 body 的 commit 进入分类）才是真实信号量；园区V0 有 632 条中文 bug 信号 commit，--dry-run 输出 written=0 skipped=0。补证：园区V0 全仓 2084 条 git log 输出全部含 4 段，空正文记录 parts[3] 恒为空字符串，真实丢弃点在 :337-338（classify_categories 对空 body 无信号即 continue）与 :355（check() 校验拒绝）。

## 诊断细节
- selftest 现状：extract_decisions.py:377-499，用例 3（:446-472）的 mock log 每条都带 \x1fbody，未覆盖无正文分支；process_repo() 为模块级函数（:285），parts 为局部变量，selftest 通过 globals()["_git"] 注入 mock。
- TEMP 目录 `C:\Users\ADMINI~1\AppData\Local\Temp` 缺少 mempipe-diag4.py 和 mempipe-expand-batch1.ps1，存在 mempipe-expand-batch1.log（1352 字节），记录门户、苏住房、园区、i淮安等多个仓库 sec=0 的处理日志。

## 修复进展
- 2026-12-12 执行进展：state 已备份至 TEMP `extract_state.bak-hop2-20261212111208.json`；诊断修正——`rec.strip()` 已去除尾部 `\x1f`（Python 视其为空白），空正文记录经 strip 后成 3 段，真实修复点为 `len(parts)==3` 补空 body 并把 no_signal 计入 skipped；已应用 parts 解析修复、SKIP_REASONS 四键记账与 `skipped == sum(SKIP_REASONS.values())` 断言，脚本增至 569 行；2026-12-12 末尾代码（:540-605）显示 selftest 打印 `selftest OK`，覆盖原六项、三类召回、禅道 id、跨类隔离、decision 键不变、分类字段、state 及 v3 的 rename/白名单/cats 双路/pending/timeout/回读；main() 的 --cat 支持 bug_fix/bug_root_cause/config/deploy_env/decision 五类、默认全类。
- 2026-12-12 代码探查补充：`extract_decisions.py` 的 selftest 断言 dedup_key 归一化（`决定改为幂等！` 与 `决定改为幂等` 等价）、`_dedup_hit` 剔除 ov search 输出首行 `cmd:` CLI 回显（该行必含 ck，否则恒真误判）、真实结果正文命中判为重复。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "extract_decisions_diagnosis",
  "source_extraction_id": "7e308635896a4b8a8b997b09cc337c56",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->