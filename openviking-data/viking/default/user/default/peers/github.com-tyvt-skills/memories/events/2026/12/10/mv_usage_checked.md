
# 摘要
2026-12-10，用户展示了 OpenViking v0.5.5 的 ov mv 帮助，其中规定 ov mv <from-uri> <to-uri>，支持 JSON/表格输出、紧凑渲染、账户与用户覆盖，并可通过 ov stat <to-uri> 和 ov read <to-uri> 做后续验证。
# 2026-12-10（星期四）聊天记录：
**user [peer=github.com-tyvt-skills]**：OpenViking v0.5.5 · ov mv
Move or rename a resource.

Usage:
  ov mv <from-uri> <to-uri>

Examples
  ov mv viking://notes/draft.md viking://notes/final.md
      Rename a file resource.

Arguments
  <from-uri>                         Source URI
  <to-uri>                           Target URI

Global options
  -o, --output <table|json>          Choose human table output or machine-readable JSON
  -c, --compact <true|false>         Use compact table/JSON rendering
  --account <account>                Override X-OpenViking-Account for this command
  --user <user>                      Override X-OpenViking-User for this command

Next
  ov stat <to-uri>                   Confirm the resource metadata....


<!-- MEMORY_FIELDS
{
  "event_name": "mv_usage_checked",
  "goal": "Check mv usage",
  "summary": "On 2026-12-10, the user displayed OpenViking v0.5.5 `ov mv` help, which specified `ov mv <from-uri> <to-uri>` with JSON/table output, compact rendering, account and user overrides, and follow-up verification through `ov stat <to-uri>` and `ov read <to-uri>`.",
  "ranges": "59-63",
  "source_extraction_id": "84318e1e0bb141ee9817cc283e1446fe",
  "version": 1,
  "memory_type": "events"
}
-->