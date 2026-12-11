# write memory.py（实体记录）
`write_memory.py` is the Phase 0 write layer that deterministically writes one frontmatter decision memory to OpenViking.

## Purpose And Interface
- Located at `D:\repository\skills\scripts\memory-pipeline\write_memory.py`.
- It uses the `ov` CLI, not `memory_store`, so writes do not trigger the session extraction chain.
- Usage: `python write_memory.py <markdown file>` validates, writes, and reads back; `--check` validates only; `--dry-run` prints the ov command without writing.
- It writes to `viking://user/default/memories/entities/decisions/{decision_id}.md` using `URI_PREFIX`.
- `parse_frontmatter` parses simple `key: value` lines between `---` markers.

## Validation
- `REQUIRED` frontmatter fields are `decision_id`, `source_repo`, `commit_sha`, and `created`.
- `check()` rejects missing frontmatter, missing required fields, detected sensitive values, or a body shorter than 20 characters.
- Sensitive rules reject private keys (`-----BEGIN (RSA |EC )?PRIVATE KEY-----`), AWS keys (`AKIA[0-9A-Z]{16}`), bearer tokens, password/secret assignments, and internal IPs in `10.x.x.x` or `192.168.x.x` ranges.
- Users are told to use `{{ov_privacy:...}}` references instead of real sensitive values; the script does not auto-rewrite content.

## CLI Layer
- `ov(args)` runs `["ov"] + args` with UTF-8 text capture and a 120-second timeout.
- A nonzero `ov` return code raises `RuntimeError` with a stderr excerpt.
- After validation, the script reads the markdown file, derives the URI from `decision_id`, and proceeds into the ov write path; the captured excerpt did not include the remaining write code.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "scripts",
  "name": "write_memory_py",
  "source_extraction_id": "1d29ac9b2982425099a920694fd55d5d",
  "version": 1,
  "memory_type": "entities"
}
-->