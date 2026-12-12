# 多仓库记忆提取管道扩仓 hop1 交接
github.com-tyvt-skills 的多仓库记忆提取管道扩仓链于 2026-12-12 接续 hop1，接收交接文档并局部排查阻塞缺陷；本跳未改代码、未跑批次。

## 链元信息与目标
- 用户 2026-12-12 09:47 说「我目前的仓库批量抽取完成了哪些，还有哪些可做，总结一下」，随后回「按你的建议做吧」采纳 P0 建议：对零覆盖仓扩仓补提，先门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查。
- chain_id=多仓库记忆提取管道扩仓，hop=1，maxHops=10；完成判定＝园区系 12 仓在 OV 中产出记忆且抽查召回非空、批次日志无失败行；新会话第一步：回报目标与第 4 节待办，不重跑第 3 节盘点。
- 约束：单写进程（不得起第二个 extract_decisions.py）、写入走 --wait 不用旁路、每批后 extract_state.json 自动落盘、不设终止跳数外的自动收尾；改代码须先出计划→plan_review→用户确认→再改（AGENTS.md 硬门）。

## 盘点结论（已完成，勿重跑）
- 原管道已收敛：`$env:TEMP\mempipe-hop16-loop.state.json`＝{"status":"converged","counts":4099}；extract_state.json done_sha=466、category_done=3633；无 extract_decisions.py 进程。
- OV 实枚举合计 2206：bug_fix=1275、config=542、decisions=321、deploy_env=63、bug_root_cause=5（根级，桶内 19 条 find 检索不到）。
- 仅 17 仓名有记忆（zhi2-web-admin 1169、zhi2-mobile-shimin 316、data-property 268、zhi2-property 173 等）；`D:\repository` 共 81 组，按「组内无子模块则导组自身」应覆盖 74/81，实际 26/81。
- 55 组零覆盖：49 组自身即 git 仓（园区/太仓/宿迁/昆山系、苏州租赁一件事系、i淮安/iHome/苏找房系等），6 组共享子模块（zhi2-mobile-visitor、zhi2-mobile-admin-h5-c-unlimited、wygl-wxxcx-dev-slh）。

## 阻塞缺陷与修法（P0，本跳最重要产出，未修）
- extract_decisions.py:296 的 `parts = rec.split("\x1f", 3)` 只产 3 段（末段空串被 split 丢弃），第 297 行要求 len(parts)≥4 才继续 → 正文 %b 为空的 commit（占绝大多数）被整体跳过。
- 证据：mempipe-diag4.py → records_with_lt4_parts=2067/commits_parsed=2084、records_hit=6；园区V0 有 632 条中文 bug 信号 commit，--dry-run 却 written=0 skipped=0。影响：未修此行前扩仓无法产出任何记忆；历史上大量仓「跑完无写入」可能同因（存疑未验证）。
- 修法（未实施）：第 296 行改为 `parts = rec.split("\x1f")` 后补齐 4 段（`parts += [""] * (4 - len(parts))`），并补 selftest：无 body 的 commit 必须能进入分类路径。
- 目录结构纠正：discover()「子模块优先」在 Windows 并列布局下不生效，扩仓只需 --only <组名>，无需 group/name。

## 待办与已知坑
- 顺序：修缺陷→重跑 batch1（园区V0→园区V2H5→园区V0H5→园区V0APP后端→园区表决H5→苏州市区租赁一件事H5→租赁一件事V0/V1→i淮安H5→iHome小程序/PC→苏找房web；脚本 `$env:TEMP\mempipe-expand-batch1.ps1`）→扩其余 43 组→每批 agent_recall_rerank 抽查（scope 默认 bug_root_cause）。
- P1 分类扩面（config.yaml:49 仅 4 类，决策信号 because/改为/权衡/回退到只落 decisions 321 条）；P2 bug_root_cause 结构损坏（桶内 19 条 ov find 检索不到、根级 5 条截断丢仓名）；P3 跨仓污染（MicroCommunityWeb top 全为 zhi2-web-admin，无仓级过滤）。
- 坑：不要用 --only zhi2-web-admin 探覆盖（18 组同名跑全部）、不要信 --dry-run 的 written=0（缺陷下恒为 0）、不要并发第二写进程或 kill 存活 writer。
- 坑：ov ls 按 40 列折行（...-bug_root_cause.\nmd），按 ^\d+\. file 计数而非 .md$；PowerShell 中 "string".Contains([char]0x1f) 恒为 True（转 int），分隔符判定用 Python；不要整读 extract_state.json（486KB）；盘点结论已固化勿重跑递归枚举。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop1交接",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "e4d7f4fea2964a4b9e656f205eeb8269",
    "fd2607f45d314b4a89f5b5fe609f85db"
  ],
  "source_extraction_id": "10d18c3126864e27a03ab2395e70c8d4",
  "version": 3,
  "memory_type": "entities"
}
-->