# GitHub 推送失败
2026-12-02，向 GitHub 推送本地提交 c923a7a 两次失败，原因是连不上 github.com:443；远程未更新，网络恢复后需在本机执行 git push。
# 2026-12-02 (Wednesday) ChatLog:
**user [peer=github.com-tyvt-fund]**: 继续完善
...
**assistant [peer=github.com-tyvt-fund]**: 正在重试推送到 GitHub。
...
**assistant [peer=github.com-tyvt-fund]**: **结论：** hop 2 的 P2 已做完（`liveRefresh` 倍率与 `change_multiplier` 一致）；本地提交 `c923a7a`，**推送到 GitHub 两次失败**（连不上 `github.com:443`）。

### 本次完善
| 项 | 内容 |
|----|------|
| **`backtest_html.py`** | 注入 `CHANGE_SENSITIVITY/MIN/MAX` + `changeMultiplierFromPct()`，`liveRefresh` 与 Python `1 - sens * pct` 同公式 |
| **验证** | `pytest` 7 绿；`push.py` 成功；399006 卡 **×0.87、44 元**（+1.34% 与 Python 一致） |

![倍率对齐抽检](</C:/Users/Administrator/AppData/Local/Temp/fund-mult-align-20261202-093814.png>)

### Git
- 本地：`c923a7a` feat(html): align liveRefresh multiplier…
- 远程：未推送；网络恢复后在本机执行 `git push` 即可。...

<!-- MEMORY_FIELDS
{
  "event_name": "GitHub 推送失败",
  "goal": "记录推送失败",
  "summary": "2026-12-02，向 GitHub 推送本地提交 c923a7a 两次失败，原因是连不上 github.com:443；远程未更新，网络恢复后需在本机执行 git push。",
  "ranges": "0,38,40-43",
  "source_extraction_id": "23a9d37bdafa42f5aea0083600b80443",
  "version": 1,
  "memory_type": "events"
}
-->