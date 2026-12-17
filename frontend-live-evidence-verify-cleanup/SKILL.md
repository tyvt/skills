---
name: frontend-live-evidence-verify-cleanup
description: Runs post-fix frontend live verification on a local or routed dev URL with full-page screenshots, vision or read_image self-check, user acceptance gate, then commit/close and temp artifact cleanup. Use when the user asks for 实机验证, 前端验收, 截图证据, 验证门, 关票前确认, or 清理临时截图 after a UI fix.
whenToUse: After `web-deploy` or an equivalent build+static serve path is ready; complements `agent-browser` (browser primitives), `web-deploy` (build/nginx), and `dist-served-bundle-forensics` (chunk/CSS/fix-marker alignment), not replace them. Also use for multi-detail-page attachment checks, continuation-state deep links, and API-decoupled verify flows that need gateway log assertions before sign-off.
version: 3
user-invocable: true
scope: Local/dev H5 or SPA verification, screenshot evidence, user acceptance gate, and cleanup of verification-only artifacts (screenshots, temp routes, scratch scripts).
out-of-scope: Writing implementation code, generic browser automation patterns, first-time nginx registry setup (`web-deploy`, `deploy-env`), git worktree policy (`repo-safety`), and long-form report styling (`concise-report`).
---

# 前端实机取证 · 验收 · 收尾清理

在修复或配置变更后，用浏览器建立目标页面状态 → 全页截图 → 视觉/读图自检 → `present` + 选项确认 → 仅在用户通过后提交/关票/还原临时环境并删除临时文件。

## Steps

1. **前置**：确认可访问的页面基址（本机静态端口、或已登记的 dev 路由）。需要新包时先按 `web-deploy` 构建并部署，禁止用 dev server 代替验收构建（除非用户明确要求仅测 dev）。
2. **构建后门禁（必做）**：在 nginx 实际服务的 `dist` 上扫描目标路由 chunk（grep/等价）确认修复标记已进入产物；若扫描无命中，**不得**仅凭浏览器旧态宣称已验收。浏览器侧在**首次打开或重建 H5/SPA 后**必须用 cache-bust（query `_t=<ts>`、`cb=<ms>` 或 `location.reload()` 后再 `open`），必要时关闭同路由旧 tab 或换新 session，避免仍执行旧 hash 的 JS（表现常为逻辑已改但页面仍显示错误覆盖或旧字段）。细节对齐 `dist-served-bundle-forensics`。
3. **浏览器会话**：用 `agent-browser`（或等价 MCP）固定 `--session` 名称，避免与别的任务混页。
4. **打开目标页**
   - 首次：`open` 完整 URL（含 hash 路由）。
   - **延续态 / 指定单据**：优先 `open` 带全量 query 的直链（如 `?mode=extension&sourceId=<id>`），勿依赖列表页再点进（易残留上一单 UI）。直链 URL 同样加 cache-bust query。
   - **同一路由组件**仅 hash/query 变化但 DOM 仍显示上一单据时：不要用裸 `open` 指望重渲染；改用带 cache-bust 的整页 URL 或 `reload`，必要时 `eval` 改 `location.hash` 后 `reload`。
5. **建立断言状态**：用 `eval` / 点按 / `snapshot` 的 ref 导航到「相关材料」「附件提交」、多步表单的**第二步**等目标区域；Pinia/草稿类问题可参考 `frontend-form-state-forensics`（`patch` + `reload` 再读态）。
6. **渲染断言（截图前）**：在截图前用 `get_text`、`eval` 或 `snapshot` 确认关键文案/附件名/配置组数量与任务一致；未通过则回到步骤 4–5，禁止拿空白或旧态截图充数。
7. **全页截图**：保存到用户临时目录（Windows 常用 `$env:TEMP`，命名含任务键与时间戳），使用 **full-page** 模式；记录路径与文件大小，拒绝 0 或异常极小文件。
8. **自检**：对每张截图至少执行其一：`read_image` 或 `mcp__magpie-vision__analyze_image`（或项目约定的视觉 MCP），提问须**可核对**（列出文件名、数配置组、是否出现目标字符串、是否出现指定弹窗标题与按钮、多步页指定步骤字段值）。自检结论与任务断言不一致则回到步骤 4–7。
9. **核验与保存解耦（当任务要求）**：对「仅核验、不建草稿/不保存」类流程，在关键操作（如表单「下一步」）前后读取网关或应用 **debug 日志**（路径以任务/部署登记为准），断言约定 **check** 类接口出现次数（常见为 ×1）且同一交互窗口内**无** **save**/写库类路径；并与列表/待提交计数截图交叉证（前后不变）。接口路径用任务给出的 controller 前缀，勿把个案 URL 写死进 skill；记录方式见 [references/build-cache-and-gateway-assertions.md](references/build-cache-and-gateway-assertions.md)。
10. **多类/多单据**：每一「类」（业务码、路由模板、附件配置组场景）独立重复步骤 4–8；汇总表区分 **已验证** / **无法验证（豁免）** / **部分已证（缺实数据）**，豁免或部分已证须写清阻塞原因与已有旁证（库表、接口码、dist 扫描、网关日志），不得静默跳过。
11. **无符合条件的实数据（业务态不可达）**：当库表/列表表明测试环境没有满足前置条件的真实单据（例如状态与时长组合、可点击的入口按钮），**仍须**完成可客观复核的部署与包体证据，再决定能否走用户门：
    - **包体与加载（必做）**：在 nginx 实际 `root` 的 `dist` 上扫描目标路由 chunk/CSS，确认修复标记已在产物中；浏览器内列举已加载的 `link[rel=stylesheet]` / 入口 script 的 `href`，与 dist 文件名一致；用 cache-bust 硬刷新后再次核对，避免旧 chunk 冒充新修复（细节可对齐 `dist-served-bundle-forensics`）。
    - **行为/UI 断言（按任务缩小范围）**：能走真实交互则优先真实点击；若仅关闭逻辑可测，允许在**已登录、已打开目标详情页**的前提下，用 `eval` 沿 Vue 实例树定位 `setupState`（或等价暴露面），**显式**设置控制弹窗的 ref（如 `showRevokeTipPopup = true`），再拍 **before** 全页截图 → 点「确认」→ **after** 全页截图；vision 必须能在 before 中看到任务要求的弹窗标题、正文与按钮。
    - **用户门边界**：vision 判定 before **未**出现目标弹窗时，**不得**宣称「实机弹窗已验收通过」或代替用户确认；`ask_user_question` 仅用于呈现已有证据并征求是否接受**缩小范围的验收**（例如仅包体+关闭链路）。未选通过前禁止提交、关票、删截图。
    - **交接/handoff**：用汇总表或 [references/multi-class-verify-matrix.md](references/multi-class-verify-matrix.md) 的「已证 / 未证」列写明：已证的 dist 文件名与扫描结论、cache-bust 后加载的 URL、算色/DOM/网关旁证；未证的实数据路径、缺失的截图要素，下一跳待办。成本/步数硬交接时验证门未完成须标 **pending**，与 `session-handoff` 一致。
12. **交付与用户门**：`present` 全部有效截图（会话内可预览）；用 `ask_user_question`（见 `decision-options`）让用户在选项中确认是否验收通过，**默认不得**在用户确认前提交、推送、关票或还原生产/共享路由。
13. **用户确认后的收尾**
    - **代码任务**：按 `repo-safety` 仅暂存目标文件 → `commit` → 推送（若任务要求）→ `deck_issue_patch` 关票/备注（若有关联票）。
    - **临时 nginx/网关**：从验收前备份恢复 conf → `nginx -t` → `reload` → 用探针 URL/curl 复核上游回到预期（如恢复后接口返回预期状态码）。
    - **清理**：删除本次 `$env:TEMP` 下验证截图；删除验收用临时脚本、`_review.json`、一次性分支等过程产物；`job_list` 或等价检查无悬挂后台任务。
14. **汇报**：要点结论引用上表与关键路径；详细排版可用 `concise-report`。无代码改动时明确「无提交/无推送」。部分已证场景须显式写「用户尚未确认」或「仅包体/编译证据」。

## Pitfalls

- **探索门禁**：首读大范围文档可能触发只读探索门禁；精确 `read`（offset/limit）或已豁免的 `pwsh`/`agent-browser` 直探。
- **SPA 不重渲染**：同 `#/path` 只改 `id=` 时页面仍显示上一单 — 用 cache-bust `open` 或 `reload`，并在截图前再断言正文。
- **构建后仍跑旧包**：`uni build`/等价构建后 dist 已含新符号但浏览器仍旧逻辑 — 先 dist 扫描，再 `reload` + 带 `_t` 的 `open`；勿仅凭 build 成功就关票。
- **延续态从列表进**：应用内导航易带错单据 — 用 `mode`+`sourceId`（或任务给定参数）直链并 cache-bust。
- **旧 dist 未镜像**：计算样式已变但 `link` 仍指向旧 CSS 文件名 — 全量同步 `dist` 后 cache-bust，并以 **loaded href** 与 **dist 目录列表** 双断言。
- **仅断言 UI 不断言 save**：延续/核验场景若任务要求解耦 — 必须日志证 check 次数与无 save，否则标部分已证。
- **登录态误判**：页面跳转不等于登录成功；用 `localStorage`/`sessionStorage` 中 token 长度或接口 200 断言，而非仅靠文案。
- **选择器失败**：`div:has-text(...)` 失败时改用 `snapshot` 返回的 `@eNNN` ref 点击。
- **DB 旁证**：SQL 勿猜列名；先查 `ALL_TAB_COLUMNS` 再查业务表。旁证不能替代用户要求的实机截图时，标为豁免或部分已证而非通过。
- **setupState 强拉弹窗仍无 UI**：`showRevokeTipPopup` 已为 true 但 vision 无弹窗 — 视为**未证**弹窗验收，不选「通过」关票；交接写清截图路径与 vision 结论。
- **过早收尾**：未 `ask_user_question` 通过就还原 nginx 或删截图，会导致无法举证或需重做链路。
- **混提交流程**：关票/提交与无关脏文件捆绑 — 仅 add 任务文件，`git diff --cached --check`。

## Verification

- 每张用于验收的截图：非空、自检结论与断言一致、已 `present`。
- 重建静态包后：dist 扫描与 cache-bust 后 loaded asset 已记录；行为断言在刷新/重开之后执行。
- 延续态/核验解耦任务：网关日志满足 check×约定次数且无 save（或任务等价写接口）；列表计数旁证与截图一致（若适用）。
- 弹窗类任务：before 截图的 vision 结论须包含约定标题/文案/按钮，或状态明确为「部分已证」且用户选项接受缩小范围。
- 无实数据分支：至少具备 dist 修复标记扫描 + cache-bust 后加载文件名校对记录；handoff 含已证/未证分项。
- 用户选项中有明确「通过」类选项且已选中，才执行提交/关票/路由还原。
- 临时路由恢复后：conf 与备份一致或 diff 可解释；探针结果符合预期。
- `$env:TEMP` 中本次命名的截图已删除（**须**在用户确认通过后）；任务专用的 scratch 分支/脚本已清理。
- 多类任务汇总表与 eval 用例一致：区分已验证、豁免与部分已证项。

## References

- 多类验收、豁免与「无实数据」已证/未证记录见 [references/multi-class-verify-matrix.md](references/multi-class-verify-matrix.md)。
- 构建后 cache-bust、延续直链与网关 check/save 断言模板见 [references/build-cache-and-gateway-assertions.md](references/build-cache-and-gateway-assertions.md)。
