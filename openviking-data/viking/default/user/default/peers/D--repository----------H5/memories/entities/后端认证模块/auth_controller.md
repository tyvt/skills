# common-framework令牌控制器
common-framework 的 `AuthController` 向内部调用方暴露按用户名获取 token 与 access_token 的 HTTP 端点。

## token端点
- `/getTokenByUsername`（155-157 行）以 `JsonResult.success(authService.getTokenByUsername(username))` 包装返回。
- `/getAccessTokenByUsername`（164-166 行）以 `JsonResult.success(authService.getAccessTokenByUsername(username))` 包装返回。

## 使用边界
- 这些端点由 `RemoteAuthService` 通过 Feign 调用，返回值为 `JsonResult<String>`。
- 服务端实现会检查部门状态；仅切换端点不能规避 `dept` 为 null 的异常风险。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "后端认证模块",
  "name": "auth_controller",
  "source_extraction_id": "3ba6e50bd8964700a9d4cd71d0f3eed4",
  "version": 1,
  "memory_type": "entities"
}
-->