
# 摘要
2026-12-10，助手更新了 import_repos.py，移除 build_cmd 和 ov() 各自前置 ov 所造成的重复 ov 前缀，peer 确认了文件更新。
# 2026-12-10（周四）聊天记录：
**assistant [peer=github.com-tyvt-skills]**：发现一个 bug：`build_cmd` 前置 `"ov"`，但 `ov()` 也前置它 → `ov ov add-resource`。worktree 排除生效了（无命中）。我来修复双前缀。
**user [peer=github.com-tyvt-skills]**：文件 D:\repository\skills\scripts\memory-pipeline\import_repos.py 已成功更新。


<!-- MEMORY_FIELDS
{
  "event_name": "double_prefix_fixed",
  "goal": "Fix command prefix",
  "summary": "On 2026-12-10, the assistant updated import_repos.py to remove the duplicated ov prefix caused by build_cmd and ov() each prepending ov, and the peer confirmed the file update.",
  "ranges": "24-25",
  "source_extraction_id": "4d4fa9a5149746b999c5f838ecd327ef",
  "version": 1,
  "memory_type": "events"
}
-->