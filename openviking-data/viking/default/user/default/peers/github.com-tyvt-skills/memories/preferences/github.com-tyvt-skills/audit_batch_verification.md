
- 用脚本建立分阶段 todo 并选取候选，启动记忆抽检验证。
- 若提醒中已写明审计流程 in the reminder, do not load the doctor skill.
- 引号脆弱时避免内联 shell containing backticks when quoting is fragile; write a helper script file instead.
- 若 `select.json` 已含 the full text fetched from OpenViking by the script, do not reread OpenViking per candidate; use the full text plus code evidence.
- 从过长 `select.json` 提取紧凑 URI/hash/title index from long `select.json` and avoid rereading full candidate text already present in the script output.
- 二轮聚焦 FAIL on FAILs, weak matches, and genuinely ambiguous cases; use a final bounded restricted-repository batch or direct file reads before finalizing verdicts.
- 验证成本升高时, stop expanding checks: cover remaining key items with the last bounded batch, parse all verdicts, then write back and finish.
- 用 valid/invalid 二元自决 self-decision workflow and complete the audit without asking the user for intermediate approvals.
- 在所属业务仓命中精确代码文件或区分符号时标 valid when an exact code file or distinctive symbol is hit in the owning business repository; mark plaintext credentials, core claims only in archived copies, nonexistent referenced files, hallucinations, test junk, privacy violations, or mismatch with current state invalid.
- 对偏好/经验类无代码命中时 memories without a code-file hit, still verify that the claim is specific, attributable, free of privacy violations and test junk, and supported by relevant paths or symbols.
- 用程序从 `select.json` 生成 `result.json` from `select.json` to avoid transcription errors, preserving exact URIs and hashes with verdicts and concise evidence notes.
- 并发批次重写 `select.json` 时 `select.json`, do not use its selection totals for the current round; use the handoff-recorded batch figures and the unchanged `result.json` verdicts.
- 审计简报须汇报 total memory count, eligible/remaining/picked counts, valid/invalid distribution, concrete evidence bases for invalid verdicts, and any source mismatch notes.
- 仅写缓存 JSON 的审计可跳过 build gate that only writes JSON to the cache directory, because no project code is changed.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_batch_verification",
  "source_extraction_id": "6a9025a602a84ab7a6f4257093b28aed",
  "peer_id": "github.com-tyvt-skills",
  "version": 22,
  "memory_type": "preferences"
}
-->