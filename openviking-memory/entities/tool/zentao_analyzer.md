# zentao-analyzer
A repository skill under `D:\repository\skills\zentao-analyzer` for querying ZenTao and writing bug resolutions through database gateway sequences.

## Writeback
- The recommended bug writeback path is `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> --comment-file <path>` or `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> --comment-b64 <base64>`.
- Positional comment HTML is compatible only for short text; bug6402 showed that quotes can break PowerShell single-quoted strings and cause `ParserError`, so comments with quotes, newlines, or HTML must use `--comment-file` (UTF-8) or `--comment-b64`; the script already escapes quotes and strips trailing file/base64 newlines.
- `zentao-resolve.mjs` prints an `mcp_gateway` sequence but does not execute it; every step must pass `connection_name`. Manual `INSERT` is forbidden, the old ZenTao database is read-only, and writeback must be verified by checking `resolvedBy`, `resolvedDate`, and `resolution`.
- The 2026-11-19 hard gate requires frontend UI/page/style/interaction writebacks to include agent-browser verification screenshots or GIFs in the ZenTao comment; evidence-free writeback is forbidden.
- After uploading files, `zentao-resolve.mjs ... --attach "23494:png,23178:gif"` appends ZenTao `<img src="{id.ext}" alt="...fileID=id" />` markup, writes comma-separated fileIDs in `files`, and updates `zt_file` to attach files to the bug.

## File Workflow
- `python zentao-analyzer/zentao_gif.py <frame_dir> <out.gif> --fps 5` composes screenshots into a GIF; local ffmpeg is `D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe`.
- `python zentao-analyzer/zentao_upload.py <png_or_gif_path>` uploads files and prints `OK <fileID> <ext>` using `POST /api.php/v1/files` with multipart fields `imgFile` (not `file`) and `uid` plus a Token header; it returns `{id,url}` and must be called once per file.
- The evidence order is: show evidence in session, get user confirmation, upload and write back, then clean local artifacts; an upload `ERR` must stop the workflow and must not be silently skipped.

## Task Limits
- `zentao-resolve.mjs` only supports `zt_bug` / `objectType='bug'` and cannot write back tasks.
- Task writeback requires three elements: status `done`, recorded work hours, and assignment back to `openedBy`; a `commented` action cannot replace them.
- Task work-hour details go to `zt_taskestimate(task,date,left,consumed,account,work,order)` with `account` as operator and `work` as work content; relevant `zt_action` actions are `finished`, `recordworkhour`, and `assigned`.

## Schema Notes
- In new ZenTao MariaDB/MySQL, inspect columns with `information_schema.COLUMNS`; Dameng table-structure queries use `ALL_TAB_COLUMNS`, and sample rows use `ROWNUM = 1` (Dameng) or `LIMIT 1`.
- `zt_bug` includes `id,title,status,severity,openedBy,openedDate,resolvedBy,resolvedDate,resolution,resolvedBuild,assignedTo,product,project,execution`; it has `resolvedBuild`, not `build`.
- Bug status flows `active` → `resolved` → `closed`; resolution values are `bydesign, duplicate, external, fixed, notrepro, postponed, willnotfix, productized`.
- `zt_task` has 61 columns; completion uses status `done` (not `finished`), writes `finishedBy`/`finishedDate`, sets `left=0`, and updates `consumed`/`estimate`.


<!-- MEMORY_FIELDS
{
  "category": "tool",
  "name": "zentao_analyzer",
  "source_extraction_id": "d97b31cebc094e0bb864992b1dac335e",
  "version": 1,
  "memory_type": "entities"
}
-->