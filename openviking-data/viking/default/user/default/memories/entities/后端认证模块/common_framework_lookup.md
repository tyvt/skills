# common-framework 用户查询链路
后端工作树 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 中 common-framework 的用户查询接口与数据源，是 C 端登录 Feign `getUserInfo`/`getByUserName` 的落点（2026-12-11 查证）。

## 查询接口与 SQL
- `SysUserMapper.xml:525-528` 的 `selectUserByUserName`：`<include refid="selectUserVo"/> where u.user_name = #{userName}`，无状态/删除标记过滤；同文件另有 `listByUserNames`（`user_name in` 列表）与 `selectUserById`（`where u.user_id = #{userId}`）。
- `SysUserController.getByUserName`（`common-framework/src/main/java/com/zhishu/system/user/controller/SysUserController.java:273-283`）：`@PostMapping("/getByUserName")`，入参 `@RequestHeader(value=RequestHeaders.ZHI_PROJECT_ID, defaultValue=SecurityConstants.INNER)` + `@RequestBody SysUser query`；查 `userService.getByUserName(query.getUserName())`，为空返回 `JsonResult.fail("用户名或密码错误")`，非空按默认企业装配 LoginUser（一人多企业：单企业直接进；多企业未选/无成员关系为 null，只带全局角色）；无鉴权门/状态过滤，直接查 `COMMON_FRAMEWORK.SYS_USER`。

## 诊断相关
- 直连请求 `/system/user/getByUserName` 返回 `STATUS=404`，body `{"timestamp":"2026-12-11T18:13:43.413+08:00","status":404,"error":"Not Found","path":"/system/user/getByUserName"}`，提示该路径不可达（疑似 context-path/端点未暴露）。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "common_framework_lookup",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "version": 3,
  "memory_type": "entities"
}
-->