# Summary
Round 8 on 2026-11-28 from 13:04-13:22 and 13:22-13:34 sampled 45; total 6712, eligible 2410, valid 36, invalid 9. The continuation used apply only, with no select or re-verification and no result.json overwrite; apply finished with 44 applied (35 valid, 9 invalid, write_resp ok) and 1 skip (zone_dropdown_api_align.md, body_changed_since_select, expected 49f8ae84..., actual 0d1e0659..., treated as expected skip). Authoritative stats were total 6712, checked 4371 (3704 valid, 667 invalid), unchecked 2341, coverage 65.1%; the handoff estimate 2365 was superseded. Step 4 brief delivered all 45 verdict notes; job_list was clean and files stayed in cache; no hop2 was needed. Invalid: #1 main.js 弹窗, #5 待办刷新, #12 svg_css_fallback, #13 account_type_route, #20 news_tab_fix, #21 zs_select_recursion, #30 nginx_ui, #31 place_dmsp_iframe_migration, #32 vue3_script_setup_macro.
# 2026-11-28 (Saturday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: I'll set up the task stages first, then execute the audit strictly per the steps.
**assistant [peer=github.com-tyvt-skills]**: The select ran: picked=45. Let me read the full select.json rather than the truncated stdout.
**assistant [peer=github.com-tyvt-skills]**: The middle of the file was truncated. Let me dump a compact candidate list via a narrow Python read, then batch-read the URIs from OpenViking.
**assistant [peer=github.com-tyvt-skills]**: Console encoding garbles Chinese; I'll read the JSON directly in bounded chunks instead.
**assistant [peer=github.com-tyvt-skills]**: This is a memory-audit task — let me load the relevant skill and continue reading the candidate file in smaller chunks.
**assistant [peer=github.com-tyvt-skills]**: The skill is about connection troubleshooting, not audit — the audit steps in the reminder are authoritative. Let me check what code repos exist locally and read the remaining candidate content.
**assistant [peer=github.com-tyvt-skills]**: I need the full candidate facts. Let me read the remaining ranges in smaller chunks to avoid output truncation.
**assistant [peer=github.com-tyvt-skills]**: Let me read the final chunk to capture the remaining candidates.
**assistant [peer=github.com-tyvt-skills]**: I need the two remaining gaps (lines 194–209 and 250–279) to see all 45 candidates.
**assistant [peer=github.com-tyvt-skills]**: I have most candidates; let me get the definitive ordered list (escaped to avoid console garbling) and check which referenced repos actually exist.
**assistant [peer=github.com-tyvt-skills]**: I have all 45 candidates. Now I'll gather real code evidence efficiently with one scoped verification script (temp cache only), then judge each.
**assistant [peer=github.com-tyvt-skills]**: The build-gate doesn't apply here (no project-code changes — only a temp audit helper). Let me run the evidence probe.
**assistant [peer=github.com-tyvt-skills]**: The probe falsely counted memory-dump files under `skills/memory-migration-archive` as code evidence. I must exclude those generated/archive files and re-run, capturing full output to a file.
**assistant [peer=github.com-tyvt-skills]**: Console encoding corrupts the file. Let me make the script write ASCII-escaped output directly.
**assistant [peer=github.com-tyvt-skills]**: Let me extract just the verdict lines and examine the questionable items closely.
**assistant [peer=github.com-tyvt-skills]**: Several matches are weak (docs/e2e/generic). Let me read the detailed evidence for questionable items.
**assistant [peer=github.com-tyvt-skills]**: Key weak items need direct file checks. Let me batch-verify the specific claims.
**assistant [peer=github.com-tyvt-skills]**: Let me run a focused second probe on remaining ambiguities (items 2, 24, 28, 29, 30, 37, 39, 43, 44).
**assistant [peer=github.com-tyvt-skills]**: Fix a script typo and rerun.
**assistant [peer=github.com-tyvt-skills]**: Now targeted content checks for the remaining ambiguous items.
**assistant [peer=github.com-tyvt-skills]**: Final focused check on the last ambiguous items before writing verdicts.
**assistant [peer=github.com-tyvt-skills]**: Evidence gathering is complete. I'll write the verdict file now.
**assistant [peer=github.com-tyvt-skills]**: The apply is running in background; let me collect its result.
**assistant [peer=github.com-tyvt-skills]**: Apply done: 44 applied, 1 skipped (URI normalization mismatch on the `zs-operate-column` item). Let me confirm the exact applied/skipped counts and verdict distribution before reporting.
**assistant [peer=github.com-tyvt-skills]**: Let me verify the skipped item's actual frontmatter state so the report is accurate.
**assistant [peer=github.com-tyvt-skills]**: Let me get the exact applied count from the spill output for an accurate report.
**assistant [peer=github.com-tyvt-skills]**: ## OpenViking 记忆抽查审计简报

**总量**：总记忆 6721 条；符合条件（可抽查）1572 条；本轮抽查 45 条；**剩余未抽查 1527 条**。
**判定分布**：valid 39 / invalid 6。
**回写**：apply 成功回写 44 条（39 valid + 5 invalid，均 `verify=ok`、`write_resp=ok`）；skipped 1 条——`使用 zs-operate-column 的操作列.md`（`write_failed_or_unverified`，OpenViking 将 URI 中空格归一化为下划线导致回读失配）。未改正文、未删记忆、未提交 git。

**逐条依据（valid，39）**...

<!-- MEMORY_FIELDS
{
  "event_name": "eighth_audit_round",
  "goal": "Record eighth audit outcome",
  "summary": "Round 8 on 2026-11-28 from 13:04-13:22 and 13:22-13:34 sampled 45; total 6712, eligible 2410, valid 36, invalid 9. The continuation used apply only, with no select or re-verification and no result.json overwrite; apply finished with 44 applied (35 valid, 9 invalid, write_resp ok) and 1 skip (zone_dropdown_api_align.md, body_changed_since_select, expected 49f8ae84..., actual 0d1e0659..., treated as expected skip). Authoritative stats were total 6712, checked 4371 (3704 valid, 667 invalid), unchecked 2341, coverage 65.1%; the handoff estimate 2365 was superseded. Step 4 brief delivered all 45 verdict notes; job_list was clean and files stayed in cache; no hop2 was needed. Invalid: #1 main.js 弹窗, #5 待办刷新, #12 svg_css_fallback, #13 account_type_route, #20 news_tab_fix, #21 zs_select_recursion, #30 nginx_ui, #31 place_dmsp_iframe_migration, #32 vue3_script_setup_macro.",
  "ranges": "0-84",
  "source_extraction_id": "dd03ab31f726405ea75a966e7d407bb0",
  "version": 1,
  "memory_type": "events"
}
-->