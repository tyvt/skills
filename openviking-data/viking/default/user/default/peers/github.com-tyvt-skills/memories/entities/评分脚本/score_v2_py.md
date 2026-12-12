# verify/score_v2.py（v2 聚合打分）
verify/score_v2.py 在 skill-ab-bench 中做进程内四臂聚合与 golden 回归，判据委托 verify.py 单一来源。

## 聚合输出
- score_v2.py 计算各臂通过率（n/pass/rate，rate=round(k/n,4)）。
- 聚合输出为 {format_error, skills:{skill:{arms:{arm:{n,pass,rate,ci95,avg_pt,avg_ms}}, a_minus_c_pt}}}。
- ci95 为 Wilson 95%；format_error（error 非空 / trace 非 list / files 非 dict / answer 非 str / card 缺失）排除出分母。

## 运行命令
- score-v2.ps1 命令为 `pwsh score-v2.ps1 -Results results\ab-v2.json -Out results\ab-v2-score.json`，`-Golden` 跑 golden 回归自检。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "评分脚本",
  "name": "score_v2_py",
  "source_extraction_id": "4b8672054dd644a2acd7a5b7d8224665",
  "version": 1,
  "memory_type": "entities"
}
-->