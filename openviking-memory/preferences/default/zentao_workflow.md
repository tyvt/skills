- Only use the new ZenTao instance at http://zentao-biz.zhi.com; perform queries and write-backs through the DBX connection named "新禅道".
- Treat the old ZenTao database as read-only because its ID space overlaps with the new database; never write to it.
- Read `zt_action.comment` before starting work because backend interface changes are recorded there; relying only on `steps` can invalidate the whole round.
- Save attachments using `zentao_file.py` cache mode under `D:\禅道附件\<类型>\<id>\` outside the project directory, and prefer local copies.
- Use `mcp__magpie-vision__analyze_image` for image descriptions by default, not `read_image`; do not inspect screenshots for column widths, visibility, or single-field checks.
- For browser-reproducible bugs, reproduce them with `agent-browser` before writing a fix plan; obtain the site address from deployment config or project `.env` and do not hardcode ports or key names.
- Obtain real data (table structure or a sample row) before reading business code or inferring field shapes.
- Treat `getTrueInfo.fieldName` as a backend mapping name rather than the page field name, including `idNumber→legalPersonIdNumber` and `phone→contactPhone`; when the mapping is unknown, first confirm `companyRecordId` is returned, then call `getCompanyRecordDetail`.
- Store temporary files outside the project: Windows uses `$env:TEMP\zentao-<id>\`; other systems use `${TMPDIR:-/tmp}/zentao-<id>/`.
- Locate pages by identifiers in screenshots such as numbers, menu names, and tabs using grep or DB queries, not by guessing method names; keep grep scoped to the target module.
- Map page routes from screenshot menu or button text by checking `SYS_MENU.menuFilePath` or `openviking search`, then map to `src/views/<path>`.
- After code changes, grep the old interface path only in the target module; if grep returns more than 20 hits, keep only the file list and do not feed full text back.
- Store account credentials in `credentials.py`; do not ask the user, do not use raw `Invoke-WebRequest`, and do not use vision to read internal URLs.
- To download attachments, first query `zt_file` for `id`/`title` via DBX, then run `zentao_file.py` from the repository root with `--object-type`, `--object-id`, and `--titles`; use `--sync-object id1,id2` for batch downloads; feed stdout `OK/CACHE_HIT` absolute paths directly to `analyze_image`.
- For `agent-browser` reproduction, first load `agent-browser skills get core`, use a11y snapshots and `@eN` refs to lock the page, record at least phenomenon, page, component, interface, and evidence path, and note site, login, browser, or non-reproducible failure reasons without blocking the plan; this read-only reproduction does not replace post-fix write-back or frontend validation gates.
- When information is insufficient, check parent tasks (`parent`) and `zt_storyspec.spec`; use `git log --grep` for cross-project reuse.
- Treat user-specified landing paths as hard constraints.
- For bug reproduction that needs an address, account, or password, query the deployment panel first with `query_env.py <project> <env>` or the board `/api/state`, and take `frontend_url`, `backend_gateway`, and login information from it rather than guessing.

<!-- MEMORY_FIELDS
{
  "user": "default",
  "topic": "zentao_workflow",
  "source_extraction_id": "606edb3592324417acdd65ab0919ab89",
  "version": 4,
  "memory_type": "preferences"
}
-->