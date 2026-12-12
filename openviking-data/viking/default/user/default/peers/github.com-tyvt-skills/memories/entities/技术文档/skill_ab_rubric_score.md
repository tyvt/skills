# skill A/B rubric_score.py 修复
github.com-tyvt-skills 修复 skill A/B 评测脚本 rubric_score.py 的三个问题，并通过 py_compile 校验。

## 修复内容
- PROMPT.format 撞 JSON 花括号，改为 `{{\"score\"..}}` 转义。
- score_one 增加 6 次重试和递增退避。
- main 每行后 sleep(20) 降速。

## 验证与暴露条件
- py_compile=0。
- dryrun 未走 score_one，所以 hop3 未暴露该问题。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "skill_ab_rubric_score",
  "source_extraction_id": "dce782daace04379bd7757629bb56161",
  "version": 1,
  "memory_type": "entities"
}
-->