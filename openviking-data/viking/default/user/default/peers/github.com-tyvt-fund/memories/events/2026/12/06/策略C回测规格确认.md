# Summary
2026-12-06，用户要求改用10年分位并把策略改为 C；助手确认 C 为 10年利差分位>75% 停投一票否决、去掉 PE≤74、保留差异化回撤加码，并按 core.py:81 的约定把 NaN 10年分位按可买处理。
# 2026-12-06 (Sunday) ChatLog:
**user [peer=github.com-tyvt-fund]**: 换10年分位，把策略改成C，先逐个红利累指数回测，三个红利类指数都算红利，这个要确定下来
...
**assistant [peer=github.com-tyvt-fund]**: Confirmed spec: **C = 10年利差分位>75% 停投（一票否决）、去 PE≤74、保留差异化回撤加码**；三只红利指数 = H30269 / 000922 / 930955。One code-grounded detail: `core.py:81` treats a NaN 10y percentile as OK (buy), so I'll follow that convention.

Let me record the confirmation and set up the work.

<!-- MEMORY_FIELDS
{
  "event_name": "策略C回测规格确认",
  "goal": "确认C规格",
  "summary": "2026-12-06，用户要求改用10年分位并把策略改为 C；助手确认 C 为 10年利差分位>75% 停投一票否决、去掉 PE≤74、保留差异化回撤加码，并按 core.py:81 的约定把 NaN 10年分位按可买处理。",
  "ranges": "0,10",
  "source_extraction_id": "6e2d0be37df34b98a035968a48d35ddd",
  "version": 1,
  "memory_type": "events"
}
-->