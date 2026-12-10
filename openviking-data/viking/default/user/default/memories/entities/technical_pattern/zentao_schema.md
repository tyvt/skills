# 禅道 Schema
Zentao schema facts support safe querying and writeback planning.

## Database Behavior
- The 新禅道 DB behaves as MySQL (ERROR 1146), not Dameng; `ALL_TAB_COLUMNS` is unavailable, so use `DESCRIBE <table>`.
- Describe `zt_action` and `zt_bug` before querying because column names differ from expectations; as of 2026-12-10 `zt_bug` has no `priority` column and selecting it raises ERROR 1054.
- In 新禅道 MariaDB/MySQL, inspect columns with `information_schema.COLUMNS`; Dameng table structure queries use `ALL_TAB_COLUMNS` and sample rows use `ROWNUM = 1` (Dameng) or `LIMIT 1`.
- `zt_story` has `title` rather than `name`, and story spec text is in `zt_storyspec`.
- On 2026-12-01 bug7153 reference paths were restricted, but the known DBX flow still queried bug/comments/steps and long steps were read in chunks.

## File Downloads
- Web login redirects any request to the password-change page, so binary downloads use ZenTao REST v1 Token: `POST /api.php/v1/tokens` with `{account,password}` returns a 201 token, then `GET /api.php/v1/files/<fileID>` uses a `Token` header, not the `/download` endpoint; `zt_user.password` stores md5 of the plaintext.

## Object Tables
- `zt_bug` includes `id,title,status,severity,openedBy,openedDate,resolvedBy,resolvedDate,resolution,resolvedBuild,assignedTo,product,project,execution`; it has `resolvedBuild`, not `build`.
- Bug status flow is `active` → `resolved` → `closed`; resolution values are `bydesign, duplicate, external, fixed, notrepro, postponed, willnotfix, productized`.
- `zt_task` has 61 columns; completion uses status `done` (not `finished`), writes `finishedBy`/`finishedDate`, sets `left=0`, and updates `consumed`/`estimate`.
- ZenTao link mappings are `m=bug&f=view&bugID=` → `zt_bug`, `m=task&f=view&id=` → `zt_task`, and `m=story&f=view&storyID=` → `zt_story` plus `zt_storyspec`.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zentao_schema",
  "source_extraction_id": "606edb3592324417acdd65ab0919ab89",
  "version": 1,
  "memory_type": "entities"
}
-->