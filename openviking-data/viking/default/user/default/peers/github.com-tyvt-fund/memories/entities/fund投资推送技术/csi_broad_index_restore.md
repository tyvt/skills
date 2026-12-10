# CSI 300, CSI 500, and CSI 1000 Index Restoration（记录）
The fund investment push repository restored CSI 300 (000300) and CSI 1000 (000852) from git history and added CSI 500 (000905), then completed full data pulling, buy-point restoration, HTML regeneration, real-device frontend verification, and commit `6e99a96` pushed to tyvt/fund master before chain termination. 【已失效 / Superseded】2026-12-05 这三个指数已在提交 d0b7163 中全部移除并推送至 origin/master（详见 csi_broad_index_removal 记忆）；以下所述「已恢复/当前配置」仅为 2026-12-04 恢复工作的历史记录，不再代表项目当前状态。

## Registration And Architecture
- Historical names `HS300_INDEX`/`ZZ500_INDEX`/`ZZ1000_INDEX` were registered in `config/indices.py`, and the template followed SPX restoration commit `2f7738c`.
- `CN_BROAD_INDICES` → `iter_tracked_csindex_perf_codes` → `iter_all_csindex_perf_codes` automatically drove config, data, signals, reports, and backtest coverage.
- Thresholds came from historical values at `604266c^:config.py:821-876` because the user chose "restore historical values"; six removed old keys (PE/PB buy filter, valuation sell) were skipped and only currently supported keys were mapped.
- Five hardcoded `000688`/`KC50` registration points were extended; Tencent symbols were `000300`→`sh000300`, `000905`→`sh000905`, and `000852`→`sh000852`.
- `signal_param_catalog.py:202` parameter scanning was extended to the three codes; `report.py` needed no change because `module` is a display label with default `cn_broad`; `validate_data_baostock.py` was out of scope.

## Data And Verification
- `sync_data_cache.py` exited 0: 000300 from 2004-12-31 (base date), 000905 from 1990, and 000852 from 2007-07-31 (base date), all through 2026-12-03.
- `index_meta.py` gained base dates; `README.md` and `DATA_SOURCES.md` updated the coverage table.
- `py_compile` passed all files; three-code config and buy-point smoke checks passed; 000300 had current `is_buy=True`.
- `backtest_trade_signals.py` exited 0; `output/backtest/trade_inception_present.html` and `.md` were regenerated; `daily_sync_and_regen.py --dry-run` exited 0.

## Handoff Background And Termination
- Plan `session-9a91072b705d.md` (v4, review 88/100, human confirmed) and hop1 cost ceiling 1.01M triggered P0 handoff with `HANDOFF-CHAIN-fund-restore-csi300-500-1000-hop1-20261204-1053.md`.
- Next hop `schedule-cc066085…` triggered hop2 at 10:54:17; the handoff document's maxHops=10 conflicted with system P0 "no maximum hops", so the system rule was applied and the document was stale.
- Section 4 unfinished items were all cleared, the chain terminated, and no next hop was scheduled.

## Frontend Verification And Closeout
- agent-browser opened the HTML: the dropdown contained 中证500(000905)/沪深300(000300)/中证1000(000852), and switching each index showed normal buy/sell rendering.
- Three-index statistics: 000300 buys 449/sell 1/+28.1%, 000905 buys 382/sell 1/+45.0%, and 000852 buys 238/+20.7%.
- Screenshot `C:/Users/Administrator/AppData/Local/Temp/fund-csi300-verify-20261204-105743.png` passed magpie self-check; the user confirmed verification through ask_user_question and chose commit/push.
- `output/` and `cache/` were gitignored because HTML/cache are generated artifacts; `.plan/`, `.task-state/`, and root `_review.json` were cleaned, leaving 12 target files.
- Commit `6e99a96` (12 files, 69+/6-) was pushed to tyvt/fund master; the worktree was clean, the temporary screenshot was deleted, the browser job was killed, and no task remained.

<!-- MEMORY_FIELDS
{
  "category": "fund投资推送技术",
  "name": "csi_broad_index_restore",
  "source_extraction_id": "2e495099860246e1b5a89998d19ac0d0",
  "peer_id": "github.com-tyvt-fund",
  "version": 4,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "fund投资推送技术",
  "name": "csi_broad_index_restore",
  "source_extraction_id": "2e495099860246e1b5a89998d19ac0d0",
  "peer_id": "github.com-tyvt-fund",
  "version": 4,
  "memory_type": "entities"
}
-->