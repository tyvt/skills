# 摘要
On 2026-12-10, the Phase0 write mode was confirmed as `ov write <uri> --from-file <path> --wait --mode create` after checking OpenViking v0.5.5 command options.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: 开工所需事实已够：脚本用 `ov` CLI 连接层。确认 `ov write` 参数格式（写 Phase0 脚本必需），然后落地 config + write_memory.py。
**user [peer=github.com-tyvt-skills]**: OpenViking v0.5.5 · ov write
Update text content in an existing resource.

Usage:
  ov write [OPTIONS] <uri>

Examples
  ov write viking://notes/todo.md --content "Ship config UX"
      Replace a file with inline text.
  ov write viking://notes/todo.md --from-file ./todo.md --wait
      Write from disk and wait for processing.

Arguments
  <uri>                              Viking URI

Common options
  --content <text>                   Content to write
  --from-file <path>                 Read content from a local file
  --append                           Append instead of replacing the file
  --wait                             Wait for async processing to finish

Advanced options
  --mode <replace|append|create>     Write mode: replace, append, or create (default: replace)
  --processing-mode <semantic_and_vectors|vectors_only>
      Content post-write processing mode
  --edit-source <manual|agent|compile>
      Who made the edit, recorded in Compile output versions

Options
  --tags <tags>                      Comma-separated k=v retrieval tags to write with the content
  --tag-mode <replace|append|clear>  Tag update mode; clear does not require --tags
  --acl <acl>                        ACL JSON, for example {"acl_mode":"restricted","entries":[]}

Global options
  -o, --output <table|json>          Choose human table output or machine-readable JSON
  -c, --compact <true|false>         Use compact table/JSON rendering
  --account <account>                Override X-OpenViking-Account for this command
  --user <user>                      Override X-OpenViking-User for this command

Next
**assistant [peer=github.com-tyvt-skills]**: 已确认写入走 `ov write <uri> --from-file <path> --wait --mode create`。现在落地 Phase0 两文件。先看 frontmatter 规范（读一条现有决策类记忆的结构）。


<!-- MEMORY_FIELDS
{
  "event_name": "write_mode_confirmed",
  "goal": "Record Phase0 write mode",
  "summary": "On 2026-12-10, the Phase0 write mode was confirmed as `ov write <uri> --from-file <path> --wait --mode create` after checking OpenViking v0.5.5 command options.",
  "ranges": "67-79",
  "source_extraction_id": "8285407de7544cc5a12a5a287cc7f084",
  "version": 1,
  "memory_type": "events"
}
-->