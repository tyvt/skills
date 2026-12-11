---
id: "0a3e83e2-f231-4a13-9d6c-f80c6ff50cbf"
title: "dsh-mnemon 自身数据落点与 OpenViking Provider 接入（已验证）"
description: "已完成并验证：dsh-mnemon 长期记忆 Provider 指向本机 OpenViking；记录配置路径由 effectiveDataDir 决定、discoveryUser/apiKey 坑、以及 dsh-mnemon 自身数据在 .mnemon 的落点。"
status: "active"
created_at: "2026-12-11T06:52:51.862Z"
updated_at: "2026-12-11T06:52:51.862Z"
content_hash: "d385c1980a2ab8019a1d8633b8ed472a4f1bd83ba51f3a2893bd3d8b2f997c02"
source_paths:
  []
session_ids:
  - "mnemon-review-v1-acb4c8bc-85e9-4c29-a3b6-97261ceafe97"
memory_body_ids:
  []
---

# 目的
把 dsh-mnemon 长期记忆 Provider 指向本机 OpenViking，并说明 dsh-mnemon 自身额外产生的数据落在哪里。2026-12-11 已完成并验证（provider/空间 healthy）。

# Provider 接入配置
- 配置文件：`C:\Users\Administrator\.mnemon\state\memory-providers.json`（version 4）。
- 关键字段：`services.openviking = { endpoint: "http://127.0.0.1:1933", account: "default", apiKey: "" }`；`enabled.openviking = true`；`bodies[0] = openviking-default → targetUri "viking://user/default/memories"`, user `default`, actorPeerId `dsh`, active true。
- 未改 `cordis.patch.yml`。

# 关键坑（务必记）
- **discoveryUser**：一度写 `discoveryUser=default`，mnemon_status 报 unhealthy —— `OpenViking user-key discovery requires a user API key`。删掉该项后，本机 dev 模式空 `apiKey` 可用，provider/空间恢复 healthy（1/1）。
- **路径不是写死的**：配置文件位置由 Host 的 effectiveDataDir 决定（`createStorageRoot({ storageScope }).effectiveDataDir()`）。证据：`dsh-mnemon/lib/index.js` 中 `storageScope` 的 union（约 L547-552）与 `effectiveDataDir()` 用法（L4279 / L7365 / L7668）。写入前应先用实际 effectiveDataDir 定位，写完读回确认，否则重开宿主可能读不到。

# dsh-mnemon 自身数据落点（`C:\Users\Administrator\.mnemon\`）
实测清单（这是 dsh-mnemon 自身数据）：
- `documents/index.json` + `documents/active/*.md` —— 托管 Document（长期项目知识）。
- `runtime/memories.json`、`runtime/MEMORY.md`、`runtime/USER.md` —— 热记忆（当时 USER/MEMORY 为空）。
- `state/memory-providers.json` —— Provider 注册表（本任务所建）。
- `skills/market/cache/official.json` —— 技能市场缓存。

区分：dsh-mnemon 自身数据落在本机 `.mnemon\`；接入的 OpenViking 记忆走 `viking://user/default/memories`（外部记忆体），是两套独立存储。

# 验证（已通过）
- `mnemon_status`：provider configured/enabled，memorySpaces 1/1 healthy。
- `mcp__openviking__find` 命中目标偏好记忆（OpenViking 配置偏好）。
- 计划：`D:\plan\skills\session-57dbf99a-2054-4cb1-9d1f-e702d93c8605.md`，审核 PASS（82/100），用户已人工确认。

# 来源（均为工作区外绝对路径，故未列入 sourcePaths）
- `C:\Users\Administrator\.mnemon\state\memory-providers.json`
- `C:\Users\Administrator\.dsh\profiles\web\node_modules\dsh-mnemon\lib\index.js`（约 L547-609、L4279、L7365、L7668）
- 2026-12-11 检查点：`.mnemon` 目录文件清单、`mnemon_status` 与 `mcp__openviking__find` 输出
