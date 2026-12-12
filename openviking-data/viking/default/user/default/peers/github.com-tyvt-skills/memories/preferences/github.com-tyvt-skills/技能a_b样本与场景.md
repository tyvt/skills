- 每个 skill 至少 5-8 张正例卡（提示明显／模糊／需推理三档）× 3-5 次独立会话（不同随机种子，非同种子重复；本轮默认 3 seed）；反例卡 5 张以上且须有区分度（"B 组也会犹豫"的近邻边界任务，而非 B 组 trigger 基线 1.00 的废卡）。
- 每个 skill 的测试场景必须按它实际解决的问题差异化（bespoke）设计，禁用统一模板；23 个 skill 覆盖浏览器自动化、验证码、部署环境、探索外包、定时、提交、成本归因、TDD、汇报等异质问题，统一卡模板不成立。
- 5 skill pilot 覆盖缺口型／流程型／查询型／浏览器型／文本型；先建 cards-v2.json（5 skill bespoke），再建 harness 与 runner 跑 pilot。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B样本与场景",
  "source_extraction_id": "95ee077ef07a4dea95fd97627ef99d26",
  "version": 1,
  "memory_type": "preferences"
}
-->