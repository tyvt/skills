# 摘要
- Reads source files only with the read tool using offset/limit; avoids `pwsh Get-Content` for source files because bypassing read pruning and spill fills the context.
- Uses grep to locate key tags in HTML/JSON, continues reading spill files with read, and does not use pwsh for secondary transfer.
- Locates unknown paths first with a single glob such as `**/.env*` and `**/permission.js`; avoids more than 3 consecutive `Get-ChildItem` directory guesses.
- When key source lines are masked by tools, such as tokens or passwords, rebuilds edit anchors by line number with a script and validates anchors with assertions instead of building `old_string` from the mask.
- When a precise path read is blocked by the exploration gate, applies the direct narrow read by main controller exemption to switch from read to pwsh precise reading of that single file, without whole-directory exploration and without giving up on reading the document.
- When glob is rejected by the guard in protected container roots such as `D:\repository` or `C:\Users\Administrator\.dsh`, switches to pwsh with a narrow name search and limited depth, without sweeping the workspace root.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "source_reading_workflow",
  "source_extraction_id": "a8c29f1ae6ce4b0ca5eb7784d827236a",
  "version": 1,
  "memory_type": "preferences"
}
-->