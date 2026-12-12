# OpenViking 错误记忆每周修正队列
github.com-tyvt-skills 的每周定时任务，在工作区 `D:\repository\skills` 运行 `python scripts/memory_correction.py process`。

## 触发与行为
- 每周日 03:00（Asia/Shanghai）触发。
- 脚本全自动处理 pending 条目：自愈→哈希校验→delete 用 ov rm / overwrite 用 ov write→回读验证→清空 pending。
- 用户已定调删除+覆盖无需人工确认。

## 回报与约束
- 回报命令输出：done/failed/refuse/pending_left 计数与 audit_log 路径。
- 若返回非零，只报告失败原因，不重跑已完成步骤，不改动脚本。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "定时任务",
  "name": "OpenViking错误记忆修正队列",
  "source_extraction_id": "9b93de34744f4c0ab3c983494e6e4691",
  "version": 1,
  "memory_type": "entities"
}
-->