# Summary
On 2026-12-07, HEAD moved from c14686b to 7688e99 because a concurrent session committed BootCDN ECharts and inline advice_engine.js changes; DATA_SOURCES.md and backtest_html.py were clean in HEAD afterward.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
=== DATA_SOURCES.md diff ===
diff --git a/DATA_SOURCES.md b/DATA_SOURCES.md
index 953e11b..6d376c0 100644
--- a/DATA_SOURCES.md
+++ b/DATA_SOURCES.md
@@ -176,7 +176,7 @@ StockDB 本身从市场源采集数据；本项目将其作为 **A 股全市场

 | 资源 | 地址 | 用途 |
 |------|------|------|
-| ECharts 5 | `https://cdn.jsdelivr.net/npm/echarts@5/dist/echarts.min.js` | `backtest_html.py`、`backtest_report.py` 内嵌图表 |
+| ECharts 5 | `https://cdn.bootcdn.net/ajax/libs/echarts/5.6.0/echarts.min.js` | `backtest_html.py`、`backtest_report.py` 内嵌图表 |

 ---

=== backtest_html.py diff ===
diff --git a/backtest_html.py b/backtest_html.py
index 2d64265..12221f1 100644
--- a/backtest_html.py
+++ b/backtest_html.py
@@ -402,6 +402,7 @@ def render_backtest_html(

     data_json = json.dumps(payload, ensure_ascii=False)
     advice_block = render_daily_advice_block(daily_sections)
+    advice_engine_js = (Path(__file__).parent / "web" / "advice_engine.js").read_text(encoding="utf-8")
     page_title = title
     page_subtitle = subtitle or "买入标准：当前 config 阈值"
     options_html = "\n".join(
@@ -415,7 +416,7 @@ def render_backtest_html(
   <meta charset="UTF-8">
   <meta name="viewport" content="width=device-width, initial-scale=1">
   <title>{escape(page_title)}</title>
-  <script src="https://cdn.jsdelivr.net/npm/echarts@5/dist/echarts.min.js"></script>
+  <script src="https://cdn.bootcdn.net/ajax/libs/echarts/5.6.0/echarts.min.js"></script>
   <style>
     * {{ box-sizing: border-box; }}
     body {{
@@ -449,7 +450,7 @@ def render_backtest_html(
 </head>
 <body>
   {advice_block}
-  <script src="../../web/advice_engine.js"></script>
+  <script>{advice_engine_js}</script>
   <div class="toolbar">
     <label>指数
       <select id="indexSelect">{options_html}</select>
=== stat timestamps ===
2026-12-07 11:51:14.808344300 +0800 DATA_SOURCES.md
2026-12-07 11:51:02.578693800 +0800 backtest_html.py

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Those two unstaged changes (`DATA_SOURCES.md`, `backtest_html.py`) appeared during my session at 11:51 — they match a *different* approved plan (`20261207-1147-inline-advice-cdn.md`, BootCDN + inline JS) and are not from my work. The `.cursor/rules/*.mdc` deletions were pre-existing. I'll leave all unstaged changes untouched and commit only my staged deletions. Let me check the remote first.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
fatal: unable to access 'https://github.com/tyvt/fund/': Recv failure: Connection was reset
=== ahead/behind ===
0	2
=== HEAD ===
7688e99
=== remote HEAD ===
3277052

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: The remote fetch failed (connection reset), and HEAD moved from `c14686b` to `7688e99` during my session — another process committed concurrently. Let me inspect before doing anything.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
=== log ===
7688e99 refactor(backtest): advice_engine.js 内联进 HTML 并将 ECharts CDN 换为 BootCDN
c14686b feat: 买卖建议卡片改为Python内联基准数据+前端重算,取消SQLite
3277052 fix(dividend): 回撤加码行显示口径修正——非买入隐藏/1倍✗/加码✓
a01bad9 fix(backtest): 美股建议卡片去重并将 C3 说明改为 CSS hover tooltip
683be53 style: C3 趋势熔断建议卡片分行展示
23eed85 refactor(backtest): 精简面板指标摘要为5项核心+样本副标题
=== recent commits detail ===
7688e99 refactor(backtest): advice_engine.js 内联进 HTML 并将 ECharts CDN 换为 BootCDN
 DATA_SOURCES.md  | 2 +-
 backtest_html.py | 5 +++--
 2 files changed, 4 insertions(+), 3 deletions(-)
---
c14686b feat: 买卖建议卡片改为Python内联基准数据+前端重算,取消SQLite
 backtest_html.py        |  14 ++-
 daily_sync_and_regen.py |   1 +
 export_advice_sqlite.py | 202 +++++++++++++++++++++++++++++++++++++
 web/advice_engine.js    | 262 ++++++++++++++++++++++++++++++++++++++++++++++++
 4 files changed, 471 insertions(+), 8 deletions(-)

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Another session committed the BootCDN work (`7688e99`) during my task. Let me verify the current tree state carefully to avoid mixing concurrent work into my commit.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
 D .cursor/rules/backtest-after-threshold-change.mdc
 D .cursor/rules/no-test-push.mdc
 D .cursor/rules/tdai-memory.mdc
=== cached (will be committed) ===
91
 vbt/strategies/signal_generators.py             |  563 ------------
 91 files changed, 16935 deletions(-)
=== are the 2 files actually diff from HEAD? ===
=== HEAD version of backtest_html has inline? ===
2

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "concurrent_commit_detected",
  "goal": "Detect concurrent commit",
  "summary": "On 2026-12-07, HEAD moved from c14686b to 7688e99 because a concurrent session committed BootCDN ECharts and inline advice_engine.js changes; DATA_SOURCES.md and backtest_html.py were clean in HEAD afterward.",
  "ranges": "97-129",
  "source_extraction_id": "188d84ffbd5a4e54ab4b19ac6841841a",
  "version": 1,
  "memory_type": "events"
}
-->