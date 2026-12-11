# recall_consumer_monitor.py
scripts/memory-pipeline/recall_consumer_monitor.py 是门控 recall-core.mjs 二期下沉的日度代理监测脚本。

## 实现
- 2026-12-11 创建；对 recall_anchors.json 跑与 agent_recall_rerank 相同路径，写 `~/.dsh/cache/recall-consumer-monitor/daily-YYYY-MM-DD.json`。
- README-recall-consumer.md 增加「二期门控」小节（指标定义 + 手动命令）。
- 严格 pass 代理指标：uris_top 非空、锚点 URI 在 rerank top3、`grep_expand_count == 0`（未走消费层 grep 扩池）。

## 门控逻辑
- 日通过 = 四锚点全部通过；plugin_gate_ready = 连续 3 个自然日均有日检且日通过，随后再评估把后处理下沉到 recall-core.mjs。
- 若 uris_top_empty 或 plugin_gate_ready 仍为 false，只观测、不启动 recall-core.mjs；未获用户要求禁止改代码。

## 调度与交付
- DSH 任务「记忆消费层日检」schedule-bf2b330d-ada4-4cbf-b35a-34af98cc5c85：每天 09:00（Asia/Shanghai），RRULE FREQ=DAILY，DTSTART 2026-12-12T09:00，target=new_once（session-92a5ba84），首次 2026-12-12。
- commit c3e1c8dc6 于 2026-12-11 推送 github.com/tyvt/skills.git main（2 文件变更，191 增 2 删，新建 recall_consumer_monitor.py）。
- 局限：「Agent 接受、未人工 grep」仍需会话埋点；当前是可重复的自动化代理；若 delete-id 多日拖后腿，应调消费层/锚点 query，而非硬上插件。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "recall_consumer_monitor",
  "source_extraction_id": "4c0cd07ed20048118259b8721e1e60d6",
  "version": 1,
  "memory_type": "entities"
}
-->