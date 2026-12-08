# Inline Advice CDN
The fund repository's inline advice CDN work embeds advice_engine.js into the generated backtest panel and verifies the BootCDN asset for ECharts.

## Plan
- The plan file was `D:\plan\fund\20261207-1147-inline-advice-cdn.md`; an orchestrator gate required a todo_write list before the first write.
- The plan review passed with score 88/100, approved_sha256 `9ab5d2300cffb9ea6194939046bba938d2d82356c0010539e1eceebbb60be7b7`, approved_version 1, and no P0 blockers.
- Reviewers requested explicit `verify.kind=e2e+ui_screenshot`, case-insensitive checks for `</script>`, `<!--`, and `-->`, and a diff of generated output against the patched artifact.
- The user selected the recommended confirmation option; the assistant then updated the plan status and started code changes.

## Verified Facts
- A working ECharts 5.6.0 asset was `https://cdn.bootcdn.net/ajax/libs/echarts/5.6.0/echarts.min.js` with HTTP 200.
- `https://www.bootcdn.cn/ajax/libs/echarts/5.6.0/echarts.min.js` and `https://cdn.bootcdn.net/ajax/libs/echarts/5.5.1/echarts.min.js` returned 404; `www.bootcdn.cn` is the site rather than a working asset host for that path.
- `DATA_SOURCES.md:179` was updated from the jsDelivr URL to `https://cdn.bootcdn.net/ajax/libs/echarts/5.6.0/echarts.min.js`, and the BootCDN script tag replaced the jsDelivr tag in `backtest_html.py`.

## Implementation Status
- On 2026-12-07 `backtest_html.py` was updated successfully three times during implementation.
- A temporary patch script at `C:\Users\Administrator\AppData\Local\Temp\patch_inline_advice.py` was created, then `output\backtest\trade_inception_present.html` was patched with 10,003 JavaScript characters.
- The docs update, static checks (`py_compile`, `node --check`, grep for residual external links), and agent-browser screenshot verification all passed with user confirmation; the work was committed on 2026-12-07 as `7688e99` (see the `inline_advice_commit` event). Only 2 tracked files were included and the commit was not pushed.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "inline_advice_cdn",
  "source_extraction_id": "1847f79994164238becc22722987b4e6",
  "peer_id": "github.com-tyvt-fund",
  "version": 2,
  "memory_type": "entities"
}
-->