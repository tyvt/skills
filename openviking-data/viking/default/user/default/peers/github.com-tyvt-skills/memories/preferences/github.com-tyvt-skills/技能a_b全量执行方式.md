- 启动全量 A/B pilot（如 360 调用）前必须先确认网关当前可达，否则所有调用都会失败。
- 探测网关用 Python 按 harness 同款 urllib 请求方式；别用 PowerShell 拼 `@{Authorization="..."}`，会遇到 GW_FAIL Cannot bind parameter 'Headers'（String 无法转 IDictionary）的引号转义错误。
- harness_v2.py 配置网关 `http://127.0.0.1:3425/v1`、模型 `workbuddy/deepseek-v4.1-flash`；网关列表精确名为 `workbuddy-ai/deepseek-v4.1-flash`，疑似别名映射，smoke 已 error=None 跑通，勿擅自改动。
- 长任务用后台 job 启动避免前台静默阻塞；用 job_output 非阻塞监听，之后每半分钟读一次状态。
- Python stdout 在后台会被缓冲，harness 每轮 print 的进度不会实时显示；无中间输出不等于卡死，结果最终一次性写入 results/ab-v2.json。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B全量执行方式",
  "source_extraction_id": "f60b03df7a9a43ce83ea4691f396834f",
  "version": 1,
  "memory_type": "preferences"
}
-->