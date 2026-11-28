- 长时运行的 apply 会执行大量顺序 `ov write --wait` 加回读调用并且只在末尾打印，因此静默属正常；通过检查审计日志（audit.jsonl）时间戳并统计本轮 applied 记录数来监控进度，不要反复发出相同的 wait。
- 后台 apply 的重定向输出为 0 字节可能是 Python 全缓冲，不据此判定卡死；结合审计日志推进以及实现里的单次调用数/耗时判断是否属正常慢速。
- 批量回写时用脚本从 select.json 读取 uri/sha，结合逐条判定生成 result.json 后再执行 apply，避免手写几十条记录出错；长时 apply 可转入后台运行后再收集结果。
- 当 apply 卡住超过十分钟无输出时，先窄读 apply 实现，判断是否有进度落盘、单次 ov 调用超时上限（120s）和逐条多调用的正常耗时，确认慢属正常后再继续等待，不盲目反复查后台状态。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "apply长时任务与后台监控",
  "source_extraction_id": "267039fe8e76409da14e5930fa11ab0c",
  "version": 1,
  "memory_type": "preferences"
}
-->