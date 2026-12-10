# DSH 工具链
dsh toolchain 是由 peer 维护的一组实用工具。

## 工具
- cost-meter: bigMissStreak>=2, perStepUncachedBudget=10000, stepReminderThreshold=120.
- plan-gate: git 三态拦截加上 `_review.json` 校验。
- solve-captcha.mjs: 默认使用 auto/deepseek-v4.1-flash。
- concise-report: 生成三部分报告。

## 状态
- 工具链事实最后确认于 2026-11-16。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_tool",
  "name": "dsh_toolchain",
  "source_extraction_id": "e2f409bd407d469e808bee653001c5b7",
  "version": 1,
  "memory_type": "entities"
}
-->