# common-framework用户查询与登录态装配
common-framework 在 C 端登录链路中按用户名查询 `SysUser`，由 `SysUserMapper` 装配 dept，并由 `buildLoginUser` 按企业装配角色、权限与扩展。

## 查询与缓存
- `SysUserServiceImpl.getByUserName(String userName)`（334-336 行）直接 `return userMapper.selectUserByUserName(userName);`，查证时未发现该方法使用缓存注解。
- `SysUserMapper.xml` 的 `selectUserByUserName`（525-528 行）使用 `SysUserResult` resultMap，条件为 `where u.user_name = #{userName}`。
- `SysUserResult` 中 dept 由 `<association property="dept" column="dept_id" resultMap="deptResult"/>` 装配；`deptResult` 映射 `dept_id`、`parent_id`、`dept_name`、`order_num`、`leader`、`dept_status`。
- `selectUserVo`（67 行起）查询列包括 `u.user_id`、`u.dept_id`、`u.user_name`。

## 登录态装配
- `buildLoginUser(String projectId, SysUser sysUser, Long activeCompanyRecordId)` 先 new `LoginUser` 并 `setSysUser(sysUser)`。
- 角色用 `permissionService.getRolePermission(sysUser.getUserId(), activeCompanyRecordId)`，权限用 `permissionService.getMenuPermission(projectId, sysUser.getUserId(), activeCompanyRecordId)`；企业为 null 时只计算全局角色/权限。
- `CompanyContextUtil.withActiveCompany(sysUserVo.getExtensions(), activeCompanyRecordId)` 将当前企业写入登录态扩展；token 不变切换企业时原地重写。
- `getByUserName`、`getByLoginAlias`、`getByUserId`、`getByPhone`、`getByIdNumber`、`getOrSaveByThirdAccount` 共用该登录态装配。

## 接口与排查
- `POST /getByUserId` 从请求头 `ZHI_PROJECT_ID`（默认 `SecurityConstants.INNER`）取 projectId，`@RequestBody Long userId` 查用户；用户为空时返回 `JsonResult.fail("用户名或密码错误")`。
- `/getByUserId` 成功时通过 `userCompanyService.resolveDefaultCompanyRecordId(sysUser.getUserId(), null)` 解析默认企业并调用 `buildLoginUser`；单企业直接进企业，多企业未选/无成员关系为 null 只带全局角色。
- `listByUserNames`、`listByUserIds` 分别按用户名列表、用户 ID 列表批量返回用户；`listByUserGroup` 要求 `userGroup` 非空并调用 `checkUserGroup` 校验。
- 2026-12-11 排查中确认 `getByUserName` 未使用缓存、`SysUserResult` 的 dept 关联列就是 `dept_id`，因此“DEPT_ID 改动未生效是缓存导致”的简单解释不成立。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "后端认证模块",
  "name": "sysuser_login_mapping",
  "source_extraction_id": "3ba6e50bd8964700a9d4cd71d0f3eed4",
  "version": 1,
  "memory_type": "entities"
}
-->