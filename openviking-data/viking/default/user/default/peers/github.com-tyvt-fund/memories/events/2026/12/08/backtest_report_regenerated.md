# Summary
On 2026-12-08, the trade backtest md+html reports were regenerated in a background job and verified: 000688 displayed split=90, 双创 boards had no trailing stop-profit text, and US stocks retained it.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: 配置断言通过（000688=90，全局仍 85）。现在重生成 HTML。按规则后台运行 + 心跳监控（>30s 禁前台直跑）。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
started background job bash-871e7ef2326d4a2e ("后台重生成 trade 回测 md+html")
**user [peer=github.com-tyvt-fund]**: EXIT=0
[status: completed, exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 重生成完成（EXIT=0）。验证 md 产物：000688 卖出首档显示 90、双创无移动止盈字样、美股止盈保留。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
{'��������': 2, '�ƶ�ֹӯ': 3, '��ֵ��': 1, '90%': 0}
5 > \u6bcf\u6b21\u4e70\u5165\u91d1\u989d\uff1a\u56fa\u5b9a\u57fa\u51c6\u91d1\u989d + \u6da8\u8dcc\u7f29\u653e\uff08\u654f\u611f\u5ea6 10\uff0c0.5\u20132\xd7\uff09 + \u53cc\u521b\u56de\u64a4\u52a0\u7801\uff08\u8fd1252\u65e5\u9ad8\u70b9\u56de\u64a4>20%\u21922\u500d\u3001>30%\u21923\u500d\uff0c\u4e25\u683c\u5927\u4e8e\uff09\uff1a000688 **50**\uff1b000922 **50**\uff1b399006 **50**\uff1b930955 **50**\uff1bH30269 **50**\uff1bNDX **50**\uff1bS
7 > \u5356\u51fa\u89c4\u5219\uff1a\u5bbd\u57fa/\u521b\u4e1a\u677f\u4e3a\u4f30\u503c\u6781\u503c\u6b62\u76c8\uff08\u521b\u4e1a\u677f\u53e6\u542b PEG\uff09\uff1b\u7f8e\u80a1\u4e3a\u79fb\u52a8\u6b62\u76c8+\u4f30\u503c
17 | \u79d1\u521b50 | 000688 | \u226564% | \u2014 | \u22647% | \u226438% | \u4f30\u503c+\u5747\u7ebf |
18 | \u521b\u4e1a\u677f\u6307 | 399006 | \u2014 | PEG\u22642.2 | \u22646% | \u2014 | \u4f30\u503c\u5206\u4f4d(PE/PB\u226585%)+PEG\u22653.0+\u6781\u503c\u5356 |
26 > \u56fa\u5b9a\u57fa\u51c6\u91d1\u989d + \u6da8\u8dcc\u7f29\u653e\uff08\u654f\u611f\u5ea6 10\uff0c0.5\u20132\xd7\uff09 + \u53cc\u521b\u56de\u64a4\u52a0\u7801\uff08\u8fd1252\u65e5\u9ad8\u70b9\u56de\u64a4>20%\u21922\u500d\u3001>30%\u21923\u500d\uff0c\u4e25\u683c\u5927\u4e8e\uff09\uff1a000688 **50**\uff1b000922 **50**\uff1b399006 **50**\uff1b930955 **50**\uff1bH30269 **50**\uff1bNDX **50**\uff1bSPX **50
30 | 000688 | 50 |
47 | \u79d1\u521b50 | 000688 | \u4e70\u5356 | 320 | 1 | 39,302 | \u65e5\u9891\uff0c\u6bcf\u4ea4\u6613\u65e5\u8bc4\u4f30 |
48 | \u521b\u4e1a\u677f\u6307 | 399006 | \u4e70\u5356 | 763 | 2 | 80,498 | \u65e5\u9891\uff0c\u6bcf\u4ea4\u6613\u65e5\u8bc4\u4f30 |
55 - \u6bcf\u53ea\u6307\u6570\u72ec\u7acb\u6309\u81ea\u8eab\u4e70\u5165\u4e0e\u5356\u51fa\u89c4\u5219\u6267\u884c\uff0c\u4e0d\u518d\u5355\u72ec\u8bb0\u4e00\u672c\u53ea\u4e70\u4e0d\u5356\u7684\u5bf9\u7167\u8d26\u3002
65 | \u521b\u4e1a\u677f\u6307 | 399006 | +87.3% | +5.6% | 0.52 | 0.21 | -20.1% | \u4e2d |
69 | \u79d1\u521b50 | 000688 | +68.1% | +8.8% | 0.18 | 0.03 | -18.0% | \u504f\u4f4e |
93 ### \u79d1\u521b50 (000688)
103 ### \u521b\u4e1a\u677f\u6307 (399006)

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 验证：卖出规则行已改为"估值极值止盈"，创业板行已改为"≥85%+PEG+极值卖"。但"移动止盈"仍出现 3 次，需确认都是美股（应保留）而非双创残留。
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
7 > \u5356\u51fa\u89c4\u5219\uff1a\u5bbd\u57fa/\u521b\u4e1a\u677f\u4e3a\u4f30\u503c\u6781\u503c\u6b62\u76c8\uff08\u521b\u4e1a\u677f\u53e6\u542b PEG\uff09\uff1b\u7f8e\u80a1\u4e3a\u79fb\u52a8\u6b62\u76c8+\u4f30\u503c
19 | \u7eb3\u65af\u8fbe\u514b100 | NDX | \u2014 | Fwd PE\u226487% | \u2014 | \u226468% | \u79fb\u52a8\u6b62\u76c8+\u4f30\u503c |
20 | \u6807\u666e500 | SPX | \u2014 | Fwd PE\u226487% | \u2014 | \u226468% | \u79fb\u52a8\u6b62\u76c8+\u4f30\u503c |

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: 3 处"移动止盈"均为美股（NDX/SPX）与规则行的美股分句，双创已清除——符合审核 P1 要求。

现在进入前端验证门：agent-browser 实机打开生成的 HTML，截图存 `%TEMP%`。先加载 agent-browser core 指南。

<!-- MEMORY_FIELDS
{
  "event_name": "backtest_report_regenerated",
  "goal": "regenerate and verify reports",
  "summary": "On 2026-12-08, the trade backtest md+html reports were regenerated in a background job and verified: 000688 displayed split=90, 双创 boards had no trailing stop-profit text, and US stocks retained it.",
  "ranges": "22-41",
  "source_extraction_id": "3543b6b0b556404ea94c9180828eca14",
  "version": 1,
  "memory_type": "events"
}
-->