# bug_root_cause 消费层小批提取 hop200 工作记录
这是 github.com-tyvt-skills 于 2026-12-10 清理假死任务与 ovlock、重启服务并重试 reindex 的 hop200 会话记录。

## 上下文与接续
- chain_id=bug_root_cause消费层与小批提取；本会话接续 hop199。
- 助手要求清理假死任务和 ovlock、重启服务，然后再次执行 reindex。
- 待处理 content_write 任务 task_id `e2da7549-8561-43eb-b801-ace53d2c1d7b`，mode=replace，目标是 `viking://user/default/memories/entities/bug_root_cause/-V3-87b10c4e-bug_root_cause.md`，创建于 2026-12-10 17:09:19 UTC；元数据文件是 `000213e4-5329-4b81-9f18-5c9286dbd4b9.json`。

## 清理与服务状态
- 删除 ovlock 失败，出现 PowerShell SetValueInvocationException：对象上找不到或无法设置属性 `updated_at_iso`；退出码 1。
- 两次取消后，在 hop200 手动清理了假死任务。
- 清理期间启动后台任务 `pwsh-e5f9a8b03afb4b7b`。
- 服务健康：status ok、healthy=true、version 0.5.5、auth_mode=dev。

## 重建与验证
- 通过 POST `http://127.0.0.1:1933/api/v1/content/reindex` 执行 reindex 失败，返回 DEADLINE_EXCEEDED（请求超时）；退出码 1。
- MCP glob 在 `viking://user/default/memories/entities/bug_root_cause/` 下找到 24 个 `.md` 文件，达到 glob>=20 阈值。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术记录",
  "name": "brc_handoff_hop200",
  "source_extraction_ids": [
    "470bb7e856014ce1896dd7a3c7cd5de6",
    "e85a1fd20eee4fb4ae17570cf384d676"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->