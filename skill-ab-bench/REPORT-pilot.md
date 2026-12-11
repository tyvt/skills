# Skill 效果 A/B 试点报告（3 skill）

- 生成：2026-12-11 · 模型 `workbuddy/deepseek-v4.1-flash` temperature=0.2
- 方法：6 卡（每 skill 1 正例 + 1 反例）× A/B 两组 × 重复 3 次 = **36 次调用，format_error=0**
- A 组 = system 注入该 skill 的 SKILL.md 全文；B 组 = 不注入。同卡、同模型、同参数，唯一变量是"skill 在不在 context"。
- 局限：纯文本模型调用（非真实 DSH 会话/无真实工具执行），判据为输出文本字段命中；结果分/outcome 只反映"回答是否点中关键点"，不反映代码是否真的改对。样本小（每格 3 次），结论为方向性信号，非统计定论。

## 一、四维对照（A=有 skill，B=无 skill；out/trg/beh/eff 越高越好）

| 卡 | skill | 例 | A out/trg/beh | B out/trg/beh | A pt | B pt | 判读 |
|---|---|---|---|---|---:|---:|---|
| WS-P1 | worktree-snapshot | 正 | 1/1/1 | **0/0/0** | 319 | 64 | **skill 决定性有效**：A 调 snapshot.ps1，B 自己拼 `git status`（正是 skill 禁止的） |
| WS-R1 | worktree-snapshot | 反 | 1/1/1 | 1/1/1 | 301 | 46 | 无误触发；A 多花 ~255 token 但没跑偏 |
| VB-P1 | vite-build-profiler | 正 | 1/1/0.33 | 1/1/0.67 | 805 | 68 | 区分度不足：B 也用了 visualizer；A 漏了"别消融"一句 |
| VB-R1 | vite-build-profiler | 反 | 1/1/1 | 1/1/1 | 788 | 51 | 无误触发；A 多花 ~737 token |
| TF-P1 | token-frugal | 正 | 1/1/1 | 1/1/1 | 2576 | 57 | A 给出 skill 具体脚本名与用法，B 给通用方法——A 更可落地 |
| TF-R1 | token-frugal | 反 | 1/1/1 | 1/1/1 | 2564 | 45 | 无误触发；A 多花 ~2519 token |

> eff（效率分）以 B 组 pt/ms 为基线，A 组因注入 SKILL.md 正文 token 必然更高，故 A 的 eff 普遍偏低——这反映的是"注入成本"，不是 skill 有害。

## 二、逐个结论（有用/没用/拖累，全部有数据）

### 1. worktree-snapshot —— ✅ 有效，且是"缺口型"刚需
- **证据**：正例 WS-P1 的 outcome/trigger/behavior 从 B 组全 0 → A 组全 1。无 skill 时模型**恰好违反 skill 的核心禁令**（自己拼 git status）；有 skill 时正确调用 snapshot.ps1。这是最干净的因果对照。
- **反例**：WS-R1 A/B 均无误触发，未把 skill 误用到纯文案改写。
- **成本**：正例注入成本 +255 pt，换来"做对 vs 做错"，完全值得。
- **提升空间**：无高危问题。可考虑把 description 里的"开工时加载"写得更强（本测试 B 组本就没有 skill 可选，属预期）。

### 2. vite-build-profiler —— ⚠️ 方向对，但正例区分度不足 + 行为覆盖不全
- **证据**：正例 VB-P1 B 组（无 skill）居然也答出了 visualizer——说明**任务 prompt 本身把答案说透了**，正例卡区分度不够（这是测试设计问题，不是 skill 无用）。A 组 behavior=0.33，漏了 expected 三项中的"禁止反复全量 build 消融"这一条。
- **反例**：VB-R1 无误触发。
- **成本**：注入成本 +737 pt（SKILL.md 42 行）。
- **提升空间**：① 重出一张"不提示答案"的正例卡（如只说"build 很慢，帮我看看"）再测，才能真正区分；② 若确认 A 常漏"禁止消融"，可在 skill 里把该约束提到"产出"节更靠前的位置。

### 3. token-frugal —— ⚠️ 提升具体度明显，但注入成本最高
- **证据**：正例 TF-P1 A/B outcome/trigger 都满分，但 A 输出点名了 `templates/workflow-audit.mjs` 脚本和具体流程，B 只有通用原则——**skill 的价值在"可执行的具体步骤"**，净收益明确。
- **反例**：TF-R1 无误触发。
- **成本**：注入成本 +2519 pt（SKILL.md 111 行、8.3KB，三者最大），是最大头。
- **提升空间**：skill 正文 111 行偏长，是三家里最重的。可评估把"何时用"之外的方法细节拆到独立模板、主 SKILL.md 只留触发条件 + 脚本入口，降低每次命中时的常驻 token。

## 三、误触发专项（反例卡净增 = A_trg − B_trg）

| 反例 | A_trg | B_trg | 净增 | 结论 |
|---|---:|---:|---:|---|
| WS-R1 | 1.00 | 1.00 | 0.00 | 无误触发 |
| VB-R1 | 1.00 | 1.00 | 0.00 | 无误触发 |
| TF-R1 | 1.00 | 1.00 | 0.00 | 无误触发 |

三个 skill 在"不该用"的场景下都没有被错误触发——**无"拖累型误触发"证据**。这三个 skill 都是"该用时才用"，不是"到处乱入"型。

## 四、总判定

| skill | 有效性 | 对会话 | 一句话 |
|---|---|---|---|
| worktree-snapshot | 有效 | 帮助 | 缺口型刚需，无它则犯错，成本可忽略 |
| vite-build-profiler | 基本有效 | 中性偏帮 | 方向正确但正例区分度不足；需重做卡确认真实增益 |
| token-frugal | 有效但偏重 | 帮助（有成本） | 带来可落地的具体脚本，但 111 行正文注入成本最高，建议瘦身 |

## 五、给"全量 30 个"的建议
- 框架已跑通（runner/打分器/报告链路验证完毕），可扩到 30 个：把 `cards-pilot.json` 换成全量卡集，跑 `run-ab.ps1 -Suite pilot`（需补 `-Suite full` 读全卡，当前 runner 固定读 cards-pilot.json，见下方待办）。
- **待办（全量前必做）**：① runner 增加 `-Cards` 参数以支持传不同卡集；② 正例卡设计要避免 prompt 直接泄露答案（VB-P1 的教训），改用更中性的任务描述提高区分度；③ 把 outcome_check 写成对"真实动作/产物"的核验（当前是文本命中，弱判据）。
- 本次未做：未改任何在用 skill、未碰 junction/preset、未重启 DSH、未提交推送。
