# zentao-analyzer（实体记录）


# zentao-analyzer
The zentao-analyzer skill supports ZenTao defect root-cause analysis, evidence collection, and disciplined task/bug writeback.

## Investigation Rules
- Follow symptom → real data → code; since 2026-11-11, querying real data (table structure or a fixed sample row, such as ALL_TAB_COLUMNS plus one sample SQL from references/dbx.md) is blocking before reading business code whenever fields, enums, or API returns are uncertain.
- Main skill text is read-only; load detail files only when entering a subscenario, and do not reread the full body when token-guard truncates it.
- Start by querying new ZenTao `http://zentao-biz.zhi.com` through DBX connection `新禅道`; the old ZenTao database is write-forbidden because ID spaces overlap.
- Query bug/task/comments/steps from the new DB and read `zt_action.comment` first because backend API changes are recorded there; if there is no comment, read `zt_bug.steps` in chunks and inspect attachments; web login, if needed, uses the known DBX flow, not restricted paths.
- Since 2026-11-24, browser-reproducible codeerror UI bugs require agent-browser reproduction before writing the fix plan; codeimprovement bugs do not require it and may use attachment screenshots.

## Reproduction And Evidence
- For browser reproduction, first inspect deployment config then project `.env` address (do not hardcode ports/keys), load `agent-browser skills get core`, follow ZenTao steps, and use a11y snapshots or `@eN` refs to lock page, component, and API.
- Record reproduction conclusions in the fix plan's "current state and evidence" with five fields: symptom / page / component / API / evidence path; store evidence in `$env:TEMP/zentao-<id>/` (or `${TMPDIR:-/tmp}/zentao-<id>/`), not in the project, and delete it per AGENTS.md "process artifacts zeroed".
- Site unreachable, login failure, browser unavailable, or non-browser-reproducible cases are noted and do not block the plan; this reproduction does not replace post-fix writeback gates or frontend validation gates.
- Extract page identifiers from screenshots first (for example `BASQ202611110001`, menu names, tab names), grep that identifier directly, and do not route through API names first (CASES.md bug6401); map menu/button text to routes with `SYS_MENU.menuFilePath` or `openviking search "<menu name>"` → `src/views/<path>`, never by guessing method names.
- After edits, grep old API paths only in the target module, never across all `src`; if there are more than 20 hits, keep only the file list.

## Data And Attachments
- Attachments are cached under `D:/禅道附件/<type>/<id>/`; query `zt_file` for `id,title`, then from the repository root run `python zentao-analyzer/zentao_file.py --object-type <bug|task|story|requirement> --object-id <id> --titles "id:title,..." <fileID...>`, using `--sync-object id1,id2` for batches; feed `OK/CACHE_HIT <absolute path>` to `analyze_image` to avoid HTTP.
- Use `mcp__magpie-vision__analyze_image` text descriptions, not `read_image`; do not use screenshots for column widths, visibility, or single-field details.
- `getTrueInfo.fieldName` is a backend mapping name (`idNumber→legalPersonIdNumber`, `phone→contactPhone`); when mapping is unknown, confirm `companyRecordId` is actually in the detail response (grep/print) before calling `getCompanyRecordDetail(companyRecordId)`, otherwise the fix is a no-op.
- If information is insufficient, query parent tasks (`parent`) and `zt_storyspec.spec`; use `git log --grep` for cross-project history; credentials live in `credentials.py` and must not be requested from the user, used via bare `Invoke-WebRequest`, or read with vision from internal URLs.
- Describe `zt_action`/`zt_bug` before querying because column names differ from expectations; on 2026-12-01 bug7153 reference paths were restricted, but the known DBX flow still queried bug/comments/steps and long steps were read in chunks; as of 2026-12-10 `zt_bug` has no `priority` column and selecting it raises ERROR 1054.
- The `新禅道` DB behaves as MySQL (ERROR 1146), not Dameng: `ALL_TAB_COLUMNS` is unavailable, so use `DESCRIBE <table>` instead. `zt_story` has `title` not `name`, and story spec text is in `zt_storyspec`.
- Web login redirects any request to the password-change page, so binary downloads must use ZenTao REST v1 Token: POST `/api.php/v1/tokens` with `{account,password}` returns a 201 token, then GET `/api.php/v1/files/<fileID>` with a `Token` header (not the `/download` endpoint); `zt_user.password` stores md5 of the plaintext.

## Workflow And Writeback
- User-specified landing locations are hard constraints; temporary files go outside the project; the 2026-11-26 full task flow is plan file, todo check gate, plan-review score, user confirmation (`approved_sha256`), implementation, build, timestamped screenshot-based frontend validation, and ZenTao writeback.
- Since 2026-11-27, reactivating a resolved bug requires reading new comments to understand why the old fix failed, then checking target-file git history for the reintroducing commit and reusing existing recovery mechanisms such as `syncSelectedHouseHighlight`; since 2026-11-24, line-numbered script edits to large files caused syntax errors, so exact string replacement with assertions is safer, use 20-space indentation rather than 21, and block insertion must consume anchor lines to avoid loops.
- Task writeback must complete the task, fill work hours, and assign to the creator; a `commented` action alone is insufficient, and `zentao-resolve.mjs` only supports bugs so task writeback must use independent transaction SQL (Appendix A) or a dedicated script requiring plan_review and human confirmation.
- For tasks, set `zt_task.status='done'` (real enum `wait/doing/done/closed/cancel/pause`; not `finished`), write `finishedBy`/`finishedDate`, set `left=0` and consumed hours, write `zt_taskestimate(task,date,left,consumed,account,work,order)` with action `recordworkhour`, and explicitly set `assignedTo=openedBy` with `assignedDate`; use `zt_action` objectType `task` actions `finished`, `recordworkhour`, and `assigned`, then SELECT-verify `status/consumed/left/assignedTo` before commit.
- ZenTao link mappings are `m=bug&f=view&bugID=` → `zt_bug`, `m=task&f=view&id=` → `zt_task`, and `m=story&f=view&storyID=` → `zt_story` + `zt_storyspec`; bugs use `resolvedBuild` (not `build`), `INSERT zt_action` strictly uses 14 columns with `files` NULL (bug6369/bug6401 column-count failures), mcp_gateway prevalidates INSERT column/value counts and common omissions (`files` NULL, `extra` resolution, backticked `read`, vision `'rnd'`, seq 614), and path-restricted grep failures mean links/reparse points/special objects were not traversed so the real target path must be inspected with `realpath` without bypassing no-follow protection.

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "zentao_analyzer",
  "source_extraction_id": "606edb3592324417acdd65ab0919ab89",
  "version": 24,
  "memory_type": "entities"
}
-->