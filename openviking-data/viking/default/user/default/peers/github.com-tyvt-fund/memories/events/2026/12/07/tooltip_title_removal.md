# Summary
On 2026-12-07 the user reported multiple overlapping tooltips when hovering the daily advice panel's condition info (ⓘ) icons and suspected a title attribute. The assistant confirmed both D:\repository\fund\web\advice_engine.js and D:\repository\fund\backtest_html.py rendered each icon with title and data-tip, removed the title attribute from both rendering paths while keeping the CSS data-tip tooltip, and rebuilt D:\repository\fund\output\backtest\trade_inception_present.html via the regen-trade-fix watchdog job (exit 0). Browser re-verification showed a single tooltip (count=1, title=null, hovered=true, afterDisplay=block) whose CSS ::after content displayed the rule description '距近252日高点回撤达标即可定投（收盘低于买入上限）'.
# 2026-12-07 (Monday) ChatLog:
**user [peer=github.com-tyvt-fund]**: {"answers":[{"id":"hover_verify_confirm","selected":[],"custom":"会有多个tootip出现，是不是加了title属性？"}]}
**assistant [peer=github.com-tyvt-fund]**: 你判断得对：`title` 会触发浏览器原生 tooltip，和 CSS `data-tip` 提示叠加。我先确认两处渲染路径，再去掉 `title`、保留 `data-tip`。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=2; skippedFiles=0; skipReasons={}; matchedObserved=1; matchedTotal=1.]
D:\repository\fund\web\advice_engine.js:178 |         (c.tip ? '<span class="cond-info" title="' + esc(c.tip) + '" data-tip="' + esc(c.tip) + '">ⓘ</span>' : '') +
[Notice: 1 item displayed; complete=true; TruncatedBy: none; nextOffset=1; omitted=0; total=1; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=165; skippedFiles=165; skipReasons={"excluded":4,"pattern":164}; matchedObserved=3; matchedTotal=3.]
D:\repository\fund\backtest_html.py:49 |   #daily-advice .cond-info { flex: 0 0 auto; color: #888; font-size: 0.78rem;
D:\repository\fund\backtest_html.py:51 |   #daily-advice .cond-info:hover::after { content: attr(data-tip);
D:\repository\fund\backtest_html.py:999 |           + (tip ? `<span class="cond-info" title="${{tip}}" data-tip="${{tip}}">ⓘ</span>` : '')
[Notice: 3 items displayed; complete=true; TruncatedBy: none; nextOffset=3; omitted=0; total=3; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest_html.py (Lines 45-60 of 1198) ===
[Notice: revision=af3255b6c28d76f7760eb1ffdef73f07095b5e27ba5d543650c7973f651c5d28; bytes=47354.]
45 |   #daily-advice .cond-mark { font-weight: 700; flex: 0 0 auto; }
46 |   #daily-advice .cond-ok .cond-mark { color: #16a34a; }
47 |   #daily-advice .cond-fail .cond-mark { color: #dc2626; }
48 |   #daily-advice .cond-name { flex: 0 0 auto; color: #333; font-weight: 600; }
49 |   #daily-advice .cond-info { flex: 0 0 auto; color: #888; font-size: 0.78rem;
50 |     cursor: help; border-bottom: 1px dotted #aaa; position: relative; }
51 |   #daily-advice .cond-info:hover::after { content: attr(data-tip);
52 |     position: absolute; left: -6px; top: 130%; z-index: 20; white-space: nowrap;
53 |     background: #333; color: #fff; padding: 4px 8px; border-radius: 4px;
54 |     font-size: 0.75rem; box-shadow: 0 2px 6px rgba(0,0,0,.2); }
55 |   #daily-advice .cond-detail { color: #666; word-break: break-all; }
56 |   #daily-advice .advice-empty { color: #666; font-size: 0.875rem; }
57 |   #daily-advice .advice-live { font-size: 0.8rem; color: #666; padding: 0 12px 8px; }
58 | """
59 |
60 |
[Notice: 16 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=61; omitted=1138; matched=1198; failed=0.]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom=D:\repository\fund; cwdSource=workingDirectory.]
=== FILE: D:\repository\fund\backtest_html.py (Lines 988-1007 of 1198) ===
[Notice: revision=af3255b6c28d76f7760eb1ffdef73f07095b5e27ba5d543650c7973f651c5d28; bytes=47354.]
988 |       const sigClass = data.signalClass || 'sig-hold';
989 |       const conds = Array.isArray(data.conditions) ? data.conditions : [];
990 |       const condHtml = conds.map((c) => {{
991 |         const ok = !!c.passed;
992 |         const mark = ok ? '✓' : '✗';
993 |         const name = escapeHtml(c.name || '');
994 |         const detail = escapeHtml(c.detail || '');
995 |         const tip = c.tip ? escapeHtml(c.tip) : '';
996 |         return `<li class="cond-row ${{ok ? 'cond-ok' : 'cond-fail'}}">`
997 |           + `<span class="cond-mark">${{mark}}</span>`
998 |           + `<span class="cond-name">${{name}}</span>`
999 |           + (tip ? `<span class="cond-info" title="${{tip}}" data-tip="${{tip}}">ⓘ</span>` : '')
1000 |           + (detail ? `<span class="cond-detail">${{detail}}</span>` : '')
1001 |           + `</li>`;
1002 |       }}).join('');
1003 |       const condBlock = condHtml
1004 |         ? `<ul class="advice-conditions">${{condHtml}}</ul>`
1005 |         : '<p class="advice-empty">暂无条件明细</p>';
1006 |       adviceHost.innerHTML =
1007 |         `<article class="advice-card ${{sigClass}}">`
[Notice: 20 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1008; omitted=191; matched=1198; failed=0.]
**user [peer=github.com-tyvt-fund]**: Updated todo list: 4 pending, 1 in progress, 5 completed.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\web\advice_engine.js has been updated successfully.
**user [peer=github.com-tyvt-fund]**: The file D:\repository\fund\backtest_html.py has been updated successfully.
**user [peer=github.com-tyvt-fund]**: Updated todo list: 3 pending, 1 in progress, 6 completed.
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
(no output)
[exit code: 0]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
(no output)
[exit code: 0]
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-e0fd9b6e8c0c4e5a ("Rebuild after tooltip title removal")
**user [peer=github.com-tyvt-fund]**: heartbeat pid=36880
regen-trade-fix exit=0
[status: completed, exit code: 0]
**user [peer=github.com-tyvt-fund]**: file:///D:/repository/fund/output/backtest/trade_inception_present.html
**user [peer=github.com-tyvt-fund]**: {
  "data": {
    "clicked": "#daily-advice .cond-info",
    "lifecycle": {
      "effectiveLaunch": {
        "browserLaunched": true,
        "engine": "chrome",
        "launchHash": 17559524970822619141
      },
      "launched": false,
      "relaunchedBrowser": false,
      "restartedBackground": false,
      "restoreStatus": "not_configured",
      "reused": true,
      "saveStatus": "not_attempted"
    }
  },
  "error": null,
  "success": true
}
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
20261207-135317

[exit code: 0]
**user [peer=github.com-tyvt-fund]**: {
  "after": "\"距近252日高点回撤达标即可定投（收盘低于买入上限）\"",
  "afterDisplay": "block",
  "count": 1,
  "dataTip": "距近252日高点回撤达标即可定投（收盘低于买入上限）",
  "hovered": true,
  "title": null
}
**user [peer=github.com-tyvt-fund]**: C:/Users/Administrator/AppData/Local/Temp/fund-dedup-verify-single-tooltip-20261207-135317.png
[image omitted by mcp_gateway: image/png, ~52965 bytes]
**user [peer=github.com-tyvt-fund]**: <path>C:\Users\Administrator\AppData\Local\Temp\fund-dedup-verify-single-tooltip-20261207-135317.png</path>
<type>image</type>
<content>
image/png image, 1256x581 px, 52964 bytes
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "tooltip_title_removal",
  "goal": "Fix duplicate tooltips",
  "summary": "On 2026-12-07 the user reported multiple overlapping tooltips when hovering the daily advice panel's condition info (ⓘ) icons and suspected a title attribute. The assistant confirmed both D:\\repository\\fund\\web\\advice_engine.js and D:\\repository\\fund\\backtest_html.py rendered each icon with title and data-tip, removed the title attribute from both rendering paths while keeping the CSS data-tip tooltip, and rebuilt D:\\repository\\fund\\output\\backtest\\trade_inception_present.html via the regen-trade-fix watchdog job (exit 0). Browser re-verification showed a single tooltip (count=1, title=null, hovered=true, afterDisplay=block) whose CSS ::after content displayed the rule description '距近252日高点回撤达标即可定投（收盘低于买入上限）'.",
  "ranges": "77-141",
  "source_extraction_id": "80e60936d2ff48a6809e4879e79e000b",
  "version": 1,
  "memory_type": "events"
}
-->