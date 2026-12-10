# DSH Web 编排
DSH Web 是该 peer 使用的多模型编排系统。

## 架构
- 使用 LangGraph 和 Magpie 进行多模型编排。
- Planner pool 在三级链中使用 gpt-6-luna 和 gpt-5.4-mini。

## 模型配置
- 自 2026-11-24 起，config.yaml 将 15 个 deepseek ids 改为 hy4flash-free（10 个 workbuddy，5 个 auto）。
- 这些改动按请求加载，无需重启。
- router.py 的 peak-time skip strategy 会自动变为 no-op。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_system",
  "name": "dsh_web_orchestration",
  "source_extraction_id": "e2f409bd407d469e808bee653001c5b7",
  "version": 1,
  "memory_type": "entities"
}
-->