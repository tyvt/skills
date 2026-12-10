- OpenViking 全量记忆中文化时翻译范围为全部（含 events/peer preferences），只译自然语言，产品名/标识符/代码/路径/命令/分支名/版本号原样保留，不改文件名与 URI slug。
- 既有 mojibake 按字节级原样保留，正文内特殊符号（如 U+2192 箭头）逐字抽取，禁止重打。
- 翻译按不超过 20 条/批推进，避免单次 completion 过长失真；写回用不含 MEMORY_FIELDS 的正文，API 用 wait=False 逐 URI，末尾统一 reindex（mode=vectors_only，分批）。
- 验收以 live store 磁盘 + API read 为准（abstracts.json 仅为翻译前快照）；sessions/ 子树或 URI 含非 ASCII 时 /content/write 返回 400，须磁盘直改 live store。
- 快照需双侧同步：own space 用 scripts/snapshot-openviking-memory.mjs，peers 用 scripts/snapshot-openviking-data.mjs（输出 skills/openviking-data/，覆盖 user/default 整树含 peers）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "OpenViking记忆中文化工作流",
  "source_extraction_id": "63e4d3d8e806423ab8491a190452cd04",
  "version": 1,
  "memory_type": "preferences"
}
-->