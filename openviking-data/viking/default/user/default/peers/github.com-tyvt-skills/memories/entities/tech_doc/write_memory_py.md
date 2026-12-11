# write memory.py（实体记录）
This is the github.com-tyvt-skills Phase0 decision-memory write script for deterministically writing frontmatter decisions to OpenViking.

## Purpose
- Writes a markdown decision memory through the `ov` CLI rather than `memory_store`, avoiding the session extraction chain.
- Usage: `python write_memory.py <md>` validates, writes, and reads back; `--check` validates only; `--dry-run` prints the `ov` command without writing.
- Targets `viking://user/default/memories/entities/decisions/<decision_id>.md`.

## Validation
- Required frontmatter fields are `decision_id`, `source_repo`, `commit_sha`, and `created`.
- Sensitive patterns rejected: private keys, AWS keys, bearer tokens, password/secret assignments, and internal IPs; the script tells the author to use `{{ov_privacy:...}}` references instead.
- Body shorter than 20 stripped characters is rejected as an empty memory.

## Behavior
- `ov(args)` runs the CLI with UTF-8 text capture and a 120-second timeout, raising `RuntimeError` on non-zero exit.
- `main()` reads the markdown file as UTF-8, checks frontmatter and body, derives the URI from `decision_id`, then writes through the CLI.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "write_memory_py",
  "source_extraction_id": "c323b00a77354758a572a18b62312105",
  "version": 1,
  "memory_type": "entities"
}
-->