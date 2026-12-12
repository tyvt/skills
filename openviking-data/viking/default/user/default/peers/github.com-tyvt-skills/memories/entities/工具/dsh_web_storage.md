# dsh-web 会话与工作区存储
DSH Web 的会话缓存、调度与工作区持久化文件布局，用于核验排程新建会话是否出现在会话列表顶部。

## 存储位置
- 会话缓存：C:/Users/Administrator/.dsh/storages/session_projcache/sessions/session-<uuid>.json。
- 调度任务：C:/Users/Administrator/.dsh/storages/schedule.json。
- 工作区：C:/Users/Administrator/.dsh/storages/workspace.json，顶层键 unit/global/tables，global 含 initialized、defaultWorkspaceId、workspaceIds（工作区 UUID，非 sessionId）。

## 排程会话核验
- 2026-12-11 一次 new_once 排程目标为 session-55037369-3fab-4aa6-b049-299dc2377ae2：投递后该会话缓存文件存在且记录在 schedule.json（TARGET_SESSION_EXISTS=True、IN_SCHEDULE=True），但该 sessionId 不在 workspace.json 的 workspaceIds 中（TARGET_IN_WORKSPACE=false），因后者是工作区 ID。
- 投递时刻为 17:17:50，schedule.json 更新时间 17:17:50，workspace.json 更新时间 17:17:55（晚于投递）。
- dsh-schedule-task 技能正文未包含核验新会话位于会话列表顶部的方法，需直接查存储文件。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工具",
  "name": "dsh_web_storage",
  "source_extraction_id": "a353ad89cd6d42d8925244bd8e526c0a",
  "version": 1,
  "memory_type": "entities"
}
-->