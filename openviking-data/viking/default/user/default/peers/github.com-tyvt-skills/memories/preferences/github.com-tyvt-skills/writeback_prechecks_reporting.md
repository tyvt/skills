- Confirm that the apply script path is under the project scripts directory and that the working directory is `D:/repository/skills` before writeback.
- Before writeback, run a final privacy and sensitive-information scan over all candidate bodies; remove temporary verification scripts afterward, keep only cache artifacts, place audit intermediates under `~/.dsh/cache/memory-audit/`, and leave no intermediate files in the project directory.
- Use only `valid` or `invalid` in the verdict field, keep notes under 500 characters, and recheck the SHA before writeback; if a memory body changes, update its SHA or readback verification will fail.
- After all writebacks, run stats to obtain accurate coverage figures and use those stats in the brief.
- Before applying verdicts, confirm that `result.json` was regenerated from the correct working directory; if a fallback apply from the wrong directory has started, stop it and rerun from the correct path to avoid writing stale results.
- 回写前检查目标 URI 是否含空格或特殊字符：CLI write 会把 URI 中的空格规范化为下划线并生成下划线副本，原 URI 回读校验失败而跳过（本轮 31 条因此 skipped）；MCP read/edit 同样规范化到下划线对象，无法原地更新带空格的记忆。遇到此类记忆须改用服务端能原地更新的写入方式，或先 forget 已生成的下划线副本再回写，不要重复同形态的失败调用。
- Before a large writeback audit apply, run a dry-run first to see item counts (TODO, APPLY, DONE, FREE_DEFER), then do a 2-item pilot write with read-back verification before applying the full batch.
- Antes de aplicar reparos em memórias, realize um teste de recuperação: reescreva o conteúdo original exato via `/api/v1/content/write` com `mode=replace` e confirme `roundtrip_exact` e que o resumo (abstract) permanece inalterado.
- 对 `memories/entities/bug_root_cause/` 下 ASCII URI 的记忆正文执行 API `post` 回写会返回 HTTP 409 并中断批量（`ov_hop34_round2.py` 即因此中断）；此类需改用磁盘直写或先做冲突消解，`ov_hop34_cand_apply.py` 的 `write_one` 只对 `/sessions/` 或非 ASCII URI 走磁盘写，ASCII 的 bug_root_cause 仍会走 API 失败。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "writeback_prechecks_reporting",
  "source_extraction_id": "defc1554d32d4d529a4abd105c99fc03",
  "peer_id": "github.com-tyvt-skills",
  "version": 30,
  "memory_type": "preferences"
}
-->