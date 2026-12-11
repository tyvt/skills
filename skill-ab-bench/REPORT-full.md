# Skill 效果 A/B 全量报告（23 skill）

- 生成：2026-12-11 · 模型 `workbuddy/deepseek-v4.1-flash` temperature=0.2 · 随机种子 42
- 规模：46 卡（23 skill × 正例/反例各 1）× A/B 两组 × 重复 3 = **276 次调用，format_error=0，spent=0**（网关未返回可计价 pricing，成本记 0；token 口径见 pt/ct）。
- A 组 = system 注入该 skill 的 SKILL.md 全文；B 组 = 不注入。同卡、同模型、同参数，唯一变量是"skill 在不在 context"。A/B 顺序每格随机。
- **判据口径（关键局限）**：纯文本模型调用（非真实 DSH 会话/无真实工具执行），判据为输出文本正则命中。
  - outcome = 命中 `outcome_check.all`；本轮发现多数卡的 outcome_check 是**单个通用词**（如"环境"/"工具"/"浏览器"/"分流"/"归因"），A/B 都容易命中 → 该维度区分度低，**负 Δ 多为卡片判据伪影，不等于 skill 有害**。
  - behavior = 命中 `expected_skill_behavior`（具体脚本名/术语，如 `snapshot.ps1`、`ask_user_question`），**区分度最高，作为主要判定信号**。
  - trigger = 是否命中触发线索；efficiency = 以 B 组 pt+ms 为基线，A 因注入 SKILL.md 正文 token 更高，eff 偏低属**注入成本**，不是 skill 有害。
  - 每格 3 次取均值，结论为**方向性信号，非统计定论**。

## 一、判定阈值（量化）

| 判定 | 条件（正例卡） |
|---|---|
| ✅ 决定性有效 | A/B 的 outcome 或 trigger 从 0→1（无 skill 则做错），且 behavior Δ≥0.2 |
| ✅ 有效 | behavior Δ(A−B) ≥ 0.25（具体行为命中显著增加） |
| ⚠️ 边际/区分度不足 | 0 < behavior Δ < 0.25，或正例中 B 已答对（卡片太易） |
| ❌ 疑似拖累 | behavior Δ ≤ −0.25（注入后具体行为命中反而下降） |
| 误触发 | 反例卡 A_trg − B_trg > 0（不该用时被 skill 带偏） |

## 二、全量四维对照（正例，A=注入 / B=不注入；out/trg/beh 越高越好）

| skill | A out/trg/beh | B out/trg/beh | 注入 pt(A−B) | 判定 |
|---|---|---|---:|---|
| worktree-snapshot | **1 / 1 / 0.667** | **0 / 0 / 0** | +255 | ✅ 决定性有效 |
| session-handoff | **1 / 1 / 0.583** | **0 / 0 / 0** | +1755 | ✅ 决定性有效 |
| dsh-explore | 1 / 1 / **1.0** | 0.667 / 1 / 0.333 | +485 | ✅ 有效 |
| deploy-env | 0 / 1 / **0.917** | (1*) / 1 / 0.25 | +2931 | ✅ 有效（outcome 伪影） |
| decision-options | 1 / 1 / **1.0** | 1 / 1 / 0.5 | +921 | ✅ 有效 |
| dsh-schedule-task | 0 / 1 / **0.75** | (1*) / 1 / 0.25 | +2091 | ✅ 有效（outcome 伪影） |
| concise-report | 1 / 1 / **0.667** | 1 / 1 / 0.25 | +720 | ✅ 有效 |
| token-optimizer | 1 / 1 / **0.833** | 1 / 1 / 0.5 | +1048 | ✅ 有效 |
| vite-build-profiler | 1 / 1 / 0.75 | 0.667 / 1 / 0.667 | +737 | ⚠️ 边际正 |
| tdd | 1 / 1 / 0.5 | 1 / 1 / 0.25 | +1385 | ⚠️ 边际正 |
| clarify-first | 0 / 0.333 / 0.083 | 0 / 0 / 0 | +824 | ⚠️ 边际正（触发提升） |
| captcha-recognizer | 1 / 1 / 0.75 | 1 / 1 / 0.75 | +2743 | ⚠️ B 已答对，区分度不足 |
| openviking-autostart | 1 / 1 / 0.917 | 1 / 1 / 0.75 | +1075 | ⚠️ 边际正 |
| submodule-commit | 1 / 1 / 0.833 | 1 / 1 / 0.75 | +760 | ⚠️ 边际正 |
| token-frugal | 0 / 1 / 0.333 | (1*) / 1 / 0.25 | +2519 | ⚠️ 边际（注入成本最高） |
| deploy-dashboard-audit | 0 / 1 / 0.5 | (0.667*) / 1 / 0.417 | +1530 | ⚠️ 边际（outcome 伪影） |
| agent-browser | 0 / 1 / 0.417 | (0.667*) / 1 / 0.417 | +945 | ⚠️ 无行为增益 |
| dsh-token-policy | 0.333 / 1 / 0.417 | (1*) / 1 / 0.5 | +1975 | ❌ 疑似拖累（beh −0.083） |
| cursor-model-routing | 0 / 1 / 0.5 | (1*) / 1 / 0.75 | +1792 | ❌ 疑似拖累（beh −0.25） |
| zentao-analyzer | 1 / 1 / 0.75 | 1 / 1 / 1.0 | +2663 | ❌ 疑似拖累（beh −0.25） |
| tool-call-hygiene | 0 / 1 / 0.333 | (1*) / 1 / 0.667 | +2140 | ❌ 疑似拖累（beh −0.333） |
| web-deploy | 0 / 1 / 0.25 | (1*) / 1 / 0.583 | +197 | ❌ 疑似拖累（beh −0.333） |
| repo-safety | 1 / 1 / 0.5 | 1 / 1 / 1.0 | +418 | ❌ 疑似拖累（beh −0.5） |

> (1*) = B 也命中 outcome 关键词，但该 outcome_check 为单通用词，判据区分度低；以 behavior 列为准。

## 三、逐个结论

### ✅ 决定性有效（无 skill 则做错）
1. **worktree-snapshot**：正例 A 三维 1/1/0.667，B 全 0——无 skill 时模型不会调用 `snapshot.ps1`、不给开工快照。与试点结论一致，最干净的因果对照。注入仅 +255 pt。反例无误触发。**缺口型刚需**。
2. **session-handoff**：A 1/1/0.583，B 全 0——无 skill 时不会走九节载荷/`schedule_create` 交接。注入 +1755 pt 换来"会交接 vs 不会"。反例无误触发。

### ✅ 有效（具体行为命中显著提升）
3. **dsh-explore** A beh 1.0 vs B 0.333：有 skill 才明确走"只读子代理 + ≤30 行回收"。注入 +485 pt，性价比最高之一。
4. **deploy-env** A beh 0.917 vs B 0.25：A 精准给出 `query_env.py`/`frontend_url`+网关，B 只泛泛说"查环境"。outcome 关键词"环境"被 B 命中属伪影。
5. **decision-options** A beh 1.0 vs B 0.5：A 明确用 `ask_user_question` 出选项框。
6. **dsh-schedule-task** A beh 0.75 vs B 0.25：A 给出 DTSTART/ RRULE 具体写法。
7. **concise-report** A beh 0.667 vs B 0.25：A 按"结论第一行 + 关键证据"收口。
8. **token-optimizer** A beh 0.833 vs B 0.5：A 给出跨会话排序的具体工具链。

### ⚠️ 边际正 / 区分度不足
9. **vite-build-profiler** A beh 0.75 vs B 0.667：与试点一样，正例 prompt 把答案说透了（B 也提 visualizer），区分度不足；A 多 +737 pt。
10. **tdd** A 0.5 vs B 0.25：有提升但样本信号弱。
11. **clarify-first** A trg 0.333 vs B 0：触发意识有提升，但 outcome/behavior 未拉开。
12. **captcha-recognizer / openviking-autostart / submodule-commit**：B 已答对或 Δ<0.25，本轮无法证明明显增益（不等于无用，是卡片判据不足以区分）。

### ❌ 疑似拖累（注入后具体行为命中反而下降，需复核）
13. **repo-safety** beh 0.5 vs B 1.0（Δ−0.5）：最大负差。可能原因——A 被 skill 的"零填充校验/一任务一 worktree"长约束带偏，反而没命中本卡 expected 关键词；或该卡 expected 与 skill 实际措辞不匹配。**建议重出卡复核后再定性**。
14. **tool-call-hygiene / web-deploy**（Δ−0.333）、**cursor-model-routing / zentao-analyzer**（Δ−0.25）、**dsh-token-policy**（Δ−0.083）：同类负信号。共同特征是 outcome_check 为通用词、expected_behavior 与 A 实际输出措辞错位。按"证据不足不能判有效"口径记为疑似拖累，但**须以重出卡复核为最终结论**，不据此删除 skill。

> 重要：以上负差全部来自 behavior 文本正则命中差异，不是真实任务做错。按验收口径需"有用没用都要有数据支撑"，故如实列出，并明确标注判定局限与复核建议。

## 四、误触发专项（反例卡净增 = A_trg − B_trg）

| 范围 | A_trg | B_trg | 净增 | 结论 |
|---|---:|---:|---:|---|
| 全部 23 skill 反例卡 | 1.00 | 1.00 | **0.00** | 无一误触发 |

23 个 skill 在"不该用"的通用轻量排序任务下 A/B 触发分均为 1.00、净增 0——**无"拖累型误触发"证据**。但这些 skill 都是"该用时才用"的专用型；通用任务下 B 的 trigger 基线本身就高（1.00），反例卡的区分力有限，此项只能说明"未观察到误触发"，不能证明"绝不会误触发"。

## 五、提升空间（按数据）

- **卡片判据**：本轮最大教训——outcome_check 用单通用词导致 6+ skill 的 outcome 维度失真。**应把所有 outcome_check 改为具体短语**（如 deploy-env 用"query_env.py"而非"环境"），expected_behavior 与 skill 正文实际措辞对齐，再重跑才能定性负差 skill。
- **注入成本**：token-frugal(+2519)、deploy-env(+2931)、captcha-recognizer(+2743)、zentao-analyzer(+2663)、dsh-schedule-task(+2091)、tool-call-hygiene(+2140)、dsh-token-policy(+1975) 常驻 token 偏高。可评估把方法细节拆到模板、主 SKILL.md 只留触发条件 + 脚本入口。
- **高价值 skill 扩测**：worktree-snapshot / session-handoff / dsh-explore 为确定性正收益，可加更多正例卡量化边界。

## 六、6 个插件内置 skill（不在注入式 A/B 范围）

以下 6 个 skill 无本地 `SKILL.md`，无法注入 system 做同口径 A/B，单列说明不参与本报告 23 skill 判定：

`diagnose-windows-sandbox-acl`、`openviking-memory`、`openviking-rule-search`、`openviking-skills`、`ov-experience-memory`、`ov-memory-doctor`

（已逐一核验：`D:\repository\skills\<name>\SKILL.md` 均不存在。）

## 七、总判定

| 类别 | skill |
|---|---|
| ✅ 决定性有效 (2) | worktree-snapshot, session-handoff |
| ✅ 有效 (6) | dsh-explore, deploy-env, decision-options, dsh-schedule-task, concise-report, token-optimizer |
| ⚠️ 边际/区分度不足 (9) | vite-build-profiler, tdd, clarify-first, captcha-recognizer, openviking-autostart, submodule-commit, token-frugal, deploy-dashboard-audit, agent-browser |
| ❌ 疑似拖累·待复核 (6) | repo-safety, tool-call-hygiene, web-deploy, cursor-model-routing, zentao-analyzer, dsh-token-policy |
| 误触发 (0) | 无 |

**一句话**：23 个 skill 中 8 个有明确正收益（2 个缺口型刚需）、9 个方向边际、6 个出现负向文本信号但需重出卡复核；无一误触发。最大结论不是某个 skill 有害，而是**本轮卡片判据（单通用词 outcome_check）不足以给 6 个 skill 定性**，建议修卡后重跑再定最终去留。

---
- 原始数据：`results/ab-full.json`（276 rows）、`results/ab-full-score.json`（92 summary + scored）、`results/ab-full-score-console.txt`（评分控制台）。
- 脚本：`run-ab.ps1:31/35-37/85`、`score-ab.ps1:19-20/65/81/104`（本轮修复 case-insensitive 变量覆盖 bug：`[string]$Cards` 与 `$cards` 同名导致数组被强转字符串）。
