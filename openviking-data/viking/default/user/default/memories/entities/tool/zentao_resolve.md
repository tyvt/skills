# 摘要
# zentao-resolve.mjs
The zentao-resolve.mjs script writes ZenTao bug resolutions through database gateway sequences.

## Command Use
- It is located at `D:\repository\skills\zentao-analyzer\zentao-resolve.mjs`; recommended commands are `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> --comment-file <path>` or `node D:\repository\skills\zentao-analyzer\zentao-resolve.mjs <bugId> --comment-b64 <base64>`.
- Positional comment HTML only suits short text; bug6402 showed quotes can break PowerShell single-quoted strings and cause `ParserError`, so comments with quotes, newlines, or HTML must use UTF-8 `--comment-file` or `--comment-b64`; the script escapes quotes and trims trailing newlines.
- The script prints mcp_gateway sequences but does not execute them; every step must pass `connection_name`; manual `INSERT` is forbidden; the old ZenTao database is read-only; verify `resolvedBy`, `resolvedDate`, and `resolution` after writeback.
- It generates bug/resolved with `UPDATE zt_bug` and hardcodes `objectType='bug'`; story writeback needs independent transaction SQL.
- An audit on 2026-11-27T06:08:19+08:00 judged the fixed zt_action plus UPDATE zt_bug sequence valid.

## Attachments And Evidence
- `--attach "23494:png,23178:gif"` appends ZenTao `<img src="{id.ext}" alt="...fileID=id" />` tags, writes comma-separated file IDs in `files`, and updates `zt_file` to attach files to the bug.
- bug/resolved `--attach` can generate a resolved transaction with an uploaded attachment (bug7115 fileID 25133) and reassigns the bug to the reporter; copy each printed step with `connection_name`.
- Frontend UI/page/style/interaction writebacks since 2026-11-19 require agent-browser verification screenshots or GIFs in the ZenTao comment; evidence-free writebacks are forbidden.
- Build GIFs with `python zentao-analyzer/zentao_gif.py <frame_dir> <out.gif> --fps 5`; local ffmpeg is `D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe`.
- Upload with `python zentao-analyzer/zentao_upload.py <png_or_gif_path>`; `POST /api.php/v1/files` uses multipart field `imgFile` (not `file`), `uid`, and a Token header, returns `{id,url}`, and must be called once per file.

## Evidence Sequence
- Show evidence to the user, obtain confirmation, upload and write back to storage, then clean local artifacts; `ERR` must stop the workflow and never be silently skipped.
- zentao-resolve.mjs supports only `zt_bug` / `objectType='bug'` and cannot write back tasks.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "tool",
  "name": "zentao_resolve",
  "source_extraction_id": "606edb3592324417acdd65ab0919ab89",
  "version": 2,
  "memory_type": "entities"
}
-->