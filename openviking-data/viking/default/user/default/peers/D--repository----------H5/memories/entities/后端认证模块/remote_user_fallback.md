# RemoteUserFallbackFactory
用户服务 Feign 降级工厂，在 common-api 中为 RemoteUserService 提供调用失败后的兜底返回。

## 位置与实现
- 路径：`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-api\src\main\java\com\zhishu\commonApi\system\api\user\factory\RemoteUserFallbackFactory.java`。
- 类声明为 `@Component public class RemoteUserFallbackFactory implements FallbackFactory<RemoteUserService>`，使用 `LoggerFactory.getLogger(RemoteUserFallbackFactory.class)` 记录日志。

## 降级行为
- `create(Throwable throwable)` 记录错误日志“用户服务调用失败:{}”，并返回匿名 `RemoteUserService` 实现。
- `getUserInfo(SysUser, String)`、`getUserInfoByUserId(Long, String)`、`listByUserNames(List<String>)`、`listByUserGroup(String)`、`registerUserInfo(SysUser, String)` 均返回 `JsonResult.fail("获取用户失败:" + throwable.getMessage())`。
- 2026-12-11 对话中定位：登录链路里 `getUserInfo` 远程调用失败时，该 fallback 使调用方拿到 data=null/user==null，前端表现为“账号或密码错误”。

## 相关定位
- 默认 Feign 服务名常量见 `FeignServiceConstants.COMMON_FRAMEWORK`，值为 `${feign-service.framework:common-framework}`；对话中确认该登录失败场景的 Feign 目标为 `common-framework`。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "后端认证模块",
  "name": "remote_user_fallback",
  "source_extraction_id": "0a2c8431c63e4eacbaee6bb93d41db88",
  "version": 1,
  "memory_type": "entities"
}
-->