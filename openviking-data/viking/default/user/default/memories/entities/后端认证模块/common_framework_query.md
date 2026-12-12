# Common-framework 用户查询链路
`getUserInfo` 经 Feign 调用 common-framework `/system/user/getByUserName`，common-framework 微服务使用自有数据源；2026-12-11 本地联调中该链路是 Cend 登录 401 数据源错配诊断的核心路径。

## 查询与数据源
- `SysUserServiceImpl.getByUserName`（约 334 行）直接查 `userMapper.selectUserByUserName(userName)`；`getUserInfo` 的 SQL `selectUserByUserName` 与服务端 `getByUserName` controller 均无状态过滤/鉴权门。
- 账号在 presale 达梦库存在但 Feign 查询返回 null，判断 common-framework 读另一库；登录查询走 common-framework 自有库（疑似苏住房 dev，约 3.5w 账号且无测试账号）。
- common-framework 的 Nacos namespace 为 `suzhou-shiqu-fangchanzonghe`。

## 访问与签发
- token 签发依赖 Feign（`CendLoginService.java:86` 走 `RemoteAuthService`，详见 `remote_user_service`），presale 侧无法本地绕过 common-framework。
- 9211 直调 `/system/user/getByUserName` 加各种前缀均返回 Spring 404 和安全网关 500，裸调不可行；Nacos HTTP 8848 匿名与 nacos 账号均为 403。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "common_framework_query",
  "source_extraction_id": "a7f6fd5393d64010acd508747b309ef8",
  "version": 1,
  "memory_type": "entities"
}
-->