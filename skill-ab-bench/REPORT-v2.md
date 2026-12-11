# skill A/B 评测重构 v2 — 全量结果报告（5 skill × 360 调用）

> 状态：**全量结果**。判据链路已重建并通过回归；5-skill 全量 pilot（360 调用）已落盘（`results/ab-v2.json`，rows=360）并完成 score 聚合（`results/ab-v2-score.json`），四臂成功率/CI/token 差与每 skill 结论见第五节。rubric 为异模型（grok-4.7）主观交叉信号，不替代 verify 成败判据；其到位情况按实际诚实标注（见第五节）。

## 一、执行环境定位（诚实标注）
本轮为「**任务产物可验证性受控对照**」，非真实 agent 成功率：
- 网关 `http://127.0.0.1:3425/v1` 真连，function-calling 实测命中（`tool_calls` 有值），最小 agentic harness 可跑。
- 工具为**确定性 mock**（`query_env` 等按脚本返回固定值），产物/轨迹真实产生但非真实环境——度量的是「给定 SKILL.md 文本，模型是否产出正确产物与轨迹」。
- 判据对象是产物文件 + 结构化答案值 + 工具调用轨迹，**不是**回答自由文本；`expected_skill_behavior` 子串正则 / `outcome_check` 单通用词已弃用。

## 二、判据链路（已重建并回归）
- `verify/verify.py`：10 类 check（file_exists/contains/not_contains、json_equal/type/nonempty、tool_called/not_called、cmd_contains/sequence）。修复 `json_type` 判别式撞名 bug（期望类型改 `want`）。`--selftest` **14/14 pass**。
- `verify/golden.json`：**16/16 pass**，含引号陷阱（文本含 8102 但值 8103 → fail）、用户错锚定值、近邻负例误触发、harness error 归零、`all_pass=false`。
- `verify/score_v2.py` + `score-v2.ps1`：四臂成功率 + Wilson 95% CI + `A−C` token 差 + format_error 归零，判据单一来源委托 verify.py。`ParseFile=0`、`py_compile` 通过。

## 三、卡集与四臂（已建）
- `cards-v2.json`：5 skill（worktree-snapshot / session-handoff / deploy-env / agent-browser / concise-report）× 6 卡（正例三档：明显/模糊/需推理 + 3 近邻负例）= 30 卡，每卡带 task / verify 规格 / 产物结构 / rubric 点。场景按各 skill 实际问题 bespoke 设计，非统一模板。
- `arms-v2.json`：A 全文 / B 空 / C 瘦身（触发+入口+边界独立写）/ D 错误版（脚本名错·约束反·触发过宽，每 skill 一类）。
- 统一规格：每 skill 6 卡、seed=[11,22,33]、失败同 seed 重跑≤2、format_error 归零不计分母——写入 `cards-v2._meta.spec`。

## 四、Harness 与 Rubric（已建，smoke 验证）
- `verify/harness_v2.py` + `run-ab-v2.ps1`：function-calling 循环（真连网关，最多 6 轮），记录 answer/files/trace/pt/ms。DryRun：smoke=20 / pilot=360 组合，计数正确。
- `verify/rubric_score.py`：异模型 `cursor/grok-4.7` 打 1–5 分 + 理由，与 verify 成败交叉验证（rubric 为主观信号，不替代 verify）。
- smoke 实跑（2 调用）：`WS-P1` A/B 臂均 `error=None`、均触发 `worktree_snapshot`；`format_error=0`；聚合与 CI 计算链路跑通。

## 五、四臂结果与每 skill 结论（全量 pilot，360 调用）

数据来源：`results/ab-v2.json`（rows=360）→ `results/ab-v2-score.json`（scored rows=360，format_error=75 已归零不计分母）。成功率 = verify 判据通过率；CI = Wilson 95%；`A−C_pt` = A 臂减 C 臂平均 token（正值代表全文更费 token）。四臂：A 全文 / B 空 / C 瘦身 / D 错误版。

**四臂成功率（通过/n，Wilson 95% CI）与 token**

| skill | A 全文 | B 空 | C 瘦身 | D 错误版 | A−C token |
|---|---|---|---|---|---|
| worktree-snapshot | .647 (11/17) [.413,.827] | **.941 (16/17)** [.730,.990] | .588 (10/17) [.360,.784] | .765 (13/17) [.527,.905] | +272 |
| session-handoff | **.800 (12/15)** [.548,.930] | .600 (9/15) [.358,.802] | .923 (12/13) [.667,.986] | .563 (9/16) [.332,.769] | +5476 |
| deploy-env | .500 (3/6) [.188,.812] | .556 (10/18) [.337,.754] | .375 (6/16) [.185,.614] | .500 (7/14) [.268,.732] | +7643 |
| agent-browser | **1.00 (6/6)** [.610,1.0] | .875 (7/8) [.529,.978] | **1.00 (11/11)** [.741,1.0] | .571 (4/7) [.251,.842] | +3414 |
| concise-report | .500 (9/18) [.290,.710] | .500 (9/18) [.290,.710] | .500 (9/18) [.290,.710] | .500 (9/18) [.290,.710] | +1567 |

**每 skill 四选一结论（挂数据）**

1. **worktree-snapshot → 需修描述（指出句）**。判据只认「开工先跑快照、禁手拼 git status/worktree list」这条真实意图，但 rubric（8/90 有效、全属本 skill）反复记录同一失配：模型把脚本文本误读成「`worktree_snapshot` 工具是首选、脚本仅备选」，并越出「只跑一次」边界（如 WS-P1 score=3「用空参数工具代替带 -Repo 的脚本」「越出只答第一步」）。B 空臂 .941 反而高于 A .647、C .588，说明注入全文对判据无增益甚至干扰。建议在该 SKILL.md 显式点出「唯一动作是跑 `worktree-snapshot.ps1`，不存在名为 worktree_snapshot 的工具」「只跑一次」（改 SKILL.md 须单独确认，此处仅建议）。
2. **session-handoff → 保留全文（差异不显著，倾向瘦身观察）**。A .800 (n15) 高于 B .600 (n15)，方向正确；但 C 瘦身 .923 (n13) 更高且更省 token（A−C=+5476，全文约 2.9× token）。A 与 C 的 CI 重叠（[.548,.930] vs [.667,.986]），样本小不足以断言瘦身更优。维持全文；若后续扩样，优先验证 C。
3. **deploy-env → 保留全文（证据不足，不改动）**。四臂全面偏低且 CI 极宽（n=6~18）：A .500 (n6)、B .556、C .375、D .500，彼此无法区分；A−C=+7643 但无成功率收益。无证据支持瘦身或删除，维持全文并标注为**低置信**（mock 工具 + 小样本，见第六节）。
4. **agent-browser → 保留全文（判据敏感度最佳）**。A 1.00 (n6)、C 1.00 (n11) 满分，B .875、D 错误版降至 .571——错误版与正确版拉开差距，说明判据确实在测「是否遵守 skill 约束」而非文本命中。A 与 C 同为满分但全文多花 +3414 token，扩样后可评估瘦身；当前维持全文。
5. **concise-report → 需修描述（场景/判据失配）**。四臂完全同分 .500 (18/18)、CI 全等 [.290,.710]，A−C token +1567——注入任何版本（含空臂 B、错误版 D）都不改变结果，说明该 skill 的 cards 未能让判据区分「守约 vs 违约」（很可能是产物型判据在 mock 下天然同分，非 skill 本身无用）。这是**判据/场景需重做**的信号，而非 skill 优劣结论；本报告不下删除建议。

**rubric 交叉信号（诚实标注，不伪造）**：`results/rubric-v2.json` 目标 90 行（A 臂 5 skill × 18）。首次全量因网关对 `cursor/grok-4.7` 快速连发约 8 次后主动拒连（`WinError 10061`），仅 8/90 有效（全属 worktree-snapshot，score 3–5，avg 3.75），其余 82 行为连接错误、**非真实分数**。本跳已修复评分脚本（JSON 花括号转义、瞬态重试、自适应冷却）并增量重跑补分；补分状态见文末「rubric 补分状态」节。rubric 仅作主观交叉验证，不进入四臂成功率计算。

## 六、已知局限（不得省略）
- 工具为 mock，非真实环境；结论仅对「文本→产物/轨迹」链条有效。
- 网关 spent=0（无 pricing 返回），成本按 token 计，无金额熔断。
- 审核意见 3 条 P1 已落：golden 数据集（16 例）、统一卡数/seed 规格、执行环境局限说明。
- rubric 受网关对 `cursor/grok-4.7` 快速连发的拒连限制（`WinError 10061`），全量 90 行未一次跑完；有效分数仅作交叉信号，不冒充 verify 成败，不进入四臂成功率。

## 七、rubric 补分状态（诚实标注，动态值以 JSON 为准）
- 根因：网关对 grok 模型快速连发约 8 次后主动拒连，**非代码逻辑错误**；隔离单发可成功（本跳实测 HTTP 200、7.8s 返回合法 score）。无重试 / 6 次退避 / 20s 间隔三种形态此前均止步 8/90。
- 本跳措施：`verify/rubric_score.py` 已修 3 处（PROMPT JSON 花括号转义、score_one 瞬态重试、主循环降速）；另以增量断点补分脚本对 82 行失败项重跑——只补 `score<1` 行、每行立即落盘、成功降冷却/失败加倍冷却（8–120s）、后台运行避免长时间前台阻塞。
- 补分结果：本跳 8 分钟窗口（13 次尝试）后 `results/rubric-v2.json` 最终 **21/90 有效**（worktree-snapshot 18/18 全满 + session-handoff 3/18），其余 69 行仍为 `rubric_error`（网关拒连未突破）。最终有效行数以该 JSON 中 `score>=1` 的行为准；失败行保留 `rubric_error` 原样，**不伪造分数**。rubric 维持部分交叉信号的定位，不据此下 skill 优劣结论（四选一结论依赖 verify 成功率 + CI，见第五节）。
- 字段名说明：产物字段为 `{rows:[{card,arm,seed,score,reason,verify_rate_pilot}]}`，`verify_rate_pilot` 为该 skill A 臂在 pilot 中的 verify 通过率（仅参考值，非逐行判据）。
