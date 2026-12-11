# 摘要
于 2026-12-10, the bug_root_cause subtree ov reindex still returned '[CONFLICT] already has a reindex in progress' at hop=23, so extract --wait and changed_files_ab were not executed; the MCP glob subtree contained only 17 entries (<20), acceptance was not met, and the ContentWrite queue remained backed up with about 9067 entries.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: <path>C:\Users\Administrator\.openviking\data\viking\default\user\default\peers\github.com-tyvt-skills\memories\events\2026\12\10\bug_root_cause子树重索引冲突阻塞.md</path>
<type>file</type>
<content>
1: # 摘要
2: 2026-12-10，bug_root_cause 子树 ov reindex 仍返回 [CONFLICT] already has a reindex in progress，extract --wait 与 changed_files_ab 因 busy 未执行；MCP glob 子树仅 17 条（<20），验收未达成；ContentWrite 队列积压约 9067 条。
3: # 2026-12-10 (Thursday) ChatLog:
4: **user [peer=github.com-tyvt-skills]**: ## 交接原因与阈值证据
5:
6: - hop=23：执行「reindex 无 CONFLICT → extract」；`ov reindex` 仍 **CONFLICT**；`extract --wait` / `changed_files_ab` 未执行。
7:
8: ## 原始目标

(Showing lines 1-8 of 60. Use offset=9 to continue.)
</content>


<!-- MEMORY_FIELDS
{
  "event_name": "reindex_conflict_persists",
  "goal": "Track persistent reindex conflict",
  "summary": "On 2026-12-10, the bug_root_cause subtree ov reindex still returned '[CONFLICT] already has a reindex in progress' at hop=23, so extract --wait and changed_files_ab were not executed; the MCP glob subtree contained only 17 entries (<20), acceptance was not met, and the ContentWrite queue remained backed up with about 9067 entries.",
  "ranges": "0-4",
  "source_extraction_id": "5d1d69d6d93e491e963fa81ba3b4d75a",
  "version": 1,
  "memory_type": "events"
}
-->