# OpenViking
Memory system based on dsh-memory-plugin and maintained by the user.

## Capabilities
- Implements profile-inject memory injection through dsh-memory-plugin.
- Continuously performs active retrieval optimization.

## Storage and Tools
- Markdown store with about 6677 entries; audit `apply` writes frontmatter for verdict metadata; URI format is `viking://user/default/memories/{entities,preferences,_archive}/...`.
- `ov` CLI v0.5.5 supports `ls -r`/`read`/`write`/`set-tags`/`glob` and `--output json`; Python SDK has no top-level exports, so scripts must use the CLI.
- `ov write --from-file` normalizes spaces to underscores regardless of `--mode`, and `--wait` can hang on embedding. Reliable writeback: `ov write --from-file` (no `--wait`) lands on an underscore copy, then `/api/v1/fs/mv` moves it back to the exact space URI; for `~` or accented URIs use move-out → write a safe leaf → move-back (`fs/mv` works both directions).

## Deployment and Scheduling
- Startup scripts and the watchdog are in `C:\Users\Administrator\.openviking\` (git master, no remote configured so it cannot push; back up `.bak` before changes).
- Since 2026-11-25, two LLM settings use hy4flash-free as primary with hy4flash credits as fallback.
- Daily 08:30 memory audit task `schedule-e31f1263-6af2-4270-9031-b04f4a795ce9` is active with `target=new`; next stated run was 2026-11-26 08:30.

## Audit
- `scripts/memory_audit.py` spot-audit flow: `select` (7-day cooldown) → per-item code-evidence verdicts → `apply` (frontmatter writeback, valid/invalid only) → `stats`; logs at `~/.dsh/cache/memory-audit/audit.jsonl`. All rounds changed only cache (`result.json`/`verify.sh`) and frontmatter, with no memory-body semantic edits, deletions, project/source changes, builds, or git commits.
- Space/underscore URI normalization can create duplicates where the space version is unaudited and the underscore version carries the verdict/note; check and keep one audited file. The handoff claim that server normalization prevents precise space/`~` writeback was wrong: 18:47 CLI apply succeeded on space URIs, and the 2026-11-29 20:04 failure instead came from the REST/MCP path (which normalizes spaces) plus the `ov write --wait` embedding hang.
- Early rounds: 2026-11-25 10-item (`select --n 10`) → 8 valid/2 invalid, cumulative checked 25 (18 valid/7 invalid), coverage 0.4%, temporary `verify.sh`/`result.json` cleaned. 2026-11-26 10-item (eligible 6406 / total 6616) → 7 valid/3 invalid (dict-tag String conversion, zs column width-removal norm, HeadTitle formMode prop), apply verify ok and skipped=0; `nginx_csp_map` reported `post_persist_embedding_err` (Ollama disconnected) but write and readback succeeded.
- 2026-11-26 45-item rounds (total 6642): first round 25 valid/20 invalid, 44 apply successes plus 1 skipped from a normalization false mismatch (frontmatter verdict landed, all 45 took effect), cumulative 588 (459 valid/129 invalid), coverage 8.9%; third round 11:04-11:23 (eligible 6009) 37 valid/8 invalid (one skipped counted as valid), 44 writebacks plus a #14 space-URI skip where the normalized-filename write succeeded but readback mismatched, cumulative 677, coverage 10.2%, remaining 5965; scheduled round 11:34-11:49 41 valid/4 invalid, all 45 applied with verify ok and skipped=0, cumulative 722 (10.9%), remaining 5920; invalid items were `entities/nginx_site/suzhufang_g_site.md` (b9deaaf8: claimed port 8101 and an old sites-enabled copy, but effective `env-sites/suzhufang-g-local.conf` listens on 8165 after the 2026-11-24 port migration and deployment panel generation), `preferences/user/首页双导航区域隔离.md` (57431a38: `keyRegionCode`/`checkRegionCode` only in memory archives, absent from real code including `home/v2/components/RegionTabs.vue`), `entities/技术模式/house_data_id_reseq.md` (2dfb2363: referenced `苏找房WEB/public/assets/js/house_data.js` absent from 苏找房web/G端), and `preferences/user/echarts饼图百分比计算约定.md` (632b3053: `formatPiePercent` only in memory archives; real voting detail js uses `data.percent`/`toFixed`).
- 2026-11-29 20:04 round (chain `OV记忆随机抽查审计-20261129-2004`, 31 items, eligible 31 after cooldown rather than 45): 24 valid/7 invalid; total 6677 (down from 6706 at `select` because earlier probe underscore duplicates were merged via `fs/mv`, no audited memory lost), remaining unchecked 1, coverage 100.0%, cumulative 5659 valid/1017 invalid. Invalid items: coluna esquerda min-height, nomenclatura prop computed, zs-operate-column, phase7b alpha gate, playwright e2e efficiency, vue3 prop proxy deletion, carregamento unittable (evidence in `result.json` notes). 31/31 readback verified (`verify_final.py`: OK 31 / BAD 0), 31 apply events appended to the audit log, no stray underscore/temp copies, all 31 URIs alive, job_list empty. The reminder filename 「OV记忆随机抽查审计…」 differed from the actual 「OV记忆抽查审计…」 (missing 随机); the actual file was treated as authoritative.


<!-- MEMORY_FIELDS
{
  "category": "memory_system",
  "name": "openviking",
  "source_extraction_id": "7d17e598dc594b569983c74507ffffd2",
  "peer_id": "github.com-tyvt-skills",
  "version": 9,
  "memory_type": "entities"
}
-->