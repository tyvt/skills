# OpenViking全量记忆中文化并同步快照
跨多跳执行的记忆中文化任务链（chain_id=OpenViking全量记忆中文化并同步快照），截至 2026-12-10 进行到 hop22（下一跳 hop23），目标是把实际生效空间与 skills 备份两侧的全量记忆统一中文化后提交推送。

## 目标与完成判定
- 用户原话：「全量文件（含所有 peer 副本、标题、abstract）重新扫一遍再写回，注意实际生效的空间和 skills 目录里面的记忆备份问题，两边要同步」。
- 确认选项：翻译范围=全部（含 events/peer preferences）；不改文件名/URI slug；快照同步后提交并推送。
- 完成判定：磁盘复扫 CANDIDATES=0 且 SIDECAR_FOREIGN=0（产品名/标识符/mojibake 白名单除外）+ 双侧快照同步 + git 提交推送。

## 关键决策与约束
- 链式不设 maxHops，终止只看「未完成」节清空；写回发不含 MEMORY_FIELDS 的正文、API wait=False 逐 URI，末尾统一 reindex；ov_assemble_batch.py/ov_apply_trans.py 参数须用 %TEMP%\ov_disk_scan\ 下绝对路径。
- 产品名/标识符/代码/路径/命令/分支名/版本号/既有 mojibake 原样保留，只译自然语言；CJK 控制台 mojibake 仅显示假象，真实字节用 read 工具看。
- token 保留法：b13-b16 用 @@Tn@@ 占位符，b17 起推荐直接逐字法（反引号 token 逐字复制，末尾 assert noCJK=[] lostTokens={}）；长 nat 行（如 idx 333，1989 字符）先 dump 到 nat333.txt 再 read。
- API 读验证用 GET + querystring（/api/v1/content/read?uri=<>&limit=-1），POST 405；非 ASCII URI 走磁盘直读，result 为直接字符串。
- API 写保护：sessions/ 子树与 URI 含非 ASCII 时 /content/write 400，须磁盘直改 live store（..\user\default\<rel_path>）；reindex vectors_only 安全，whole-tree 会 cursor 早停；无源码改动不要跑 npm build。

## 已完成（不重做）
- hop1-18：磁盘全量扫描/备份/写回形态验证/恢复演练；5683 篇 Summary 标题中文化；2536/2536 sidecar 中文化；vectors_only reindex 验证；hook5 分类精化；端到端流水线+试点；正文 idx 0–264（batch1-13）。
- hop19-21：正文 idx 265–324（batch14-16）。
- hop22：正文 idx 325–344（batch17）写回成功（APPLY=True，ok=20/fail=0/skip=0），trans_status 345 行；API read 抽查 idx 325/330/333/338/344 均 CJK=True，330 的 CJK 路径与隐私/网关 token 逐字保留。

## 待办
- 剩余正文：clean_english_todo.json 532 篇已完成 345，剩 idx 345–531（187 篇）从 batch18 起 ≤20/批（python ov_export_nat.py 345 20）。
- 剩余标题：titles_todo.json 1121 条，≤20/批，产品名/标识符原样保留。
- reindex：affected URI 跑 /api/v1/content/reindex（mode=vectors_only, wait=true）分批。
- 复扫验收：重跑 ov_disk_scan.py，确认 CANDIDATES/SIDECAR_FOREIGN 降到 0 或仅剩白名单，以 live store 磁盘+API read 为准（abstracts.json 是翻译前快照）。
- 快照同步：own space 用 scripts/snapshot-openviking-memory.mjs，peers 用 scripts/snapshot-openviking-data.mjs（输出 skills/openviking-data/ 覆盖 user/default 整树含 peers）；最后 git 提交推送（GIT_EDITOR=true）并清理 TEMP 的 ov_* 脚本/logs/ov_disk_scan/（删前校验路径前缀）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "中文化任务",
  "name": "openviking_localization_chain",
  "source_extraction_id": "33cca0ac8bf748e6bcd5d98e8d7ae07a",
  "version": 1,
  "memory_type": "entities"
}
-->