# zhi2 路径图片代理的 nginx 正则优先级与网关 XFF 问题
禅道3004 大屏顶栏图片修复中确认：nginx 静态资源正则会截走 `/zhi2/...png`，须用 `^~` 提升前缀优先级；网关会拒绝带本机 X-Forwarded-For 的代理请求。

## 根因
- 站点 conf 已有 `location /zhi2/` 代理，但静态资源正则 `location ~* \.(png|...)$` 优先级更高，把 `/zhi2/...png` 截走并按 `try_files` 返回 404。
- 给图片 URL 加查询串无法绕开：nginx location 匹配不含 query string。
- 代理一度持续 502 而网关直链正常：网关拒绝带 `X-Forwarded-For: 127.0.0.1` 的请求，nginx 默认注入该头；改用非本机值后恢复 200。

## 解决方案
- 把 conf 中 `/zhi2/` 前缀改为 `^~` 压过静态资源正则（2026-12-01 验证 `/zhi2/...png` 代理返回 200 image/png）。
- 前端把 MinIO 路径从失效的 `/api/v2.0/file/file/preview` 预览接口切回网关直链 `/zhi2/...`（200 公共图，无需 token）。
- 8093 原未代理 `/zhi2/`、`/file/`、`/v2.0/` 前缀；`/api/v2.0/file/file/preview` 走代理后无 token 返回 401。

## 归属
- 来源：2026-12-01 禅道3004 大屏顶栏背景与 icon 修复会话（门户 zhi2-web-admin，8093 站点）。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2图片代理正则优先级",
  "source_extraction_id": "eaf30f93e6ba4887b23a4ff5c1accb2a",
  "version": 1,
  "memory_type": "entities"
}
-->