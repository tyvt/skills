# Summary
On 2026-12-10, after a TEMP diagnostic import error was fixed with a sys.path correction, a diagnostic found REPOS 141, TOTAL_DECISIONS_ALL_COMMITS 1934, LIMIT20_TRUNCATED 0, and N200_TRUNCATED 45; git log -n 200 was identified as the truncation source.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: 每个仓库都要提取完整啊
**assistant [peer=github.com-tyvt-skills]**: 理解——你要的是每个仓的决策**全部**提取，不能让 `limit=20` 或 `git log -n 200` 截断。先核查当前有多少仓被这两个上限截断（拿事实），再决定怎么改。
**user [peer=github.com-tyvt-skills]**: [stderr]
Traceback (most recent call last):
  File "C:\Users\ADMINI~1\AppData\Local\Temp\diag_limit.py", line 1, in <module>
    import extract_decisions as e
ModuleNotFoundError: No module named 'extract_decisions'
[exit code: 1]
**assistant [peer=github.com-tyvt-skills]**: 脚本在 TEMP 目录导致 import 路径失效。加 `sys.path` 修正。
**user [peer=github.com-tyvt-skills]**: REPOS 141 TOTAL_DECISIONS_ALL_COMMITS 1934
LIMIT20_TRUNCATED 0
N200_TRUNCATED 45
  N200 estate-manage/data-property 4 39
  N200 estate-manage/zhi2-benefit-server 0 5
  N200 estate-manage/zhi2-maintenance 9 41
  N200 estate-manage/zhi2-property 10 18
  N200 estate-manage 2 16
  N200 产品2.0/zhi2-web-admin 9 107
  N200 产品2.0 0 1
  N200 园区V0 0 1
  N200 园区V2H5 0 3
  N200 园区公共收益/zhi2-web-admin 3 108
  N200 园区物管2.0/zhi2-web-admin 6 100
  N200 园区物管2.0 0 2
  N200 大丰V0 1 2
  N200 太仓物管后端 0 1
  N200 宜兴公共收益/zhi2-web-admin 2 93
  N200 家园区一网通办 1 3
  N200 宿迁交易平台G 3 6
  N200 惠山二期G/zhi2-web-admin 6 111
  N200 惠山二期G 0 1
  N200 惠山二期H5/zhi2-mobile-admin-h5-c-unlimited 1 3
  N200 惠山物管V1后端 0 1
  N200 无锡市区G/zhi2-web-admin 6 100
  N200 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited 4 5
  N200 无锡锡山V2/zhi2-web-admin 7 102
  N200 榆林G/zhi2-web-admin 5 111
  N200 榆林G 0 1
  N200 江阴公共收益/zhi2-web-admin 1 92
  N200 泰兴G/zhi2-web-admin 9 107
  N200 泰兴小程序 0 2
  N200 淮安物管/zhi2-web-admin 1 92
  N200 淮安物管 0 1
  N200 苏住房G/zhi2-web-admin 1 136
  N200 苏住房G 1 2
  N200 苏住房后端/common-framework 0 8
  N200 苏住房后端/data-property 2 40
  N200 苏住房后端/zhi2-benefit-server 1 6
  N200 苏住房后端/zhi2-maintenance 6 38
  N200 苏住房后端/zhi2-property 1 21
  N200 苏住房后端 1 17
  N200 苏住房防汛C端 6 21
  N200 苏州市房地产检测V3后端仓库 2 6
  N200 苏州市房地产监测V3/zhi2-web-admin 0 162
  N200 苏州市房地产监测V3 0 2
  N200 门户/zhi2-web-admin 16 117
  N200 门户 2 3
**assistant [peer=github.com-tyvt-skills]**: 诊断出关键事实了：

- `limit=20` **没截断任何仓**（每仓近 200 commit 内决策都 ≤20）。
- 真正的瓶颈是 `extract_decisions.py:133` 的 **`git log -n 200`**：141 仓里有 **45 仓被截断**，全量共 **1934 条决策**，只看最近 200 commit 会漏掉大量历史决策。例如 `产品2.0/zhi2-web-admin` 全量 107 条、只扫到 9 条；`苏州市房地产监测V3` 全量 162 条、扫到 0 条。

所以"每仓完整提取"要去掉 `-n 200`，并把每仓上限放开。改一行代码 + 用已有 `--limit` 参数放开上限即可。

<!-- MEMORY_FIELDS
{
  "event_name": "truncation_diagnosed",
  "goal": "diagnose extraction truncation",
  "summary": "On 2026-12-10, after a TEMP diagnostic import error was fixed with a sys.path correction, a diagnostic found REPOS 141, TOTAL_DECISIONS_ALL_COMMITS 1934, LIMIT20_TRUNCATED 0, and N200_TRUNCATED 45; git log -n 200 was identified as the truncation source.",
  "ranges": "34-50",
  "source_extraction_id": "b4924477ff4d4a2fa22003ae7f6bd05e",
  "version": 1,
  "memory_type": "events"
}
-->