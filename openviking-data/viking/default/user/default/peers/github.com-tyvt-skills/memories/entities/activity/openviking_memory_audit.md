# OpenViking Memory Audit
A recurring read-only OpenViking memory audit run by github.com-tyvt-skills with 45-item samples and a 7-day cooldown.

## Scope and Workflow
- Uses select.json, result.json, and apply; evidence comes from local repositories, source files, functions, constants, and APIs.
- Audits leave memory body semantics unchanged, delete no memories, ask no questions, commit no git changes, modify no project code, and run no build or tests.
- Intermediate files stay under C:/Users/Administrator/.dsh/cache/memory-audit/ (~/.dsh/cache/memory-audit/); temporary helper scripts are cleaned up.
- The 2026-11-28T08:21:15+08:00 audit confirmed the repository, dsh/, session-handoff skills, and project description.
- 构建基线说明按规则写「未执行+原因」：未执行 npm build 时注明原因是记忆审计、不修改项目代码、不涉及编译。

## Verification Handling
- Judgment fields use only valid or invalid; unverifiable claims are invalid, and VALID verdicts are confirmed through concrete source files, functions, constants, and APIs.
- Space-named URIs may be normalized to underscores by OpenViking, causing skipped readbacks; treat required normalization readback misses as skips, not failures. 2026-11-28 的 #38 `submitApi 的生成.md` 被规范化为 `submitApi_的生成.md` 导致回读失配而 skipped，并因规范化新增文件使记忆总数由 6721 增至 6722。
- When apply is blocked by a service failure such as OllamaException, kill the job, restore the service, and rerun apply only without reselecting or overwriting result.json.
- If redirected stdout mangles UTF-8 output, regenerate the report as proper UTF-8 before reading it.

## Handoff Rules
- At about 1.01M cost, write a 9-section handoff document under D:/plan/skills/, schedule the next hop as target=new_once, and stop.
- The next hop resumes from the handoff without re-verifying evidence and writes result.json, applies verdicts, checks skips, and delivers the brief.
- Handoff chains record chain_id, hop, maxHops, unfinished items, complete result arrays, and no-redo sections.

## 审计结果（2026-11-28）
- 抽查 45 条：VALID 39 / INVALID 6（#4、#13、#18、#24、#38、#44），均基于实机代码核对并排除记忆归档文本。
- apply 写入 44 条并回读校验通过，1 条 skipped（#38 文件名空格规范化导致回读失配）。
- stats：总记忆 6722、已抽查 5238（77.9%）、剩余 1484；累计 valid 4427 / invalid 811。

## 审计结果（2026-11-29）
- Brief dated 2026-11-29 covered session 2026-11-28 16:04-16:24; 45 candidates selected, all never_checked with a 7-day cooldown.
- Stats: total memories 6723 (6722 at select time), remaining unchecked 1396, coverage 79.2%.
- Verdict distribution: valid 42 / invalid 3; writeback applied 43 (valid 40 + invalid 3), skipped 2.
- Skipped valid entries: `tab 内 detail-template 去边框致网格.md` and `contractRequest 请求体格式.md`; OpenViking normalized URI spaces to underscores, so readback of the original URI returned null (write_failed_or_unverified); not written this round, retryable after cooldown.
- INVALID `threedata_companynames.md`: no `threeData[idx]?.companyNames` optional-chain implementation repo-wide outside archives; source only from a bugfix session package, no code evidence.
- INVALID `register_type_fallback.md`: unresolved 2026-11-14 investigation status ("待确认再决定是否静态回退"); current `companyTypeOptions` loads dynamically with no static fallback conclusion, so not a verified fact.
- INVALID `home_todo_limit.md`: no `HOME_TODO_LIST_LIMIT`/`displayTodos` hits repo-wide; `index-new.vue` (107 lines) only passes todos through, and actual index.vue sets both todos and announcement pageSize to 5, not independent constants with 5/3.
- Valid verdicts were backed by concrete code evidence including region_tree_passthrough, resolve_server_asset_url, formjs_id_required, vote_theme_mapping_bug, tabbar_static_import, tmap_instance_data_reactive, face_verify_webview_ready, login_pages_fix, bug6369, bug6435/bug7008, building_api_field_map, contractRequest, register_attachment_upload, suzhou_dao_login, plus preference-style rules such as 沙箱提权请求, 编辑页按钮收敛偏好, 微信小程序写法.
- Build gate fired on a temporary helper file but was a false positive (memory audit only, no project source changes; cache JSON + OpenViking frontmatter only); npm build not executed.
- Scope: no memory body semantics changed, no memories deleted, no git commit, intermediate files only under ~/.dsh/cache/memory-audit/.

<!-- MEMORY_FIELDS
{
  "category": "activity",
  "name": "openviking_memory_audit",
  "source_extraction_id": "9c03d5f26f7f4cbb866c0e24815f20bf",
  "peer_id": "github.com-tyvt-skills",
  "version": 7,
  "memory_type": "entities"
}
-->