---
audit_status: valid
last_checked: 2026-11-28T14:04:04+08:00
verdict_note: skills/dsh/langgraph-orchestrator/.sessions目录与scripts/cost_bill.py经ls确认均存在，账单路径指引属实
---
# DSH 编排器账单文件

DSH 编排器（langgraph-orchestrator）的账单不在业务仓库里。

- 会话账单目录：D:\repository\skills\dsh\langgraph-orchestrator\.sessions
- 汇总脚本：D:\repository\skills\dsh\langgraph-orchestrator\scripts\cost_bill.py

查账单、按会话统计 token 或费用时，先读这两处，不要在仓库里盲目 glob。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->