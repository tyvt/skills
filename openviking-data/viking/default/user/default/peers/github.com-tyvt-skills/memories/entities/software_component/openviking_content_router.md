# OpenViking Content Router（记录）


# OpenViking Content Router
OpenViking Content Router 是 OpenViking HTTP Server 中定义内容端点的 FastAPI 模块。

## 标识
- The displayed file path is `C:\Program Files\Python310\Lib\site-packages\openviking\server\routers\content.py`.
- The file states copyright 2026 Beijing Volcano Engine Technology Co., Ltd. and SPDX-License-Identifier AGPL-3.0.
- The module docstring describes content endpoints for OpenViking HTTP Server.
- The router uses prefix `/api/v1/content` and tag `content`.

## 请求模型
- `WriteContentRequest` accepts uri, content, mode default `replace`, wait default `false`, a deprecated timeout that is accepted and ignored, telemetry, processing_mode, tags, tag_mode, acl, edit_source default `manual`, and resolve_conflicts default `false`.
- `BatchWriteOperation` accepts uri, content or content_base64, and mode values `replace`, `append`, `create`, or `upsert`.
- `BatchSetTagsRequest` accepts 1-50 uris, tags, mode default `replace`, recursive, and telemetry.
- `EnsureDirectoryIndexRequest` accepts uri, fallback_abstract, wait default `true`, and telemetry; it ensures one existing directory has semantic indexes while preserving stored summaries.
- `ReindexRequest` accepts uri, mode default `vectors_only`, force, wait default `true`, recursive default `true`, tags, and tag_mode default `replace`.

## 端点
- `_authorize_reindex_uri` allows non-USER roles to reindex any URI and restricts USER role to their own user namespace without hidden actor peers.
- `GET /api/v1/content/read` reads L2 content with uri, offset, limit, and raw options, and treats raw 32-hex vector record IDs as direct IDs.
- The L1 overview endpoint reads overview through `service.fs.overview` and maps not-found errors to `NotFoundError`.
- `GET /api/v1/content/download` downloads raw bytes; a signed download URI overrides the `uri` query parameter and uses attachment filename encoding.
- `POST /api/v1/content/write` writes text content through `service.fs.write` and records a `content.write` telemetry operation.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_component",
  "name": "openviking_content_router",
  "source_extraction_id": "c7323cce68774a3aafe113debd7d1ec6",
  "version": 1,
  "memory_type": "entities"
}
-->