---
name: backend-live-verify-cleanup
description: Runs local-dev backend API live checks (token, headers, controller-accurate bodies), dual-path success/failure assertions with DB proof, id-scoped test-data teardown with UNION ALL verification, then optional git push SHA check and deck issue comment-before-close. Use when verifying a save/create API on gateway 8080, cleaning lease-contract-style test rows, or closing a ticket after dev实机验证.
whenToUse: 本地后端已重启、要在 dev 实机验新建/保存接口（含事务回滚或附件改挂）、按雪花 id 清零测试数据并复核、或验证完 commit/push 后 deck 关票时使用。不要用本技能替代纯前端部署（web-deploy）或禅道分诊（deck-issue-triage）。
version: 1
scope: 本地网关/服务已监听；dbx 可连目标库；可选已登录 H5 的 agent-browser 会话；worktree 内提交推送走 submodule-commit。
out-of-scope: 禅道单据根因分析全文、生产发布、未授权的宽表批量删、凭猜测的 API 字段名或登录凭据。
---

# backend-live-verify-cleanup

本地 dev **实机验证 → 按 id 清零 → 推送核对 → deck 收口** 的固定纪律。通用浏览器 CLI 见 **agent-browser**；分支提交顺序见 **submodule-commit**；worktree 门禁见 **repo-safety**。

## Steps

### 0. 前置确认

1. 确认网关与服务端口在监听（示例：8080 网关、9213 presale）；未监听则先按项目文档启动，不要带病发请求。
2. 用 **dbx** 查表时先 `ALL_TABLES` / `OWNER` 确认真实表名（常见 `T_` 前缀、`ZHISHU_PRESALE` 等），禁止直接用无 schema 的裸表名。
3. 业务状态码以常量/库内实值为准（示例：`BIZ_STATE='2'` 表示完结），不要硬猜 `FINISHED` 字符串。

### 1. 取 dev token（不重新登录）

1. 在已登录 dev 的 H5 工程目录下，用 **agent-browser** 指定会话（`agent-browser session list` 选已有会话，如 `ext-t1-hop*`）。
2. 从页面上下文读取 token，**不要**在对话里复述完整 token：
   - `localStorage.getItem('identity')` → JSON → `token`（及如需 `userId`）。
   - 大段 JS **写入临时 `.js` 再 `eval`**，禁止 PowerShell here-string 直传多行脚本（易 `SyntaxError: Unexpected identifier`）。
3. 将 token 落盘到用户临时文件供后续 PowerShell 使用，例如 `$env:TEMP\dev-token.txt`，每步 `(Get-Content ... -Raw).Trim()`。

### 2. PowerShell 调 HTTP API

1. **必须**用 `System.Collections.Generic.Dictionary[string,string]` 承载请求头；**禁止** `@{}` / 字符串假扮 Headers（会 `Cannot bind parameter 'Headers'`）：

```powershell
$tok = (Get-Content "$env:TEMP\dev-token.txt" -Raw).Trim()
$hdr = New-Object 'System.Collections.Generic.Dictionary[string,string]'
$hdr.Add('Authorization', $tok)
Invoke-RestMethod -Uri 'http://localhost:8080/...' -Method Post -Body $body -ContentType 'application/json; charset=utf-8' -Headers $hdr
```

2. **入参字段名从 controller/DTO 源码确认**后再组 body。示例：`POST .../leaseContract/c/detail` 使用 **`id`**，不是 `leaseContractId`；400 且提示「ID不能为空」时先读 `*CendController.java` / `*SaveDto.java` 再改 JSON。
3. 雪花 **19 位 ID** 在浏览器 JS / JSON 中一律 **字符串**（`"sourceId":"21326..."`），禁止当 Number（否则精度丢失 → 误报「来源合同不存在」）。
4. 在 **agent-browser eval** 内发 `extensionSave` 等同理：body 字段与前端 `leaseContractExtension.js` / `request.js` 对齐；失败路径可故意 omit `signDate` 等必填项。

### 3. 造探测数据（可选）

1. 需要验证附件改挂/回滚时：先上传临时桶附件（负 `busId` 或项目约定临时桶），记下 `appendixId`、初始 `BUS_ID`。
2. 成功路径前记录源单附件条数（`BUS_ID` = 源合同 id），供清理后「未误删源单」断言。

### 4. 失败路径断言（事务/校验）

1. 发**缺必填**的 body（示例：无 `signDate`），期望 HTTP 4xx/业务码 + 明确文案（示例：`请填写合同签订日期`）。
2. **dbx** 断言探测附件 `BUS_ID` **仍为**临时桶/原值，未改挂到新单。
3. **dbx** 断言**无新主单**落库：按已知最大 id 或 `CREATE_TIME` 窗口查 `T_LEASE_CONTRACT`，不应出现本轮新 id。
4. 三项全过记 **失败路径 PASS**。

### 5. 成功路径断言

1. 补齐必填后重试保存接口，期望 `code=200` 且返回新主单 id（字符串保存变量）。
2. **dbx** 查主表：新行存在、关键字段符合预期（`SIGN_DATE`、`SOURCE_LEASE_CONTRACT_ID` 等按票需求）。
3. **dbx** 查 `T_APPENDIX`：探测件 `BUS_ID` 已改为新主单 id（附件改挂场景）。
4. 可选： tail 服务日志，确认无 `APPENDIX_TRANSFER_AFTER_COMMIT_FAILED` 等错误关键字。
5. 记录本轮 **新单 id** 及关联子表行，供清理使用。

### 6. 按 id 清零测试数据

**只用本轮新单 id 作 WHERE 条件**；禁止 `CREATE_USER`、时间范围宽删。

删除顺序（先子后主，贴合外键依赖）：

| 顺序 | 表（示例 schema） |
|------|-------------------|
| 1 | `COMMON_FRAMEWORK.T_APPENDIX` WHERE `BUS_ID` = 新单 id（或按 `APPENDIX_ID` 列表） |
| 2 | `ZHISHU_PRESALE.T_LEASE_CONTRACT_CO_OWNER` |
| 3 | `ZHISHU_PRESALE.T_LEASE_CONTRACT_LESSOR` |
| 4 | `ZHISHU_PRESALE.T_LEASE_CONTRACT_LESSEE` |
| 5 | `ZHISHU_PRESALE.T_LEASE_CONTRACT` |

聚合复核 SQL 模板见 [references/cleanup-verification.sql](references/cleanup-verification.sql)。

### 7. 提交与推送核对

1. 在**任务 worktree**内 `git status` / `diff`，仅提交本票文件；提交信息带票号。
2. `node .../submodule-commit/scripts/git-ab.mjs <wt> --fetch <branch>` 看 ahead/behind。
3. `git push origin <branch>` 后：`git ls-remote origin <branch>` 与本地 `git rev-parse HEAD` **SHA 一致**再宣告推送完成。

### 8. Deck 关票（两步）

1. `deck_issue_get` 取正文指纹（关票前如需改正文用 digest 乐观锁）。
2. **第一次** `deck_issue_patch`：`progress`（100% + 简要 PASS 证据）+ `comment`（实施摘要、双路径结果、commit SHA）。
3. **第二次** `deck_issue_patch`：`close=true` + `closeReason`（ acceptance 是否满足、数据已清理）。
4. 不要在一次 patch 里同时丢 comment 与 close 导致字段丢失（与 handoff-closeout 互补：本技能只规定验证后的收口顺序）。

## Pitfalls

| 现象 | 处理 |
|------|------|
| `无效的表或视图名[LEASE_CONTRACT]` | 查 `ALL_TABLES`，使用 `OWNER.T_LEASE_CONTRACT` |
| `Cannot bind parameter 'Headers'` | 改用 `Dictionary[string,string]` |
| `/c/detail` 400「租赁合同信息ID不能为空」 | body 改 `{"id":"..."}`，读 controller |
| JS 大数精度 / 来源合同不存在 | JSON 内 id 全用字符串 |
| agent-browser eval SyntaxError | JS 写临时文件再 eval |
| 探测附件 BUS_ID 已变但以为失败路径失败 | 失败路径必须同时查附件 + 主表是否新增 |
| 清理后源单附件少了 | 删除条件仅新单 id；复核 `SOURCE_APPX_INTACT` 计数 |

## Verification

- [ ] Token 来自已登录会话 `identity.token`，非编造
- [ ] 至少一条失败路径 + 一条成功路径，且与 dbx 断言一致
- [ ] 清理后 UNION ALL 各子表/主表/新单附件计数为 0
- [ ] 源单附件条数与清理前一致（若适用）
- [ ] 推送后 remote SHA = 本地 HEAD（若本票要求提交）
- [ ] Deck：先 comment+progress，再 close

## References

- 清理复核 SQL：[references/cleanup-verification.sql](references/cleanup-verification.sql)
