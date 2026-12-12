# 远程认证降级工厂
`common-api/.../auth/factory/RemoteAuthFallbackFactory.java` 定义 common-framework 认证 Feign 调用失败时的降级返回。

## 登录降级
- `unifiedLogin` fallback 返回 `JsonResult.fail("登录失败")`。

## token降级
- `getTokenByUsername` fallback 返回 `JsonResult.fail("获取用户token失败:" + throwable.getMessage())`。
- `getAccessTokenByUsername` fallback 返回 `JsonResult.fail("获取用户access_token失败:" + throwable.getMessage())`。
- `getAccessTokenByUserId` fallback 返回 `JsonResult.fail("获取用户access_token失败:" + throwable.getMessage())`。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "后端认证模块",
  "name": "auth_fallback",
  "source_extraction_id": "3ba6e50bd8964700a9d4cd71d0f3eed4",
  "version": 1,
  "memory_type": "entities"
}
-->