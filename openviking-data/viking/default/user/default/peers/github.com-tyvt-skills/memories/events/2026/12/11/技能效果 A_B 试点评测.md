# Summary
2026-12-11 的 skill 效果 A/B 试点报告（3 个 skill）：模型 workbuddy/deepseek-v4.1-flash、temperature=0.2，6 卡 × A/B × 3 次共 36 次调用、format_error=0。结论：worktree-snapshot 有效、属缺口型刚需（WS-P1 由 B 组全 0 变为 A 组全 1，成本 +255 pt）；vite-build-profiler 方向正确但正例区分度不足（B 组也答出 visualizer，A 漏「禁止反复全量 build 消融」，成本 +737 pt、SKILL.md 42 行）；token-frugal 提升具体度明显但注入成本最高（A 点名 templates/workflow-audit.mjs 脚本与流程，+2519 pt、SKILL.md 111 行）。三个 skill 反例均无误触发，无拖累型误触发证据。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: <path>D:\repository\skills\skill-ab-bench\REPORT-pilot.md</path>
<type>file</type>
<content>
1: # Skill 效果 A/B 试点报告（3 skill）
2:
3: - 生成：2026-12-11 · 模型 `workbuddy/deepseek-v4.1-flash` temperature=0.2
4: - 方法：6 卡（每 skill 1 正例 + 1 反例）× A/B 两组 × 重复 3 次 = **36 次调用，format_error=0**
5: - A 组 = system 注入该 skill 的 SKILL.md 全文；B 组 = 不注入。同卡、同模型、同参数，唯一变量是"skill 在不在 context"。
6: - 局限：纯文本模型调用（非真实 DSH 会话/无真实工具执行），判据为输出文本字段命中；结果分/outcome 只反映"回答是否点中关键点"，不反映代码是否真的改对。样本小（每格 3 次），结论为方向性信号，非统计定论。
7:
8: ## 一、四维对照（A=有 skill，B=无 skill；out/trg/beh/eff 越高越好）
9:
10: | 卡 | skill | 例 | A out/trg/beh | B out/trg/beh | A pt | B pt | 判读 |
11: |---|---|---|---|---|---:|---:|---|
12: | WS-P1 | worktree-snapshot | 正 | 1/1/1 | **0/0/0** | 319 | 64 | **skill 决定性有效**：A 调 snapshot.ps1，B 自己拼 `git status`（正是 skill 禁止的） |
13: | WS-R1 | worktree-snapshot | 反 | 1/1/1 | 1/1/1 | 301 | 46 | 无误触发；A 多花 ~255 token 但没跑偏 |
14: | VB-P1 | vite-build-profiler | 正 | 1/1/0.33 | 1/1/0.67 | 805 | 68 | 区分度不足：B 也用了 visualizer；A 漏了"别消融"一句 |
15: | VB-R1 | vite-build-profiler | 反 | 1/1/1 | 1/1/1 | 788 | 51 | 无误触发；A 多花 ~737 token |
16: | TF-P1 | token-frugal | 正 | 1/1/1 | 1/1/1 | 2576 | 57 | A 给出 skill 具体脚本名与用法，B 给通用方法——A 更可落地 |
17: | TF-R1 | token-frugal | 反 | 1/1/1 | 1/1/1 | 2564 | 45 | 无误触发；A 多花 ~2519 token |
18:
19: > eff（效率分）以 B 组 pt/ms 为基线，A 组因注入 SKILL.md 正文 token 必然更高，故 A 的 eff 普遍偏低——这反映的是"注入成本"，不是 skill 有害。
20:
21: ## 二、逐个结论（有用/没用/拖累，全部有数据）
22:
23: ### 1. worktree-snapshot —— ✅ 有效，且是"缺口型"刚需
24: - **证据**：正例 WS-P1 的 outcome/trigger/behavior 从 B 组全 0 → A 组全 1。无 skill 时模型**恰好违反 skill 的核心禁令**（自己拼 git status）；有 skill 时正确调用 snapshot.ps1。这是最干净的因果对照。
25: - **反例**：WS-R1 A/B 均无误触发，未把 skill 误用到纯文案改写。
26: - **成本**：正例注入成本 +255 pt，换来"做对 vs 做错"，完全值得。
27: - **提升空间**：无高危问题。可考虑把 description 里的"开工时加载"写得更强（本测试 B 组本就没有 skill 可选，属预期）。
28:
29: ### 2. vite-build-profiler —— ⚠️ 方向对，但正例区分度不足 + 行为覆盖不全
30: - **证据**：正例 VB-P1 B 组（无 skill）居然也答出了 visualizer——说明**任务 prompt 本身把答案说透了**，正例卡区分度不够（这是测试设计问题，不是 skill 无用）。A 组 behavior=0.33，漏了 expected 三项中的"禁止反复全量 build 消融"这一条。
31: - **反例**：VB-R1 无误触发。
32: - **成本**：注入成本 +737 pt（SKILL.md 42 行）。
33: - **提升空间**：① 重出一张"不提示答案"的正例卡（如只说"build 很慢，帮我看看"）再测，才能真正区分；② 若确认 A 常漏"禁止消融"，可在 skill 里把该约束提到"产出"节更靠前的位置。
34:
35: ### 3. token-frugal —— ⚠️ 提升具体度明显，但注入成本最高
36: - **证据**：正例 TF-P1 A/B outcome/trigger 都满分，但 A 输出点名了 `templates/workflow-audit.mjs` 脚本和具体流程，B 只有通用原则——**skill 的价值在"可执行的具体步骤"**，净收益明确。
37: - **反例**：TF-R1 无误触发。
38: - **成本**：注入成本 +2519 pt（SKILL.md 111 行、8.3KB，三者最大），是最大头。
39: - **提升空间**：skill 正文 111 行偏长，是三家里最重的。可评估把"何时用"之外的方法细节拆到独立模板、主 SKILL.md 只留触发条件 + 脚本入口，降低每次命中时的常驻 token。
40:
41: ## 三、误触发专项（反例卡净增 = A_trg − B_trg）
42:
43: | 反例 | A_trg | B_trg | 净增 | 结论 |
44: |---|---:|---:|---:|---|
45: | WS-R1 | 1.00 | 1.00 | 0.00 | 无误触发 |
46: | VB-R1 | 1.00 | 1.00 | 0.00 | 无误触发 |
47: | TF-R1 | 1.00 | 1.00 | 0.00 | 无误触发 |
48:
49: 三个 skill 在"不该用"的场景下都没有被错误触发——**无"拖累型误触发"证据**。这三个 skill 都是"该用时才用"，不是"到处乱入"型。
50:
51: ## 四、总判定
52:
53: | skill | 有效性 | 对会话 | 一句话 |
54: |---|---|---|---|
55: | worktree-snapshot | 有效 | 帮助 | 缺口型刚需，无它则犯错，成本可忽略 |
56: | vite-build-profiler | 基本有效 | 中性偏帮 | 方向正确但正例区分度不足；需重做卡确认真实增益 |
57: | t
[token-guard] 结果已截断；logRef=f490995304354fbfa5f1d81f3a8d8990，用 p0_log_read 窄读（2000字符/40行）。

<!-- MEMORY_FIELDS
{
  "event_name": "技能效果 A/B 试点评测",
  "goal": "验证技能有效性",
  "summary": "2026-12-11 的 skill 效果 A/B 试点报告（3 个 skill）：模型 workbuddy/deepseek-v4.1-flash、temperature=0.2，6 卡 × A/B × 3 次共 36 次调用、format_error=0。结论：worktree-snapshot 有效、属缺口型刚需（WS-P1 由 B 组全 0 变为 A 组全 1，成本 +255 pt）；vite-build-profiler 方向正确但正例区分度不足（B 组也答出 visualizer，A 漏「禁止反复全量 build 消融」，成本 +737 pt、SKILL.md 42 行）；token-frugal 提升具体度明显但注入成本最高（A 点名 templates/workflow-audit.mjs 脚本与流程，+2519 pt、SKILL.md 111 行）。三个 skill 反例均无误触发，无拖累型误触发证据。",
  "ranges": "0-23",
  "source_extraction_id": "030132b32fc54e6598c1be3e9cfabecb",
  "version": 1,
  "memory_type": "events"
}
-->