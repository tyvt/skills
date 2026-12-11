# 摘要
于 2026-12-10, `ov task status 7fef9c2f-2b73-44d8-907b-5921b88ab18e --sudo` failed with exit code 1 because `--sudo` requires `root_api_key` in `~/.openviking/ovcli.conf`.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: [stderr]
ov task status 7fef9c2f-2b73-44d8-907b-5921b88ab18e --sudo

╭─ Configuration Error ────────────────────────────────────────────────╮
│ --sudo requires root_api_key in ~/.openviking/ovcli.conf.            │
╰──────────────────────────────────────────────────────────────────────╯

Next:
  ov config       Edit the active config
  ov config show  Show the active config
[exit code: 1]


<!-- MEMORY_FIELDS
{
  "event_name": "sudo_config_missing",
  "goal": "Record sudo config error",
  "summary": "On 2026-12-10, `ov task status 7fef9c2f-2b73-44d8-907b-5921b88ab18e --sudo` failed with exit code 1 because `--sudo` requires `root_api_key` in `~/.openviking/ovcli.conf`.",
  "ranges": "140-142",
  "source_extraction_id": "2266463229434e2e88e7ca8d83c09d57",
  "version": 1,
  "memory_type": "events"
}
-->