- Only use the new ZenTao instance at http://zentao-biz.zhi.com; all queries and write-backs go through the DBX connection named "新禅道".
- Treat the old ZenTao database as read-only because its ID space overlaps with the new database; never write to it.
- Read zt_action.comment before starting work because backend interface changes are recorded there; relying only on steps can invalidate the whole round.
- Save attachments under D:\禅道附件\<type>\<id>\ outside the project directory using zentao_file.py cache mode, preferring local copies.
- To download attachments, first query zt_file for id and title via DBX, then run zentao_file.py from the repository root with --object-type, --object-id, and --titles (use --sync-object for batches); feed stdout OK/CACHE_HIT absolute paths directly to analyze_image.
- Use mcp__magpie-vision__analyze_image for image descriptions by default, not read_image; never inspect screenshots for column widths, visibility, or single-field checks.
- For browser-reproducible bugs, use agent-browser before writing a fix plan: load agent-browser skills get core first, use a11y snapshots and @eN refs, and record phenomenon, page, component, interface, and evidence path; note site/login/browser/non-reproducible failure reasons without blocking the plan.
- Obtain the site address from deployment config or project .env; do not hardcode ports or key names.
- Obtain real data (table structure or a sample row) before reading business code or inferring field shapes.
- Treat getTrueInfo.fieldName as a backend mapping name rather than a page field name (idNumber→legalPersonIdNumber, phone→contactPhone); when the mapping is unknown, first confirm companyRecordId is returned, then call getCompanyRecordDetail.
- Store temporary files outside the project: Windows uses $env:TEMP\zentao-<id>\, other systems use ${TMPDIR:-/tmp}/zentao-<id>/.
- Locate pages by identifiers in screenshots (numbers, menu names, tabs) using grep or DB queries rather than guessing method names; keep grep scoped to the target module.
- Map page routes from screenshot menu or button text via SYS_MENU.menuFilePath or openviking search, then map to src/views/<path>.
- After code changes, grep the old interface path only in the target module; if grep returns more than 20 hits, keep only the file list.
- Store credentials in credentials.py; do not ask the user, do not use raw Invoke-WebRequest, and do not use vision to read internal URLs.
- For bug write-back, use the zentao-resolve.mjs path with --comment-file or --comment-b64 rather than hand-built INSERT SQL.
- For task write-back, zentao-resolve.mjs cannot be used because it only supports bugs; write back with transactional SQL on the new ZenTao DB or a dedicated script instead.
- When information is insufficient, check parent tasks and zt_storyspec.spec, and use git log --grep for cross-project reuse.
- Treat user-specified landing paths as hard constraints.

<!-- MEMORY_FIELDS
{
  "user": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "topic": "zentao_task_workflow",
  "source_extraction_id": "7fa54b68711e4bc3b61a2d0c4be51952",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "preferences"
}
-->