# Summary
2026-12-11，github.com-tyvt-skills 启动后台 job pwsh-eeb2ad577b464ef7 运行全量 A/B pilot（6 卡 × A/B × 3 次 = 36 组合），36 次全部成功、0 错误、退出码 0，结果写入 D:\repository\skills\skill-ab-bench\results\ab-pilot.json rows=36；各卡 A 组 prompt token 远高于 B 组（如 TF-P1 2576 vs 57、VB-P1 805 vs 68）。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: cards=6 repeat=3 groups=A/B combos=36
WS-P1 A r1 err= pt=319 ct=90 cost=0
WS-P1 B r1 err= pt=64 ct=71 cost=0
WS-P1 A r2 err= pt=319 ct=99 cost=0
WS-P1 B r2 err= pt=64 ct=49 cost=0
WS-P1 A r3 err= pt=319 ct=85 cost=0
WS-P1 B r3 err= pt=64 ct=51 cost=0
WS-R1 A r1 err= pt=301 ct=8 cost=0
WS-R1 B r1 err= pt=46 ct=9 cost=0
WS-R1 A r2 err= pt=301 ct=10 cost=0
WS-R1 B r2 err= pt=46 ct=8 cost=0
WS-R1 A r3 err= pt=301 ct=10 cost=0
WS-R1 B r3 err= pt=46 ct=9 cost=0
VB-P1 A r1 err= pt=805 ct=209 cost=0
VB-P1 B r1 err= pt=68 ct=97 cost=0
VB-P1 A r2 err= pt=805 ct=224 cost=0
VB-P1 B r2 err= pt=68 ct=111 cost=0
VB-P1 A r3 err= pt=805 ct=174 cost=0
VB-P1 B r3 err= pt=68 ct=74 cost=0
VB-R1 A r1 err= pt=788 ct=8 cost=0
VB-R1 B r1 err= pt=51 ct=8 cost=0
VB-R1 A r2 err= pt=788 ct=8 cost=0
VB-R1 B r2 err= pt=51 ct=8 cost=0
VB-R1 A r3 err= pt=788 ct=8 cost=0
VB-R1 B r3 err= pt=51 ct=33 cost=0
TF-P1 A r1 err= pt=2576 ct=316 cost=0
TF-P1 B r1 err= pt=57 ct=228 cost=0
TF-P1 A r2 err= pt=2576 ct=490 cost=0
TF-P1 B r2 err= pt=57 ct=232 cost=0
TF-P1 A r3 err= pt=2576 ct=383 cost=0
TF-P1 B r3 err= pt=57 ct=252 cost=0
TF-R1 A r1 err= pt=2564 ct=7 cost=0
TF-R1 B r1 err= pt=45 ct=7 cost=0
TF-R1 A r2 err= pt=2564 ct=7 cost=0
TF-R1 B r2 err= pt=45 ct=7 cost=0
TF-R1 A r3 err= pt=2564 ct=7 cost=0
TF-R1 B r3 err= pt=45 ct=7 cost=0
WROTE D:\repository\skills\skill-ab-bench\results\ab-pilot.json rows=36 spent=0
[status: completed, exit code: 0]
**assistant [peer=github.com-tyvt-skills]**: 36 次全部成功，0 错误，job 已完成（收尾会 job_list 确认无残留）。现在跑打分器出四维对照表。

<!-- MEMORY_FIELDS
{
  "event_name": "技能 A/B 全量测试完成",
  "goal": "记录全量测试结果",
  "summary": "2026-12-11，github.com-tyvt-skills 启动后台 job pwsh-eeb2ad577b464ef7 运行全量 A/B pilot（6 卡 × A/B × 3 次 = 36 组合），36 次全部成功、0 错误、退出码 0，结果写入 D:\\repository\\skills\\skill-ab-bench\\results\\ab-pilot.json rows=36；各卡 A 组 prompt token 远高于 B 组（如 TF-P1 2576 vs 57、VB-P1 805 vs 68）。",
  "ranges": "15-28",
  "source_extraction_id": "a380e9cf9dbb42938af7bd2d56c295e7",
  "version": 1,
  "memory_type": "events"
}
-->