# C端登录部门装配
苏州市房地产检测V3后端 feature/story1546-cend worktree 中 C 端账号密码登录的部门装配链路代码事实。

## 登录接口链路
- common-api 的 `RemoteUserService.getUserInfo` 映射到 `POST /system/user/getByUserName`（约 38-39 行），不是 `/getUserInfo`；presale 与 common-framework 均调用此端点。
- `getTokenByUsername`（common-framework/security/auth）失败时报 `[400] code:1300 服务器异常`，异常在 common-framework 侧，presale 侧看不到堆栈。
- C 端验证码为一次性；每次登录需取新 CID 并识别后执行。

## 部门装配逻辑
- `SysUserController.getByUserName`（common-framework，约 274-285 行）先 `userService.getByUserName`，再 `buildLoginUser(projectId, sysUser, resolveDefaultCompanyRecordId(userId, null))`。
- 一人多企业：登录态按默认企业装配；单企业直接进该企业；多企业未选/无成员关系时默认企业为 null，LoginUser.dept 为 null，只带全局角色。
- LoginUser 的 deptId/deptName 取自 `sysUser.getDept()`（约 436-438 行）；deptId 非空时再调 `remoteCompanyRecordService.listByDeptId(deptId)`。
- `dept.getStatus()` 只读 `user.getDept()`（源自 SYS_USER.DEPT_ID），补该字段即可满足状态检查。
- `getByLoginAlias`（约 293-313 行）用于企业登录名，按别名对应企业装配。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术文档",
  "name": "C端登录部门装配",
  "source_extraction_id": "0e03d9354705414fa7483d7c75259816",
  "version": 1,
  "memory_type": "entities"
}
-->