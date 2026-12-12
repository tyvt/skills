# RemoteUserService 远程用户服务接口
common-api 的 `system/api/user/RemoteUserService.java`（token 字样 8 处）可用方法，供 C 端登录建/找本地用户选型。

## 用户查询与建号
- `getUserInfo(SysUser user, @RequestHeader(SecurityConstants.FROM_SOURCE) String source)` → `JsonResult<LoginUser>`，`POST /system/user/getByUserName`（L38-41）。
- `getUserInfoByUserId(Long userId, source)` → `JsonResult<LoginUser>`，`POST /system/user/getByUserId`（L51-54）。
- `ssoAddUser(SysUser sysUser)` → `JsonResult<Integer>`，`POST /system/user/addSsoUser`（L135-136）：新增用户（自定义 Username），必填 userName/nickName/password/deptId。
- `getUserInfoByLoginAlias(SysUser query, source)` → `JsonResult<LoginUser>`，`POST /system/user/getByLoginAlias`（L501-502）：按登录别名（一人多企业「企业登录名」）解析到本人账号并按别名对应企业装配登录态；别名不存在/已停用/成员关系失效时返回失败。
- 其他端点：`listByUserNames`、`listByUserIds`、`listByUserGroup`、`registerUserInfo`、`selectUserById`、`addAndReturn`、`remoteAddAndReturnId`、`addFromOutside`。

## 登录与令牌接口
- RemoteUserService 内未发现账号密码校验方法，token 相关方法不在本服务。
- `security/api/auth/RemoteAuthService.java`（token 字样 4 处）是 remote 签发/校验 token 的候选路径；另有 `security/api/appAuth/RemoteAppAuthService.java`（含 `AppAuthLoginRequestDtoV1`/`AppAuthLoginResponseDtoV1`）与 `security/api/ctUser/domain/CtLoginToken.java`、`system/api/user/domain/LoginUser.java`。

<!-- MEMORY_FIELDS
{
  "category": "代码模块",
  "name": "remote_user_service",
  "source_extraction_id": "022c93e390404774b7bf9ea6e49fe3b2",
  "version": 1,
  "memory_type": "entities"
}
-->