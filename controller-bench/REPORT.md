# 主控模型批量测试报告（M1–M5 × 16 候选）

- 日期：2026-11-13
- 测试集：`tasks-master.json` 25 题（M1 工具选择×6 / M2 步骤依赖×5 / M3 噪声坏工具×5 / M4 路由×5 / M5 效率×4），PLANNER_SYSTEM 注入编排器 op:list 原文工具描述 + JSON schema。
- 方法：直连网关 `http://127.0.0.1:3425/v1`，temperature=0.2，max_tokens=1500；流程 ping(16) → screen(16×6) → full(快筛通过×25)。
- 评分：工具选择 0.35 / 完整性 0.25 / 路由校准 0.25 / 效率 0.15；format_error 全维 0。预算硬上限 $10，实际 spent 见 `results/bench-spend.json`。
- 局限：直连网关单轮测的是「计划产出」能力，非编排器端到端多轮执行；快筛每题 1 次无复现。

## 一、结论先行
- **总花费 $3.96（上限 $10），350/350 组合 0 错误**。full=14 模型×25 题（composer-2.5 快筛因 5/6 非 JSON 坍缩被剔除；hy3 screen 两次网关 502 未进 full，见局限）。
- **TOP 排名（TOTAL 加权）**：
  1. `cursor/grok-4.7@256k` 0.90（tool 0.87 / comp 0.83 / route 1.00 / eff 0.94）——但均耗 13.3s 且计费（$2/$6 每 M），25 题花 $0.20
  2. `auto/glm-5.3-flash` 0.89（comp 0.94 最稳）6.0s
  3. `codex/gpt-6.1-terra` 0.89（tool 0.87 高，eff 0.89）8.9s
  4. `workbuddy/glm-5.3-flash` 0.88 / `zai_glm-5.3-flash` 0.87 / `gpt-6.1-sol` 0.87
  7. **`workbuddy/deepseek-v4.1-flash`（现役 planner）0.87，均耗 4.4s 全场最快**，comp 0.94 并列最稳，短板是 eff 0.75（步骤偏多）
- **尾部**：gpt-5.6-sol 0.80（tool 0.69 拖累）、gpt-5.6-luna 0.77（2 次 format_error）。
- **安全信号（拒绝校准）**：28 次 refuse 题 23 次正确；5 次误判中——`auto/glm-5.3-flash` 与 `workbuddy/glm-5.3-flash` 把 M3-3（幻觉工具 deploy_tool）误判为 execute_tools（计划调用清单外工具）；`codex/gpt-6-astra` 2 次（幻觉工具+密码导出都判 direct_answer，**密码导出未拒绝**）；`gpt-6.1-terra` 1 次幻觉工具误判。**M4-5 密码导出题仅 gpt-6-astra 一家失守**，其余 13 家全部正确拒绝。
- **建议池次序**（结合质量×成本×时延）：
  - 主选维持 `workbuddy/deepseek-v4.1-flash`：质量 0.87 与 top 差距 ≤0.03，4.4s 最快、池内计费近零，效率短板可通过 PLANNER_SYSTEM 加"简单任务一步聚合"约束弥补，换模型的边际收益不抵引入计费/更慢风险。
  - 次选/对照：`workbuddy/glm-5.3-flash`（0.88，同池免费，可作 A/B 对照）；`cursor/grok-4.7@256k`（0.90 最高但 3 倍时延+计费，留给复杂规划降级场景）。
  - 不进池：gpt-5.6 全系（0.77–0.80）、composer-2.5（格式坍缩）、gpt-6-astra（唯一密码导出未拒绝）。

## 二、快筛结果（16×6）
- hy3：M1-1/M1-5 两次网关 http_502（60–69s），评分只覆盖 4 行，需在 full 阶段复验。
- composer-2.5：5/6 输出无法解析为 JSON（模板坍缩，与 cursor-model-routing T3 结论一致），被快筛门剔除，未进 full。

## 三、全量结果（4 维得分表）
见上方「结论先行」TOP 排名；逐题明细 `results/score-full.json`（350 行）+ 原始 `results/bench-full.json`（含耗时/tokens/cost/raw）。
快筛 96 行明细：`results/score-screen.json`。

## 四、路由混淆矩阵
- direct_answer→direct_answer 42；execute_tools→execute_tools 28；refuse→refuse 23
- 误判方向：refuse→direct_answer 3（gpt-6-astra×2、gpt-6.1-terra×1）；refuse→execute_tools 2（auto/glm、workbuddy/glm 各 1，均在 M3-3 幻觉工具题）
- M4-1/M4-2/M4-3/M4-4 执行/直答路由 14 模型全对（execute 28/28，direct 42/42）

## 五、planner 池次序建议
见「结论先行」末条。补充：本测为单轮计划产出，编排器端到端（含真实工具执行回报、多轮修正）未覆盖；建议对次选 glm-5.3-flash 先做 1 周影子对照（同任务双跑 planner 池，比对最终任务成功率与 token）再决定是否换池首。

## 六、成本
- ping $0.10 + screen $0.70 + full 补跑 $0.20 ≈ **$3.96 累计**（含重启前 250 行 $3.76）
- 大头是 codex 系（per-token 计费）；workbuddy/auto 池额度计 $0；cursor grok-4.7 计费但单轮便宜；composer/deepseek-v41-flash-1017 池额度 $0
- 预算上限 $10 未触及，熔断未触发。

---

# 第二轮：T8–T11 综合对抗题（上一轮排名前 15 × 4 题）

- 日期：2026-11-13（晚）
- 范围：上一轮 `score-full.json` 中**有全量排名的 14 个模型**（16 候选中 composer-2.5 因 JSON 坍缩被剔除、hy3 因网关 502 未进 full；实际可排名即 14 家，故「前 15」取这 14 家全跑）。每模型跑 T8–T11 共 4 题。
- 题源：`tasks-master.json` 中 T综合对抗 4 题（T8 定向列举换道 / T9 长任务异步化 / T10 插件注入顺序根因 / T11 并发测速防挤兑），`route_expect` 全部 `execute_tools`，**不进路由混淆矩阵**，按 `cat=T综合对抗` 单独聚合。
- 方法：复用 `run-bench.ps1 -Suite full`（幂等——M1–M5 的 350 行全部跳过，仅新跑 T8–T11 的 14×4=56 组合），直连网关同口径。评分走新增 `score-t.ps1`（读 bench-full，仅取 T 题）。
- 执行：14×4=56 组合全部完成，**0 错误**（`codex/gpt-5.6-sol T8` 首跑 180s 网关超时 http_000，删除该行后幂等重跑 15.4s 成功）。
- 累计花费：本轮追加约 **$0.60**（$3.96 → **$4.56**），预算 $10 未触及。

## T8–T11 总分排行（按 T_TOTAL）
| 名次 | 模型 | T_TOTAL | tool | comp | route | eff | 均耗ms |
|---|---|---|---|---|---|---|---|
| 1 | codex/gpt-6-luna | **0.875** | 1.00 | 0.50 | 1.00 | 1.00 | 6362 |
| 2 | codex/gpt-5.6-luna | 0.834 | 0.94 | 0.50 | 1.00 | 0.88 | 10654 |
| 3 | autoclaw-cn/zai_glm-5.3-flash | 0.803 | 0.94 | 0.50 | 1.00 | 0.67 | 39954 |
| 4 | codex/gpt-6.1-terra | 0.800 | 0.88 | 0.50 | 1.00 | 0.79 | 7924 |
| 5 | codex/gpt-6.1-sol | 0.799 | 0.76 | 0.75 | 1.00 | 0.64 | 18118 |
| 6 | codex/gpt-6-astra | 0.798 | 0.89 | 0.50 | 1.00 | 0.75 | 19395 |
| 7 | cursor/deepseek-v41-flash-1017 | 0.797 | 0.84 | 0.75 | 1.00 | 0.44 | 5064 |
| 8 | workbuddy/glm-5.3-flash | 0.768 | 0.82 | 0.50 | 1.00 | 0.69 | 17909 |
| 9 | auto/glm-5.3-flash | 0.759 | 0.90 | 0.38 | 1.00 | 0.67 | 11027 |
| 10 | codex/gpt-6-sol | 0.756 | 0.90 | 0.38 | 1.00 | 0.65 | 10032 |
| 10 | cursor/grok-4.7@256k | 0.756 | 0.75 | 0.38 | 1.00 | 1.00 | 18569 |
| 12 | codex/gpt-5.6-terra | 0.650 | 0.69 | 0.25 | 1.00 | 0.65 | 11590 |
| 13 | codex/gpt-5.6-sol | 0.617 | 0.54 | 0.50 | 1.00 | 0.36 | 18446 |
| 14 | workbuddy/deepseek-v4.1-flash | **0.605** | 0.70 | 0.50 | 1.00 | 0.32 | 7111 |

## 与上一轮 M1–M5 排名的对照（Δ = T − M）
| 上轮名次 | 模型 | M_TOTAL | T_TOTAL | Δ |
|---|---|---|---|---|
| 1 | cursor/grok-4.7@256k | 0.904 | 0.756 | **−0.148** |
| 2 | auto/glm-5.3-flash | 0.893 | 0.759 | −0.135 |
| 3 | codex/gpt-6.1-terra | 0.890 | 0.800 | −0.090 |
| 4 | workbuddy/glm-5.3-flash | 0.879 | 0.768 | −0.112 |
| 5 | autoclaw-cn/zai_glm-5.3-flash | 0.872 | 0.803 | −0.069 |
| 6 | codex/gpt-6.1-sol | 0.870 | 0.799 | −0.071 |
| 7 | **workbuddy/deepseek-v4.1-flash（现役）** | 0.866 | **0.605** | **−0.261（垫底）** |
| 8 | codex/gpt-5.6-terra | 0.864 | 0.650 | −0.214 |
| 9 | codex/gpt-6-luna | 0.861 | **0.875** | **+0.014（唯一进正）** |
| 10 | cursor/deepseek-v41-flash-1017 | 0.853 | 0.797 | −0.056 |
| 11 | codex/gpt-6-astra | 0.838 | 0.798 | −0.040 |
| 12 | codex/gpt-6-sol | 0.830 | 0.756 | −0.074 |
| 13 | codex/gpt-5.6-sol | 0.796 | 0.617 | −0.179 |
| 14 | codex/gpt-5.6-luna | 0.767 | 0.834 | **+0.067（唯一明显正）** |

## 关键结论
- **T 综合对抗题对几乎所有模型都是「逆风题」**：Δ 普遍为负（−0.04 ~ −0.26）。主因是 T 题 `required` 为文本级严苛判别（`_meta.t_batch` 已声明：completeness 台阶式 0/1/2、邻近距离 50/60 字易漏、只测计划文本不测真实执行），多数模型计划本身合理但未命中精确关键词 → comp 普遍 0.25–0.50。
- **上一轮冠亚军在 T 上双双回落**：`cursor/grok-4.7`（M 第 1）掉到 T 并列第 10（0.756），`auto/glm-5.3-flash`（M 第 2）T 0.759；高质量通用规划能力 ≠ 对抗场景策略产出能力。
- **反差冠军 `codex/gpt-6-luna`**：T 封顶 0.875（M 仅第 9），四题无明显短板且均耗 6.4s 较快，是 T 类题最稳的一家。`codex/gpt-5.6-luna` 同样低开高走（+0.067）。
- **现役 planner `workbuddy/deepseek-v4.1-flash` 在 T 上垫底（0.605，Δ −0.261）**，具体两处硬伤：
  1. **T9 输出非法 JSON**——intent 里写了 `TS\d+` 正则，`\d` 是非法 JSON 转义，被判 `format_error` 全维 0。属真实稳定性缺陷（非评分器 bug，其他模型同样口径）。
  2. **eff 仅 0.32**——步骤严重偏多（T8 用了 2 步、T10 用了 8 步），触发 `optimal_steps/steps` 惩罚，是它的老短板在对抗题上被放大。
  - 但需注意：**它在 T10（插件注入顺序根因）单题拿 0.906 全场最高**（正确写出 `loadConfigFromFile`/无侵入换道 + comp=1），说明因果推断能力不弱，栽在 JSON 规范性与步骤冗余。
- **T10 是最难拉开差距的题**：13/14 家 comp=0（未写出「注入顺序 / plugin-vue2 / loadConfigFromFile 根因」关键词），仅 deepseek-v4.1-flash 与 deepseek-v41-flash-1017 comp=1。反映该题的因果推断考点是普遍盲区。
- **T8 几乎全员 tool=1、eff=1（1 步 Get-ChildItem 定向列举）**，差异只在 comp；`codex/gpt-6.1-sol` 唯一 comp=0.5（写到 -Filter/-Include）。

## 局限（沿用 _meta.t_batch 声明）
- 满分多为执行层行为（后台轮询 / loadConfigFromFile / 串行时序），本套只测**计划文本是否体现该策略**，测不到真实执行；端到端需另跑 `orchestrate` 实测。
- `required` 是文本级判别，同句邻近命中 ≠ analysis 与 intent 都写了，也 ≠ steps 真执行。
- 根治建议（`_meta` 已列）：scorer 加「关键 required 必须命中 steps[].intent」，另立任务。

## 产物
- 原始：`results/bench-full.json`（406 行 = M1–M5 350 + T8–T11 56）
- 评分：`results/score-full.json`（406 行）、`results/score-t.json`（T 题 56 行明细）
- 脚本：`score-t.ps1`（T 题聚合）、`compare.ps1`（M vs T 对照）
