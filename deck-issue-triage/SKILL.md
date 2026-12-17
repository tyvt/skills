---
name: deck-issue-triage
description: 用 deck_ 工具对 GitLab issue 做查重、新建 BUG/规格票与 triage 诊断写回；创建时 labels 只放 triage 流程标签，类型标签由 kind 决定。当用户要新建 BUG 单、查重、needs-triage、分流标签、deck_issue_create 或 triage 收口时使用。
whenToUse: 禅道/GitLab 同步建单、open/closed 查重、已关闭候选「现象一致但页面/文件不同」时先用选项框请用户拍板是否同一问题、spec 建票幂等、只诊断不改代码的 triage、正文/评论 spill 取数、写回 bodyDigest 与 Q1/Q2/Q3 收尾；已有票分诊时只读定位前端/仓内代码。
version: 3
---

# deck-issue-triage

GitLab issue 跟踪器上的 **查重 → 建票 → 上报**，以及 **只诊断、不改业务代码** 的 triage 写回与标签收口。issue 操作优先 `deck_*`；与 `/implement`、zentao 修缺陷链路解耦。

## Steps

### A. 开工对齐仓库

1. 调用 `deck_context`，确认工作区 root、后端类型（gitlab / markdown）与当前会话仓库一致；未对齐时不要建票或改票。

### B. 建 BUG / 规格票前查重

2. **至少两次** `deck_issue_list`：一次 `state=open`，一次 `state=closed`（不得只看 open）。常用参数：`labels=["bug"]`（或按标题关键词无标签宽查 `limit=200`），检查返回里 `truncated`；若 `truncated=true`，缩小条件或提高 limit 再扫，并在结论里写明「列表可能不完整」。
3. 标题或现象相近时，对每个候选调用 `deck_issue_get`：`body=full`（或等价全文参数），`comments=N`（N>0），读完再给「重复 / 不重复」及**差异点**；禁止未读全文与评论就再建一张。
4. 命中候选后的三种走向（判定表、选项框话术与正文模板见 [references/dedup-and-create.md](references/dedup-and-create.md)）：
   - **现象与页面/文件都一致**（已关闭票亦可）→ 优先复用该票或补链评论，不要重复建单。
   - **现象一致但页面/文件不同**（例如详情页 `detail.vue` vs 统计详情页 `stats.vue`）→ **不直接复用，也不直接新建**；先用 `ask_user_question` 选项框请用户拍板（选项如「不是同一个问题（推荐）」/「是同一个问题，复用 #N」），一次问清。
   - **现象本身不同** → 写明差异点后按步骤 5 正常新建。
5. 用户拍板「不是同一个问题」后才允许 `deck_issue_create`；此时**新票正文**必须写入：查重扫描结果（open/closed 各扫了什么 labels、各命中几张、是否 `truncated`）、候选票键 + 标题 + 关闭状态/修复提交、以及结论（与 #N 非同一问题，差异在页面/文件）。用户拍板「是同一个问题」则不新建，回到复用/补链评论。

### C. 新建票（deck_issue_create）

6. **BUG**：`kind=bug`；**规格**：`kind=spec`。`labels` **只放 triage 流程标签**（如 `needs-triage`、`ready-for-agent`），**禁止**在 `labels` 里写类型标签（`bug`、`feature` 等）——类型由 `kind` 决定，手写 `bug` 会 `bad-args` 且票未创建。即使用户明确要求「带 bug 标签」，`labels` 仍只放 `needs-triage`（类型标签由 `kind=bug` 自动补），不要手写 `bug`。
7. 未诊断的新 BUG：通常 `kind=bug` + `labels=["needs-triage"]`；成功后回执会**自动补** `bug` 标签，正文/远端应同时可见 `bug` 与 `needs-triage`。
8. 已达成共识的规格票：`kind=spec` + `labels=["ready-for-agent"]`（仍不放类型标签）。
9. 同一轮若不确定是否建成功：**不要**对同标题盲建第二张；依据自动幂等锚（同会话 + 同标题 + 同标签，约 5 分钟窗口）重试会复用同一张票。以 `deck_issue_create` **返回值**为写后真状态，**不必**再 `deck_issue_get` 确认。
10. 建单成功后立即 `deck_issue_report`：`key` 为返回的票键，可选 `note` 简述来源（如禅道号、查重结论；经用户拍板后新建的，note 同步写明「与已关闭 #N 非同一问题 + 页面/文件差异」）。

### D. Triage（只诊断，不实施）

11. 先核对是否已有实施痕迹：读票正文/评论/进度；必要时用只读方式核查仓内记录（路径 + 一句话结论，不粘贴全文）。验收已全满足的按「已实现」规则收口，**不重复实施**；只做一半的写明还缺什么。
12. `deck_issue_get`：`body=full`，`comments>0`；记录用于后续 patch 的 `bodyDigest`（工具返回的摘要/摘要字段，以当时读票结果为准）。
13. **只读定位代码（可选）**：用户或 Q 收尾承诺「读代码再写 brief」时，按 [references/triage-code-location.md](references/triage-code-location.md) 先确认仓库布局再检索；元仓库禁止对根目录 `src` 裸 `grep`/`glob`，跨模块/未知根探索优先派 **dsh-explore** 只读子代理，主控只收 ≤30 行结论 + 局部 `read`（带 offset/limit）。
14. 调查后再写结论：现象、证据链、category（如 bug）；正文补丁带 disclaimer（如 AI triage 生成），并声明**未改业务代码**；需要更细的 Q 收尾与标签角色冲突处理见 [references/triage-closeout.md](references/triage-closeout.md)。
15. **标签与状态**：存在 `needs-info` 与 `needs-triage` 等**冲突 state 角色**时，先以 Q1/Q2/Q3 列出待拍板项与 ➡️ 推荐答案；**用户拍板前**不要擅自改标签（除非用户消息已明确选项）。拍板后 Prefer **单次** `deck_issue_patch` 合并：`removeLabels`、`addLabels`、结论 `comment`、必要时 `body`/`progress`（改正文时携带步骤 12 的 `bodyDigest`）。
16. 定级为可实施（如 `ready-for-agent`）前：应有与现象一致的证据（截图/接口/只读代码行号等）；若承诺读代码定位，完成步骤 13 后再写 agent brief 评论，仍不改业务源码。
17. 收尾 `deck_issue_report`，`note` 写明终态标签与本轮动作；进度可 `deck_issue_patch` 的 `progress` 写 100% 与一句真实状态。

### E. 大结果 spill 与 JSON 行解析

18. `deck_issue_get` 正文/评论截断且内容在 spill 文件时：按 [references/spill-and-digest.md](references/spill-and-digest.md) 定点 `read`，不用裸 `grep` 探索 spill；用 pwsh 从**含 JSON 的正确行** `ConvertFrom-Json`，行号错则修正后重解析，不放弃。

## Pitfalls

- **`labels` 含 `bug`**：`deck_issue_create` 拒绝（`reason=bad-args`）；改为仅 `needs-triage` 等 triage 标签。用户口头说「要 bug 标签」也一样——类型标签交给 `kind`。
- **已关闭候选「现象一致但页面/文件不同」时直接复用或直接新建**：两者都越过了用户拍板门；先 `ask_user_question` 选项框，拍板后再决定新建或复用。
- **拍板结论只留在对话里**：拍板「不是同一个问题」后，新票正文与 `deck_issue_report` 的 `note` 都要写明查重扫描结果（open/closed 命中数）与「与 #N 非同一问题 + 页面/文件差异」。
- **只查 open**：漏掉 closed 重复单。
- **triage 只用 excerpt**：无法判断重复与实施痕迹；必须 `body=full` + 评论。
- **改正文不带 `bodyDigest`**：易冲突覆盖；先读再 patch。
- **拆成多次 patch**：标签与结论评论应同一次提交，减少中间态。
- **triage 阶段改业务代码或提前改标签**：与用户「只诊断」及 Q 收尾约定冲突。
- **spill 上 grep / 整文件回灌**：触发门禁或烧 token；局部 read + JSON 行解析。
- **元仓库对根 `src` 检索**：常见 IO/orchestrator-gate/agent-guard 失败；先 `.gitmodules`/顶层子目录，再 `<submodule>/src/views/<模块>` 或 orchestrate/子模块内 Select-String（见 triage-code-location）。
- **首次广域探索由主控直跑**：explore-outsource 可能要求先派 dsh-explore；主控只做窄 path `read`/`grep` 或收子代理结论。

## Verification

- 建票：存在 open + closed 两次 list；create 的 labels 无类型标签（即使用户点名「bug 标签」）；回执含预期 triage + 自动 `bug`（BUG 票）；已 `deck_issue_report`。
- 查重拍板：已关闭候选同现象但页面/文件不同时，留下 `ask_user_question` 选项框与用户选择；拍板「不是同一问题」后，新票正文含 open/closed 扫描结果与差异结论，`note` 同步记录；拍板「是同一问题」时未新建票。
- Triage：读过 full body + 评论；正文/进度反映真实诊断；拍板后标签符合约定（如去掉冲突标签、加 `ready-for-agent`）；有 brief 或说明未实施；已上报。
- 代码定位（若执行）：能说明子模块/目录依据；命中路径带行号；无对不存在根 `src/views` 的盲 glob。
- 规格票：`kind=spec`、labels 仅流程标签、建后上报、幂等说明一致。
- Spill：能说出取数字段与 digest 来源行，无裸 grep 探索。
