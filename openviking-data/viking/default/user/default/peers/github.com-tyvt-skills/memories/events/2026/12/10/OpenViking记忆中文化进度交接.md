# Summary
2026-12-10，github.com-tyvt-skills 接续“OpenViking全量记忆中文化并同步快照”项目的 hop14/hop15 交接，并向用户回报目标与待办。用户原目标为对全量文件（含所有 peer 副本、标题、abstract）重扫后写回，并注意实际生效空间与 skills 目录记忆备份两侧同步；确认翻译范围为全部（含 events/peer preferences）、不改文件名/URI slug、快照同步后提交并推送。截至该日正文已中文化 idx 0–164（trans_status 165 行；hop14 完成 idx 145–164，APPLY=True ok=20/fail=0/skip=0），中文 sidecar 2536/2536 与 Summary 标题 5683 篇已完成不重做；剩余正文 idx 165–531（367 篇）、标题 1121 条、reindex、复扫验收、双侧快照同步、git 提交推送与 TEMP 清理。完成判定为磁盘复扫 CANDIDATES=0 且 SIDECAR_FOREIGN=0（白名单除外）+ 双侧快照同步 + git 提交推送；链路不设 maxHops，仅以未完成项清空为终止条件。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: 确认选项：翻译范围=全部（含 events/peer preferences）；不改文件名/URI slug；快照同步后提交并推送。

## 已完成
- hop1-8（不重做）：磁盘全量扫描/备份/写回形态验证/恢复演练；5683 篇 Summary 标题中文化；2536/2536 sidecar 中文化；vectors_only reindex 不覆盖中文验证；hop5 分类精化导出 4 清单；hop6 端到端流水线+5 篇试点+batch1；hop7 idx 25–44；hop8 idx 45–64。
- hop10（不重做）：正文 idx 65–84（20 条）写回，trans_status 65→85；抽查 4 条均中文落地。
- hop11（不重做）：正文 idx 85–104（20 条）写回，trans_status 85→105；抽查 3 条均中文落地。
- hop12（不重做）：正文 idx 105–124（20 条）写回，trans_status 105→125；抽查 3 条均中文落地。
- hop13（不重做）：正文 idx 125–144（20 条）写回，trans_status 125→145；抽查 6 条中文落地，mojibake 字节级原样。
- **hop14 新增**：正文 idx 145–164（20 条）写回。`ov_export_nat.py 145 20` → `to_translate_batch.json` → 主模型直译经 `ov_write_b8.py` 写 `translations_batch8.json`（20/20 hasCJK=True、noCJK=[]；155 三处箭头 U+2192 与 158 反引号内 mojibake 从原文程序化抽取原样保留）→ `ov_assemble_batch.py <绝对路径> assembled_batch8.json` → `ov_apply_trans.py <绝对路径> --apply`，结果 `APPLY=True {'ok':20,'fail':0,'skip':0} total=20`。trans_status 现 165 行。
- hop14 验证：`mcp__openviking__read`（uris 数组）抽查 local_redis_setup.md / code_delivery.md / login_navigation.md / workbench_login_guard.md 4 条，均中文落地；标识符（`127.0.0.1 redis`、`6379`、`192.168.1.100:16379`、Nacos `wuxi-xishan-benefit`/`shared-redis.yml`、@RequestMapping、LeaseLessorEntity、`prepareLoginTarget`、`complexPage`、`ensureLogin`、`LOGIN_PAGE`、`handleSwitchArea`、`bug 7335`）、路径、反引号内容原样保留；155 三个 `→`、158 的 `当前账号暂无可用小区` mojibake 字节级原样。

## 未完成
1. **剩余正文中文化**：clean_english_todo.json 532 篇，已完成前 165（idx 0–164）；剩余 idx 165–531（367 篇）按流水线 ≤20/批继续（下一批 ov_export_nat.py 165 20 → batch9）。
2. **剩余标题中文化**：titles_todo.json 1121 条；产品名/标识符/代码/路径/命令/分支名/版本号原样保留，只译自然语言。≤20/批，复用 assemble + apply。
3. **reindex**：全部写回后对 affected URI 跑 `/api/v1/content/reindex`（mode=vectors_only, wait=true）分批。
4. **复扫验收**：重跑 `%TEMP%\ov_disk_scan.py`，确认 CANDIDATES/SIDECAR_FOREIGN 降到 0 或仅剩白名单；分层抽样 API read。**验收以 live store 磁盘 + API read 为准，abstracts.json 是翻译前快照**。
5. **快照同步**：own space `scripts/snapshot-openviking-memory.mjs`；peers 用 `scripts/snapshot-openviking-data.mjs`（输出 skills/openviking-data/，覆盖 user/default 整树含 peers）。
6. **提交推送**：git 提交并推送（GIT_EDITOR=true）。
7. **清理 TEMP**：`ov_*` 脚本/logs/`ov_disk_scan/`，删前校验路径前缀。

## 关键决策与约束
`chain_id=OpenViking全量记忆中文化并同步快照`；`hop=14`（本文件，下一跳 hop15）；`完成判定`=磁盘复扫 CANDIDATES=0 且 SIDECAR_FOREIGN=0（产品名/标识符/mojibake 白名单除外）+ 双侧快照同步 + git 提交推送。
- 按 AGENTS.md P0：链式 prompt **不设 maxHops**，链路终止只看第 4 节「未完成项」是否清空，与跳数无关；任何一跳不得因到达 maxHops / 标「最后一跳」主动终止。
- 写回形态：发**不含** MEMORY_FIELDS 的正文；API 用 `wait=False`（逐 URI）；末尾统一 reindex。
- 产品名/标识符/代码/路径/命令/既有 mojibake 字节**原样保留**，只译自然语言。mojibake 用 `bt_all(k, marker)` 从 `to_translate_batch.json` 原文反引号内程序化抽取，禁止重打；正文内非反引号的特殊符号（如 U+2192 箭头）用 `[c for c in nat(k) if ord(c)==0x2192]` 逐字抽取，禁止重打。
- **API 写保护**：sessions/ 子树 + URI 含非 ASCII → `/content/write` 400，必须磁盘直改 live store `...\user\default\<rel_path>`；ov_apply_trans.py 已自动分流。
- reindex `vectors_only` 安全；whole-tree 会 cursor 早停，分批。
- **≤20/批**：translate 批次大小上限，避免单次 completion 过长失真。
- 首次 on-disk 写会被 orchestrator-gate 拦，须先 `todo_write` 列出计划再重试写；本链仅写 %TEMP% 数据与 live store，无源码改动，build 不适用（构建未执行）。build-gate 提示不适用，禁止因此跑 npm build。
- 主会话不要叠加纯推理步；直接推进下一个 export →
[token-guard] 结果已截断；logRef=a749bd0159234749be145c6389699bda，用 p0_log_read 窄读（2000字符/40行）。
**assistant [peer=github.com-tyvt-skills]**: Still truncated before the final section. Let me get the line count and read only the last ~15 lines.
**user [peer=github.com-tyvt-skills]**: TOTAL_LINES=46
- **API 写保护**：sessions/ 子树 + URI 含非 ASCII → `/content/write` 400，必须磁盘直改 live store `...\user\default\<rel_path>`；ov_apply_trans.py 已自动分流。
- reindex `vectors_only` 安全；whole-tree 会 cursor 早停，分批。
- **≤20/批**：translate 批次大小上限，避免单次 completion 过长失真。
- 首次 on-disk 写会被 orchestrator-gate 拦，须先 `todo_write` 列出计划再重试写；本链仅写 %TEMP% 数据与 live store，无源码改动，build 不适用（构建未执行）。build-gate 提示不适用，禁止因此跑 npm build。
- 主会话不要叠加纯推理步；直接推进下一个 export → 翻译 → assemble → apply 循环。

## 文件锚点
- 工作区：`D:\repository\skills`。上一跳：`D:\plan\skills\HANDOFF-CHAIN-OpenViking全量记忆中文化并同步快照-hop13-20261210-1512.md`。
- 扫描产物：`%TEMP%\ov_disk_scan\`（clean_english_todo.json / titles_todo.json / mojibake_keep.json / candidates.json + backup\ + sidecar_disk_backup\ + trans_status.jsonl）。
- **流水线脚本（全在 %TEMP）**：`ov_export_nat.py`（导出待译 nat）、`ov_write_bN.py`（主模型直译写 translations_batchN.json）、`ov_assemble_batch.py <译文json> <out_name>`（保留 frontmatter/MEMORY_FIELDS 组装 full_content）、`ov_apply_trans.py <assembled绝对路径> --apply`（API/磁盘自动分流写回并追加 trans_status.jsonl）。译文写法：用 `r"""..."""` 原始字符串逐条 `T["idx"]`，产品名/路径/测试原文原样，mojibake 用 `bt_all` 从原文反引号内抽取、正文内特殊符号用列表推导逐字抽取，末尾 `json.dump(T, ..., ensure_ascii=False)`，并 assert 20 键齐全 + 每条含 CJK。

## 新会话第一步
1. 先读本文件「原始目标」与「关键决策与约束」节并向用户回报目标与待办；第「未完成」节非空 → 继续，不终止（不设 maxHops）。
2. 按「未完成」节顺序：从 clean_english_todo.json idx 165 起，用流水线（ov_export_nat.py 165 20 → 主模型直译或校验过的翻译 → ov_assemble_batch.py → ov_apply_trans.py --apply）批量翻译写回正文；再做 titles_todo 标题（产品名/标识符原样）→ reindex → 复扫验收（live store 为准）→ snapshot-data/memory 同步 → git 提交推送（GIT_EDITOR=true）→ 清理 TEMP。
3. 中文 sidecar 2536/2536 + Summary 标题 5683 已完成，不要重做；只处理剩余标题/正文 + 收尾。
**assistant [peer=github.com-tyvt-skills]**: 我已读完交接文档（hop14 → 本跳 hop15）。按「新会话第一步」先回报目标与待办：

## 接到的目标
用户原话：**「全量文件（含所有 peer 副本、标题、abstract）重新扫一遍再写回，注意实际生效的空间和 skills 目录里面的记忆备份问题，两边要同步」**
- 确认范围：全部（含 events/peer preferences）；不改文件名/URI slug；快照同步后提交并推送。
- 完成判定：磁盘复扫 CANDIDATES=0 且 SIDECAR_FOREIGN=0（白名单除外）+ 双侧快照同步 + git 提交推送。

## 待办（按「未完成」节顺序，不重跑已完成项）
1. **剩余正文中文化**：idx 165–531（367 篇），本跳从 `ov_export_nat.py 165 20` → batch9 起。
2. **剩余标题中文化**：`titles_todo.json` 1121 条，≤20/批。
3. **reindex**：vectors_only 分批。
4. **复扫验收**：live store 磁盘 + API read 为准。
5. **快照同步**：own space + peers 双侧。
6. **git 提交推送**（GIT_EDITOR=true）。
7. **清理 TEMP**。

已完成（不重做）：Summary 标题 5683 篇、sidecar 2536/2536、正文 idx 0–164。

先核验流水线脚本与当前进度状态，再推进 batch9。

<!-- MEMORY_FIELDS
{
  "event_name": "OpenViking记忆中文化进度交接",
  "goal": "中文化进度交接",
  "summary": "2026-12-10，github.com-tyvt-skills 接续“OpenViking全量记忆中文化并同步快照”项目的 hop14/hop15 交接，并向用户回报目标与待办。用户原目标为对全量文件（含所有 peer 副本、标题、abstract）重扫后写回，并注意实际生效空间与 skills 目录记忆备份两侧同步；确认翻译范围为全部（含 events/peer preferences）、不改文件名/URI slug、快照同步后提交并推送。截至该日正文已中文化 idx 0–164（trans_status 165 行；hop14 完成 idx 145–164，APPLY=True ok=20/fail=0/skip=0），中文 sidecar 2536/2536 与 Summary 标题 5683 篇已完成不重做；剩余正文 idx 165–531（367 篇）、标题 1121 条、reindex、复扫验收、双侧快照同步、git 提交推送与 TEMP 清理。完成判定为磁盘复扫 CANDIDATES=0 且 SIDECAR_FOREIGN=0（白名单除外）+ 双侧快照同步 + git 提交推送；链路不设 maxHops，仅以未完成项清空为终止条件。",
  "ranges": "41-79",
  "source_extraction_id": "63e4d3d8e806423ab8491a190452cd04",
  "version": 1,
  "memory_type": "events"
}
-->