# Summary
On 2026-12-07, the approved cleanup deleted confirmed factor research and VectorBT files across six clusters; the final staged summary showed 91 files changed and 16,935 deletions.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: Backup done. Now deleting all six clusters.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
=== git rm batch1 ok ===
=== git rm batch2 ok ===
=== untracked removed ===
=== remaining scripts/ ===
__pycache__
archive_output.bat
sync_parquet.bat
=== status count ===
95

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Deletions complete (95 staged changes). Now running verification: pytest, panel-chain import smoke, and break-even mode check.
...
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
=== status ===
 D .cursor/rules/backtest-after-threshold-change.mdc
 D .cursor/rules/no-test-push.mdc
 D .cursor/rules/tdai-memory.mdc
 M DATA_SOURCES.md
D  alphapurify_bridge/__init__.py
D  alphapurify_bridge/adapters/__init__.py
D  alphapurify_bridge/adapters/cache.py
D  alphapurify_bridge/adapters/snapshot_adapter.py
D  alphapurify_bridge/config.py
D  alphapurify_bridge/diagnostics/__init__.py
D  alphapurify_bridge/diagnostics/metrics.py
D  alphapurify_bridge/diagnostics/official.py
D  alphapurify_bridge/diagnostics/runner.py
D  alphapurify_bridge/filters/__init__.py
D  alphapurify_bridge/filters/threshold.py
D  alphapurify_bridge/io.py
D  alphapurify_bridge/reporting/__init__.py
D  alphapurify_bridge/reporting/reporter.py
D  alphapurify_bridge/utils/__init__.py
D  alphapurify_bridge/utils/neutralization.py
D  alphapurify_bridge/utils/profiler.py
 M backtest_html.py
D  config/alphapurify/__init__.py
D  config/alphapurify/diagnosis_config.yaml
D  config/alphapurify/factor_registry.yaml
D  config/vectorbt/__init__.py
D  config/vectorbt/backtest_config.yaml
D  config/vectorbt/baseline_config.yaml
D  config/vectorbt/scan_params.yaml
D  docs/duckdb.md
D  docs/stockdb_vs_rqalpha.md
D  duckdb_market.py
D  factor_loader.py
D  factor_snapshot_loader.py
D  notebooks/01_Data_Exploration.ipynb
D  notebooks/04_Factor_Combination.ipynb
D  notebooks/06_Factor_Diagnosis.ipynb
D  notebooks/templates/backtest_template.ipynb
D  notify.py
D  perf_after_optimization.json
D  perf_baseline.json
D  requirements-vectorbt.txt
D  scripts/audit_period_metrics.py
D  scripts/backtest_excluding_year.py
D  scripts/backtest_volatility_quantiles.py
D  scripts/backtest_with_deployment.py
D  scripts/baseline_validation.py
D  scripts/compare_ablation_results.py
D  scripts/compare_perf_baselines.py
D  scripts/compute_decay_rate.py
D  scripts/compute_factor_t_stats.py
D  scripts/compute_holding_matrix.py
D  scripts/data_crosscheck.py
D  scripts/export_to_parquet.py
D  scripts/factor_builder.py
D  scripts/factor_builder_extended.py
D  scripts/factor_inspector.py
D  scripts/factor_loader.py
D  scripts/factor_orthogonality.py
D  scripts/factor_quantile_diagnosis.py
D  scripts/factor_snapshot_builder.py
D  scripts/factor_snapshot_inspector.py
D  scripts/factor_snapshot_loader.py
D  scripts/incremental_capital_test.py
D  scripts/rqalpha_paths.py
D  scripts/rqalpha_symbols.py
D  scripts/run_factor_diagnosis.py
D  scripts/scan_fusion_weights_extended.py
D  scripts/update_orthogonality_report.py
D  scripts/validate_data_baostock.py
D  scripts/verify_duckdb.py
D  scripts/verify_factor_diagnosis.py
D  scripts/verify_snapshots.py
D  scripts/walk_forward_validation.py
D  signal_backtest_overlay.py
D  signal_param_catalog.py
D  tests/test_alphapurify_bridge.py
D  tests/test_factor_quantile_diagnosis.py
D  tests/test_shared_strategy_adjacent_helpers.py
D  tests/test_vectorbt_workbench.py
D  tests/test_volatility_quantile_backtest.py
D  tests/test_walk_forward.py
D  vbt/__init__.py
D  vbt/adapters/__init__.py
D  vbt/adapters/data_loader.py
D  vbt/adapters/price_loader.py
D  vbt/config.py
D  vbt/engine/__init__.py
D  vbt/engine/engine.py
D  vbt/engine/parameter_scan.py
D  vbt/engine/performance.py
D  vbt/engine/reporter.py
D  vbt/strategies/__init__.py
D  vbt/strategies/base.py
D  vbt/strategies/capital_deployment.py
D  vbt/strategies/signal_generators.py
=== staged summary ===
 vbt/strategies/__init__.py                      |    3 -
 vbt/strategies/base.py                          |   27 -
 vbt/strategies/capital_deployment.py            |   99 ---
 vbt/strategies/signal_generators.py             |  563 ------------
 91 files changed, 16935 deletions(-)
=== unstaged ===
 .cursor/rules/backtest-after-threshold-change.mdc | 36 -----------
 .cursor/rules/no-test-push.mdc                    | 31 ---------
 .cursor/rules/tdai-memory.mdc                     | 76 -----------------------
 DATA_SOURCES.md                                   |  2 +-
 backtest_html.py                                  |  5 +-
 5 files changed, 4 insertions(+), 146 deletions(-)

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "confirmed_files_deleted",
  "goal": "Delete confirmed files",
  "summary": "On 2026-12-07, the approved cleanup deleted confirmed factor research and VectorBT files across six clusters; the final staged summary showed 91 files changed and 16,935 deletions.",
  "ranges": "10-13,61-95",
  "source_extraction_id": "188d84ffbd5a4e54ab4b19ac6841841a",
  "version": 1,
  "memory_type": "events"
}
-->