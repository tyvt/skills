# Summary
2026-12-11，用户纠正口径：C 端「我的备案」只按「是否由当前登录用户提交」查询，applicantType 为空的窗口登记/管理端单据不应出现在 C 端列表；用户判断根因是列表过滤逻辑，应修查询过滤而非回填 NULL 洗数据。用户未勾选回填范围（backfill_scope 为空），执行目标选当前测试库。背景：上次脚本已覆盖 CHANNEL=2（苏服办）且地址含 (mock) 的 10 行并补 1；剩余 17 行均 CHANNEL=0（窗口登记）、APPLICANT_USER_ID 与 APPLICANT_TYPE 为 NULL，含真实地址单据（部分 bizState=2 已备案）与测试脏数据；代码注释显示管理端 dto 不传 applicantType 则为空、不影响既有链路。
# 2026-12-11 (Friday) ChatLog:
**assistant [peer=D--repository----------H5]**: 这 17 行的构成已经清楚了，我先确认回填口径再动手（UPDATE 不可逆，且窗口登记场景的 applicantType 语义有歧义）。

关键事实：
- 上次脚本只覆盖 `CHANNEL=2`(苏服办) + 地址含 `(mock)` 的 10 行，已补 `1`。
- 剩余 17 行全部 `CHANNEL=0`(窗口登记)、`APPLICANT_USER_ID=NULL`、`APPLICANT_TYPE=NULL`。而代码里 applicantType 是「**C 端申请身份(1出租人/2承租人)**」，注释明确「管理端 dto 不传则为空，不影响既有链路」——也就是说窗口登记/管理端数据为空在设计上是允许的。
- 这 17 行里既有真实地址单据（部分已备案 `bizState=2`），也有明显测试脏数据（"测试"/"111"/"1232131"等）。

因为是写库且补什么值无法从代码推断，我需要你定口径：
**user [peer=D--repository----------H5]**: {"answers":[{"id":"backfill_scope","selected":[],"custom":"C端应该根据是不是自己发起的备案申请来过滤这个列表吧？如果没有applicantType，说明这个用户不该看到这条数据"},{"id":"exec_target","selected":["当前测试库"]}]}
**assistant [peer=D--repository----------H5]**: 理解了——你的意思是问题的根子在**列表过滤逻辑**，不是把 NULL 补上：C 端"我的备案"应该只显示「自己发起的申请」，`applicantType` 为空的（窗口登记/管理端单据）本来就不该出现在 C 端列表里。那就不该洗数据，而该修查询过滤。

我先把现有 C 端列表的查询逻辑查清楚，看它到底有没有按发起人和申请身份隔离。

<!-- MEMORY_FIELDS
{
  "event_name": "C端备案列表可见性过滤口径确认",
  "goal": "确认列表过滤口径",
  "summary": "2026-12-11，用户纠正口径：C 端「我的备案」只按「是否由当前登录用户提交」查询，applicantType 为空的窗口登记/管理端单据不应出现在 C 端列表；用户判断根因是列表过滤逻辑，应修查询过滤而非回填 NULL 洗数据。用户未勾选回填范围（backfill_scope 为空），执行目标选当前测试库。背景：上次脚本已覆盖 CHANNEL=2（苏服办）且地址含 (mock) 的 10 行并补 1；剩余 17 行均 CHANNEL=0（窗口登记）、APPLICANT_USER_ID 与 APPLICANT_TYPE 为 NULL，含真实地址单据（部分 bizState=2 已备案）与测试脏数据；代码注释显示管理端 dto 不传 applicantType 则为空、不影响既有链路。",
  "ranges": "0-2",
  "source_extraction_id": "39cb24c891584e8bbfa6a59b13e4c5ee",
  "version": 1,
  "memory_type": "events"
}
-->