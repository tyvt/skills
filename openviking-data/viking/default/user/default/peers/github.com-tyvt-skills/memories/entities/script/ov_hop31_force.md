# ov hop31 force.py（实体记录）
A Python utility that force-writes OpenViking candidate bodies and translated CJK titles through API or disk paths.

## Description
- The source script is stored at `C:\Users\Administrator\AppData\Local\Temp\ov_hop31_force.py`.
- It loads `titles_todo.json` and `bodies_todo.json` from its output directory and processes both lists.
- API writes POST JSON to `/api/v1/content/write` with `mode="replace"`, `wait=False`, and a 90-second timeout.
- API bodies strip frontmatter with `MF.sub`, remove trailing whitespace, and end with one newline.

## Disk And Title Handling
- URIs containing `/sessions/` or any non-ASCII URI are written directly to disk under the live store.
- `read_disk` and `write_disk` resolve relative URIs under `ROOT` with UTF-8 encoding; `write_disk` uses `newline=""`.
- Title rewriting replaces an existing `# ` first line or prepends a new `# ` line, then preserves frontmatter if needed.
- Titles without CJK characters after rewriting are skipped.

## Reporting
- Body writes use `patch_body`, count successes and failures, print failing URI tails, and sleep 0.15 seconds between writes.
- Title writes sleep 0.12 seconds between successes and print a final `FORCE ok ... fail ...` summary.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script",
  "name": "ov_hop31_force",
  "source_extraction_id": "c2a57225d1e5489fad377001c59ca34e",
  "version": 1,
  "memory_type": "entities"
}
-->