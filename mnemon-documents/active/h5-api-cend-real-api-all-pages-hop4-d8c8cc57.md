---
id: "d8c8cc57-76da-4f72-a8ac-2b98f17c3dac"
title: "苏州租赁一件事 H5：上传链路 API 契约查证（cend-real-api-all-pages hop4）"
description: "cend-real-api-all-pages hop4 查证的 C 端附件上传 API 契约：token header、appendixId 返回字段、listByBusCode 配置查询、端点鉴权与 nginx 现状。"
status: "active"
created_at: "2026-12-11T07:15:24.214Z"
updated_at: "2026-12-11T07:15:24.214Z"
content_hash: "ebf243e710dcb673af0ac539d899e541bbb75fa84415d3cccbe95a6634fdcb02"
source_paths:
  - "src/stores/identity.js"
  - "src/stores/attachment.js"
  - "src/utils/request.js"
session_ids:
  - "mnemon-review-v1-31c8ff80-645a-46ca-a46b-586f5302329a"
memory_body_ids:
  []
---

# 上传链路 API 契约查证（chain cend-real-api-all-pages hop4）

## 背景
成本交接链 hop4 为后续落地 C 端附件上传做的只读查证，目标是把 hop3 遗留的三个 clarify-first 待定项查实，避免下一跳再问用户。本跳**无代码改动**；成果固化到 `D:\plan\苏州市区租赁一件事H5\HANDOFF-CHAIN-cend-real-api-all-pages-hop4-20261211-1513.md` 并排定 hop5（`target=new`）。

后端独立 worktree：`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend`（主仓 dev 无 C 端控制器）。

## 三项查证结论（含证据）
1. **token header** = `Authorization: Bearer <token>`。证据：`common-gateway/.../TokenConstants.java`（`AUTHENTICATION="Authorization"`, `PREFIX="Bearer "`）、`common-utils/.../SecurityConstants.java`（`AUTHORIZATION_HEADER="authorization"`）。前端 `src/stores/identity.js:7,13-16` 存 token，但 `src/utils/request.js:17` 未挂载——上传与配置查询需补挂该 header。
2. **上传返回字段是 `appendixId`（非 `id`）**。证据：`AppendixVo.java` 字段含 `appendixId`。前端 `src/stores/attachment.js:10` 的 `toIds()` 取 `f.id||f.uuid`，落地时须写入 `f.id = vo.appendixId`。（纠正 hop3 表述）
3. **配置查询** `POST /file/appendixConfig/listByBusCode` 入参为裸字符串（如 `"zlhtba"`），返回 `List<AppendixConfig>` 含 `appendixConfigId`，需带 token。证据：`AppendixConfigController.java:63-67`。`AppendixUploadParam` 必填 `busId`、`appendixConfigId`(Long)、`busCode`。字段来源：`AppendixConfigVo.appendixConfigId`(Long)+`busCode`，运行时可经 `listByBusCode` 取。

## 端点与鉴权（`AppendixController.java`）
- `:170-174` `POST /file/appendix/upload`（需登录态）
- `:182-186` `POST /file/appendix/uploadAnonymous`（免登录；须在网关白名单 `security.ignore.whites` 放行）
- `:195-198` `POST /file/appendix/deleteAnonymous`（匿名删除；仅允许 bus_id 为空或 bus_code 在 `file.anonymous-delete.bus-codes` 白名单内）

## nginx 现状（local）
`gen_nginx_sites.ps1` 生成，端口 8202，头注释网关 `http://127.0.0.1:8080`（stale，实际网关 9213）。仅 `location ^~ /leaseContract/` 代理 9213，**无 `/file/` location**——上传落地需补代理；`X-Forwarded-For` 已清空以避网关 WAF 502。

## 落地待办（交 hop5，增量计划须先过 plan_review + 人工确认）
补 header、写入 `f.id=vo.appendixId`、运行时取 `appendixConfigId`、nginx 补 `/file/` 代理、端到端联调、build + 前端验证门 + 提交。

## 相关文档
- 全链路接口对接进度：`document id` 33f34882-1396-4c7e-a2e7-8b34a822c817
- 备案首页 mine 分页：`document id` 6741d890-2ecd-40fc-a4b0-f21e2c5b0760
