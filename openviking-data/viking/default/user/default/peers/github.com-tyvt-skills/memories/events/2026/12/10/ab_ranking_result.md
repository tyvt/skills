# Summary
On 2026-12-10, changed_files_ab.py reported improved 0, worse 0, same 1, anchor_not_in_pool 3, rerank sort_key baseline_rank - 4*path_bonus, and that ov find does not support frontmatter filtering; anchors data-property, delete-id, zs-table, and decision-range each had pool 12, with only delete-id ranked 2 in both baseline and rerank while the other three anchors were not in the pool.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: {"improved": 0, "worse": 0, "same": 1, "anchor_not_in_pool": 3, "note": "rerank sort_key = baseline_rank - 4*path_bonus; ov find 不支持 frontmatter 过滤"}
[data-property] pool=12 anchor base#None rerank#None
[delete-id] pool=12 anchor base#2 rerank#2
[zs-table] pool=12 anchor base#None rerank#None
[decision-range] pool=12 anchor base#None rerank#None
**user [peer=github.com-tyvt-skills]**: <path>D:\repository\skills\scripts\memory-pipeline\changed_files_ab_report.json</path>
<type>file</type>
<content>
1: {
2:   "anchors": [
3:     {
4:       "id": "data-property",
5:       "query": "RLockUtil 分布式锁 死锁 redisson",
6:       "anchor_uri": "viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md",
7:       "find_rc": 0,
8:       "hit_pool_size": 12,
9:       "anchor_rank_baseline": null,
10:       "anchor_rank_rerank": null,
11:       "baseline_top5": [
12:         "viking://user/default/memories/entities/deploy_env/suzhou_lease_h5.md",
13:         "viking://user/default/memories/entities/技术模式/死代码冗余排查入口import批处理对照.md",
14:         "viking://user/default/memories/entities/插件/orchestrator_gate.md",
15:         "viking://user/default/memories/entities/软件仓库/rental_v0_repo.md",
16:         "viking://user/default/memories/entities/skill/repo_safety_仓库安全.md"
17:       ],
18:       "rerank_top5": [
19:         "viking://user/default/memories/entities/deploy_env/suzhou_lease_h5.md",
20:         "viking://user/default/memories/entities/技术模式/死代码冗余排查入口import批处理对照.md",
21:         "viking://user/default/memories/entities/插件/orchestrator_gate.md",
22:         "viking://user/default/memories/entities/软件仓库/rental_v0_repo.md",
23:         "viking://user/default/memories/entities/skill/repo_safety_仓库安全.md"
24:       ],
25:       "detail": [
26:         {
27:           "uri": "viking://user/default/memories/entities/deploy_env/suzhou_lease_h5.md",
28:           "rank_baseline": 1,
29:           "path_bonus": 0.0,
30:           "changed_files": "",
31:           "sort_key": 1.0,
32:           "rank_rerank": 1
33:         },
34:         {
35:           "uri": "viking://user/default/memories/entities/技术模式/死代码冗余排查入口import批处理对照.md",
36:           "rank_baseline": 2,
37:           "path_bonus": 0.0,
38:           "changed_files": "",
39:           "sort_key": 2.0,
40:           "rank_rerank": 2
41:         },
42:         {
43:           "uri": "viking://user/default/memories/entities/插件/orchestrator_gate.md",
44:           "rank_baseline": 3,
45:           "path_bonus": 0.0,
46:           "changed_files": "",
47:           "sort_key": 3.0,
48:           "rank_rerank": 3
49:         },
50:         {
51:           "uri": "viking://user/default/memories/entities/软件仓库/rental_v0_repo.md",
52:           "rank_baseline": 4,
53:           "path_bonus": 0.0,
54:           "changed_files": "",
55:           "sort_key": 4.0,
56:           "rank_rerank": 4
57:         },
58:         {
59:           "uri": "viking://user/default/memories/entities/skill/repo_safety_仓库安全.md",
60:           "rank_baseline": 5,
61:           "path_bonus": 0.0,
62:           "changed_files": "",
63:           "sort_key": 5.0,
64:           "rank_rerank": 5
65:         },
66:         {
67:           "uri": "viking://user/default/memories/entities/技术模式/rollup_glibc_wasm.md",
68:           "rank_baseline": 6,
69:           "path_bonus": 0.0,
70:           "changed_files": "",
71:           "sort_key": 6.0,
72:           "rank_rerank": 6
73:         },
7
[token-guard] 结果已截断；logRef=6552c95729a5481ab83ae842971b6dce，用 p0_log_read 窄读（2000字符/40行）。

<!-- MEMORY_FIELDS
{
  "event_name": "ab_ranking_result",
  "goal": "measure rerank effects",
  "summary": "On 2026-12-10, changed_files_ab.py reported improved 0, worse 0, same 1, anchor_not_in_pool 3, rerank sort_key baseline_rank - 4*path_bonus, and that ov find does not support frontmatter filtering; anchors data-property, delete-id, zs-table, and decision-range each had pool 12, with only delete-id ranked 2 in both baseline and rerank while the other three anchors were not in the pool.",
  "ranges": "49-75",
  "source_extraction_id": "7aa52e073fbd4aa68ed58d66be018390",
  "version": 1,
  "memory_type": "events"
}
-->