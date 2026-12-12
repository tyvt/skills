# RemoteUserService
后端仓库 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 的 `RemoteUserService` 提供用户查询接口，C 端登录用其获取 `LoginUser` 与 `sysUser.password`（2026-12-11 查证）。

## 接口定义
- 位于 `common-api/src/main/java/com/zhishu/commonApi/system/api/user/RemoteUserService.java`（504 行）；`@FeignClient(contextId="remoteUserService", value=FeignServiceConstants.COMMON_FRAMEWORK, fallbackFactory=RemoteUserFallbackFactory.class, primary=false)`。
- `getUserInfo` POST `/system/user/getByUserName`（SysUser 入参 + SecurityConstants.FROM_SOURCE 请求头，返回 `JsonResult<LoginUser>`），`LoginUser` 含 `sysUser.password`（BCrypt hash），可在 zhi3-presale 本地比对。
- `getUserInfoByUserId` POST `/system/user/getByUserId`（Long userId）、`listByUserNames` POST `/system/user/listByUserNames`（List<String>）、`listByUserIds` POST `/system/user/listByUserIds`（List<Long>）。
- 无远程密码校验接口；已知接口还有 `getUinfo`、`getUinfoByIdNumber`、`updateUserPwd`、`updatePwd`、`addAndReturn`、`listByUserGroup`、`registerUserInfo`。

## 降级工厂
- `RemoteUserFallbackFactory` 位于 `common-api/src/main/java/com/zhishu/commonApi/system/api/user/factory/RemoteUserFallbackFactory.java`（`@Component`，implements `FallbackFactory<RemoteUserService>`）。
- `create(Throwable)` 记录日志"用户服务调用失败:{}"，返回匿名实现；各方法均返回 `JsonResult.fail("获取用户失败:" + throwable.getMessage())`（含 `getUserInfo`、`getUserInfoByUserId`、`listByUserNames`、`listByUserGroup`、`registerUserInfo` 等）。
- Feign 失败时 `getUserInfo` 降级结果 data 为 null → 用户不存在 → C 端登录抛"账号或密码错误"（401）。

## Ticket 别名映射
- `getUserInfoByLoginAlias` 入参为 `SysUser` query（`userName` 为登录别名，`source` 为来源），返回 `JsonResult<LoginUser>` 且包含 `sysUser`。
- 2026-12-11 的 C 端 ticket 登录方案用该接口把 ticket 作为登录别名获取本地用户，再复用 `RemoteAuthService.getTokenByUsername` 签 token。

## 调用链与故障
- `getUserInfo` 经 Feign 调用 COMMON_FRAMEWORK 系统微服务；早前记录本地仅运行 zhi3-presale、未运行 common-framework 时曾认为登录会经 fallback 返回 null 并提示"账号或密码错误"。
- 2026-12-11 后续会话确认 `getUserInfo` 实际能经 Feign 拿到正确密码 hash（code=200、dataNull=false），登录失败根因是用户 `DEPT_ID=NULL` 致签 token 时 dept NPE（详见 common_framework_lookup 与 RemoteAuthService 记忆），并非 fallback 返回 null。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "remote_user_service",
  "source_extraction_id": "d58d33764056404797aca7e4ee7c4800",
  "version": 3,
  "memory_type": "entities"
}
-->