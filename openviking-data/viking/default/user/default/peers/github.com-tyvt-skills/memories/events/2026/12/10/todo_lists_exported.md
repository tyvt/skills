# Summary
On 2026-12-10, the peer reclassified 6984 candidates and exported %TEMP%\ov_disk_scan\clean_english_todo.json (532 clean English bodies for full translation), mojibake_keep.json (52 mojibake bodies to preserve), titles_todo.json (1121 non-Summary titles, including 871 title-only and 250 both), and bodies_todo.json (584 foreign-language bodies). The classification matrix recorded 5502 Summary/CJK/ok, 181 Summary/foreign/ok, 153 empty/foreign/ok, 27 empty/error, 871 other/CJK/ok, and 250 other/foreign/ok entries.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...md）frontmatter 正常、正文为中文模板（见 ov_free18_apply.py 的译文表），确认 hop4 的 sidecar 中文化已落盘生效。**sidecar 不重做**。
- **hop5 精化分类并导出清单**：对 candidates.json 6984 条按 error/is_sidecar/title/正文 CJK/Latin 扩展字符重新分类，导出：
  - `clean_english_todo.json` = 532 篇干净英文正文（按长度升序，需 LLM 全文翻译）
  - `mojibake_keep.json` = 52 条 mojibake 正文（原样保留，不译）
  - `titles_todo.json` = 1121 条非 Summary 标题（title-only 871 / both 250；大量为产品名/标识符须原样保留）
  - `bodies_todo.json` = 584 篇外文正文原始集合（含上面 532+52）
  - 矩阵：Summary/bodyCJK/ok=5502，Summary/bodyForeign/ok=181，empty/bodyForeign/ok=153，empty/err=27，other/bodyCJK/ok=871，other/bodyForeign/ok=250。...

<!-- MEMORY_FIELDS
{
  "event_name": "todo_lists_exported",
  "goal": "Export translation todos",
  "summary": "On 2026-12-10, the peer reclassified 6984 candidates and exported %TEMP%\\ov_disk_scan\\clean_english_todo.json (532 clean English bodies for full translation), mojibake_keep.json (52 mojibake bodies to preserve), titles_todo.json (1121 non-Summary titles, including 871 title-only and 250 both), and bodies_todo.json (584 foreign-language bodies). The classification matrix recorded 5502 Summary/CJK/ok, 181 Summary/foreign/ok, 153 empty/foreign/ok, 27 empty/error, 871 other/CJK/ok, and 250 other/foreign/ok entries.",
  "ranges": "11-14",
  "source_extraction_id": "59ffd1848e7e4fabbaa336e921a3beda",
  "version": 1,
  "memory_type": "events"
}
-->