
- 会话中首次探索时，在直接探索前先派一个只读的 dsh-explore 子代理；对于未知根、跨模块工作或三个及以上条目的批量，这是强制的。
- 主控探索仅限于精确 read/pwsh 例外；否则只收集不超过 30 行的结论，并用 offset/limit 局部读取。
- 若已经派过子代理，则忽略首次探索提醒。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "exploration_delegation",
  "source_extraction_id": "bfe6180222a2431d996e2c272e81f632",
  "version": 1,
  "memory_type": "preferences"
}
-->