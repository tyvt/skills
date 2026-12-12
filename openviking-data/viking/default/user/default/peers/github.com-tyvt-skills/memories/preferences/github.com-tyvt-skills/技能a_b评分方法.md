- rubric 评分用异模型 grok-4.7：给 SKILL.md + task + A 输出打"是否遵守意图／有无误解约束"1–5 分+理由，与 verify 成败交叉验证并抽样比对一致性。
- grok 网关在约 8 次快速连续调用后触硬限（两轮运行均在恰好第 8 次截断，隔离单测正常）；rubric 脚本需加调用间隔并后台重跑，期间并行从完整 verify 数据准备 REPORT 分析。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B评分方法",
  "source_extraction_id": "a35cbebbc7ed4c238b61a77e704df81f",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->