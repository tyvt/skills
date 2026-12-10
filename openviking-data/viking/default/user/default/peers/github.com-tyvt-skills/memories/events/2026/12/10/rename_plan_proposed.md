# 摘要
On 2026-12-10, the assistant proposed renaming 234 OpenViking memories by using translated Chinese H1 titles for 161 files, rule-based Chinese descriptions for 73 files without Chinese titles, generating a complete mapping table without executing `ov mv`, then spot-checking the mapping and piloting the rename.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 有清晰先例：`ov mv <old_uri> <new_uri>`，中文文件名按 topic 命名（保留 .md，技术术语可保留）。

现在需要为 234 篇生成中文文件名。关键：文件名应基于记忆内容（标题/topic）翻译，而非逐字翻译 slug。已译正文有了，可从译文的 `# 标题` 提取中文标题作为新文件名。先分析 234 篇译文的标题分布与重复情况。
**user [peer=github.com-tyvt-skills]**: total= 234 no_cjk_title= 73 dup_title= 1
no_title samples: ['zentao_bug_6379.md', 'zentao_bug_6173.md', 'zentao_action_90036.md', 'zentao_6955.md', 'trade_signals_py.md', 'verification_receipt_table.md', 'break_even_py.md', 'zentao_6968.md', 'zentao_7034.md', 'zentao_7110.md', 'zs_input_number.md', 'live_snapshot.md']
dup samples: [('live_quote_overlay.md', 'live_quote_overlay.md', '实时报价叠加')]...
...
**assistant [peer=github.com-tyvt-skills]**: 有先例（`ov mv` 批量重命名 49 条葡语 slug）。命名核心：161 篇译文有中文标题可直接用；73 篇无中文标题（多为禅道编号/代码文件名）需规则兜底。先取这 73 篇的标题明细制定命名策略。
...
**assistant [peer=github.com-tyvt-skills]**: 有清晰先例。命名策略：161 篇用译文中文标题；73 篇无中文标题的按规则（禅道编号/代码文件名→中文描述）生成。先写脚本生成完整映射表（不执行 mv），抽查质量后再试点。


<!-- MEMORY_FIELDS
{
  "event_name": "rename_plan_proposed",
  "goal": "Plan Chinese renames",
  "summary": "On 2026-12-10, the assistant proposed renaming 234 OpenViking memories by using translated Chinese H1 titles for 161 files, rule-based Chinese descriptions for 73 files without Chinese titles, generating a complete mapping table without executing `ov mv`, then spot-checking the mapping and piloting the rename.",
  "ranges": "81-84,90,117",
  "source_extraction_id": "84318e1e0bb141ee9817cc283e1446fe",
  "version": 1,
  "memory_type": "events"
}
-->