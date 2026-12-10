
- 对于查找/探索任务，当根目录未知、任务跨模块或批量 ≥3 项时，优先派发 dsh-explore 只读子代理（P0-2 规则）。
- 主控只接收 ≤30 行的结论，并使用 offset/limit 做局部读取。
- 主控确需时的直接精确 read/pwsh 属于豁免情形。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "exploration_workflow",
  "source_extraction_id": "ce388bcb5819496b9b1cfbf196cca51d",
  "version": 1,
  "memory_type": "preferences"
}
-->