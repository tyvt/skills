# ov apply titles.py（实体记录）
A Python utility that batch-rewrites OpenViking titles concurrently and records JSONL status for resumption.

## Description
- The source script is stored at `C:\Users\Administrator\AppData\Local\Temp\ov_apply_titles.py`.
- It reads `titles_todo.json` from its output directory and applies translated CJK first-line titles.
- `post` writes full content through `/api/v1/content/write` with `mode="replace"` and checks that the response status is `ok` with no error.
- If the rewritten first line still lacks CJK characters, `work` returns `still_no_cjk` and does not write.

## Rewrite Logic
- A first line starting with `# ` is replaced with the translated title; otherwise a new `# ` title line and blank line are prepended.
- Exceptions are reported as error text truncated to 80 characters.

## Resume And Reporting
- Successfully processed URIs are loaded from the status file and skipped.
- The script uses `ThreadPoolExecutor(max_workers=6)` and logs JSONL records with `uri`, `ok`, and `msg`.
- It prints a final `RESULT ok ... fail ...` summary.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script",
  "name": "ov_apply_titles",
  "source_extraction_id": "c2a57225d1e5489fad377001c59ca34e",
  "version": 1,
  "memory_type": "entities"
}
-->