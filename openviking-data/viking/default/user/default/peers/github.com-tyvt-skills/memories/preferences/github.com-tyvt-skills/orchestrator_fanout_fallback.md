
- 当批量校验任务较大时，先尝试通过编排器的结构化 full 路径并行扇出，让子代理直接读取选择文件并 grep 真实仓库取证；委派前先检查编排器的可用工具。
- 若编排器失败，改变形态而非重试：在主模型中用批量取证脚本完成校验，该脚本从每个候选中抽取锚点、一次性 grep 仓库，并从紧凑报告定稿判定。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "orchestrator_fanout_fallback",
  "source_extraction_id": "7a61e7e6bab64698a6eb0518b5cb3820",
  "version": 1,
  "memory_type": "preferences"
}
-->