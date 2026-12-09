# Summary
Em 2026-12-09, após o usuário pedir a remoção do indicador para todos os índices, o assistente confirmou que `simulateTradeStats`/`buildStatsText` são compartilhados por todos os índices, mas descobriu que `output/backtest/trade_inception_present.html` foi regenerado às 2026-12-09 11:07:06 (13353424 bytes), restaurando o código `fwdGap6m/fwdValidCount` removido em L906/L1011/L1073; suspeitou-se de um gerador ou tarefa agendada não identificada e a investigação continuava.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: 所有指数都要移除这个
...
**assistant [peer=github.com-tyvt-fund]**: 页面级共享已确认：`simulateTradeStats(filtered)` / `buildStatsText(stats)` 对所有指数走同一套代码（[L861](output/backtest/trade_inception_present.html#L861)、[L1063](output/backtest/trade_inception_present.html#L1063)、[L1232](output/backtest/trade_inception_present.html#L1232)），删一次即全指数生效。但 grep 仍命中该 HTML，需查具体残留。
...
**assistant [peer=github.com-tyvt-fund]**: 关键发现：文件被重新生成了——我上轮删掉的 3 处又回到了 L906/L1011/L1073（行号与原始一致）。说明有个生成脚本/定时任务在覆盖这个 HTML。查清再动手，否则改了还会被还原。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
---MTIME---
2026-12-09 11:07:06.338043500 +0800 13353424 D:/repository/fund/output/backtest/trade_inception_present.html
---SCRIPTS ALL---
total 149
drwxrwxrwx 1 Administrators None 40960 Dec  8 11:53 .
drwxrwxrwx 1 Administrators None 40960 Dec  9 11:05 ..
drwxrwxrwx 1 Administrators None  4096 Dec  8 11:53 __pycache__
-rwxrwxrwx 1 Administrators None  7130 Dec  7 17:05 ablation_b_gate.py
-rwxrwxrwx 1 Administrators None 15840 Dec  7 17:54 ablation_cyb_dual.py
-rwxrwxrwx 1 Administrators None 13536 Dec  7 19:10 ablation_cyb_monthly_take_profit.py
-rwxrwxrwx 1 Administrators None  7796 Dec  7 18:06 ablation_cyb_sell_sensitivity.py
-rwxrwxrwx 1 Administrators None   813 Nov 17 08:39 archive_output.bat
-rwxrwxrwx 1 Administrators None 17761 Dec  8 11:53 sensitivity_cyb_dual.py
-rwxrwxrwx 1 Administrators None   486 Nov 17 08:39 sync_parquet.bat
---NOW---
2026-12-09 11:12:36

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "regeneracao_html_reverte_edicao",
  "goal": "identificar reversão da edição",
  "summary": "Em 2026-12-09, após o usuário pedir a remoção do indicador para todos os índices, o assistente confirmou que `simulateTradeStats`/`buildStatsText` são compartilhados por todos os índices, mas descobriu que `output/backtest/trade_inception_present.html` foi regenerado às 2026-12-09 11:07:06 (13353424 bytes), restaurando o código `fwdGap6m/fwdValidCount` removido em L906/L1011/L1073; suspeitou-se de um gerador ou tarefa agendada não identificada e a investigação continuava.",
  "ranges": "75,97,104-110",
  "source_extraction_id": "3f50569723384a96abcad269dfa33504",
  "version": 1,
  "memory_type": "events"
}
-->