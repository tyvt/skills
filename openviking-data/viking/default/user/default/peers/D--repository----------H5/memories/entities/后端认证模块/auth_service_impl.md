# C端令牌生成服务实现
后端仓库 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 的 `AuthServiceImpl` 负责 C 端按用户名生成 token，并处理账号状态与部门状态校验。

## 服务端行为
- `AuthServiceImpl.getTokenByUsername(username)`（567-591 行）按用户名查用户后仅校验删除/部门停用/冻结/停用状态，成功即 `createToken(loginUser).getToken()`，不校验密码；调用方需先本地比对密码。
- 第 570 行经 `remoteUserService.getUserInfo(query, INNER).getCheckedData()` 重新查用户；第 572 行 `user.getDept().getStatus()` 在 dept 为 null 时会 NPE，可使 common-framework 返回 1300 服务器异常。
- `getAccessTokenByUsername`（709-729 行）同样检查 `dept.getStatus()`，换端点不能规避 dept 为 null 的问题。

## createToken 行为
- `AuthServiceImpl.createToken(LoginUser)`（439-458 行）新建 `UserLoginInfo` 并设 TokenVersion.V2、TokenType.USER；`BeanUtil.copyProperties(sysUser, userLoginInfo, "roles")` 复制用户字段后，再设置 roleKeys、permissions、roles（`RoleInfo` 列表）与 admin（`sysUser.ifAdmin()`）。
- 第 454 行注释指出扩展字段须在持久化会话前写入才会随 `UserLoginInfo` 进 Redis（一人多企业的当前企业、门户跳转的菜单域收窄标记）；第 455-457 行在 `loginUser.getExtensions()` 非空时 `setExtensions`；第 458 行调用 `tokenService.createToken(userLoginInfo)`。

## 排查状态
- 2026-12-11 曾判断 C 端登录返回 401“账号或密码错误”的根因是测试账号 `LoginUser.user.dept` 为 null，密码校验实际已通过，修复方向是数据修复补有效 `dept_id`。
- 同日后续排查显示目标账号补 `SYS_USER.DEPT_ID=102240` 后仍 401，该根因判断未闭环，需继续确认运行服务实际用户对象、实际数据源与代码版本。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "auth_service_impl",
  "source_extraction_id": "22254cda27f8497f9c73a47881758030",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->