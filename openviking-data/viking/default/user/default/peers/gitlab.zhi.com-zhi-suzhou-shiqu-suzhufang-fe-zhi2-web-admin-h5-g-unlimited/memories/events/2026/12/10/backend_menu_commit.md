# Summary
On 2026-12-10, `common-framework` commit `474a6cc0` (`feat(menu): SysMenu查询支持perms权限字符搜索`) added backend SysMenu perms search using exactly `SysMenuController.java`, `SysMenuQueryDto.java`, and `SysMenuServiceImpl.java`; `SysMsgListVo.java` and `bootstrap.yml` were excluded.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 已切到 suzhufang-dev，5 个改动完整携带。只 add 3 个目标文件（排除 SysMsgListVo.java / bootstrap.yml），提交前先确认 git diff 内容正确。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: === 3目标文件 diff 摘要 ===
 .../java/com/zhishu/system/menu/controller/SysMenuController.java    | 2 +-
 .../src/main/java/com/zhishu/system/menu/domain/SysMenuQueryDto.java | 5 +++++
 .../java/com/zhishu/system/menu/service/impl/SysMenuServiceImpl.java | 1 +
 3 files changed, 7 insertions(+), 1 deletion(-)
=== perms 关键字确认 ===

+        if (queryDto.getParentId() == null && StringUtils.isBlank(queryDto.getMenuName()) && StringUtils.isBlank(query
Dto.getPerms())) {
+    private String perms;
+                .like(StringUtils.isNotBlank(queryDto.getPerms()), SysMenu::getPerms, queryDto.getPerms())
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: diff 正确（Controller 兜底、DTO perms 字段、Service like 查询）。提交 3 个目标文件到 suzhufang-dev。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: === 暂存区确认(应只有3目标文件) ===
common-framework-server/src/main/java/com/zhishu/system/menu/controller/SysMenuController.java
common-framework-server/src/main/java/com/zhishu/system/menu/domain/SysMenuQueryDto.java
common-framework-server/src/main/java/com/zhishu/system/menu/service/impl/SysMenuServiceImpl.java
[develop/v2.6.2-suzhufang-dev 474a6cc0] feat(menu): SysMenu查询支持perms权限字符搜索
 3 files changed, 7 insertions(+), 1 deletion(-)
COMMIT_EXIT=0
=== 提交SHA ===
474a6cc0
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 暂存区只有 3 目标文件，非目标 2 文件未纳入。提交完成（474a6cc0）。现在推送 suzhufang-dev 前查 ahead/behind。

<!-- MEMORY_FIELDS
{
  "event_name": "backend_menu_commit",
  "goal": "Record backend menu commit",
  "summary": "On 2026-12-10, `common-framework` commit `474a6cc0` (`feat(menu): SysMenu查询支持perms权限字符搜索`) added backend SysMenu perms search using exactly `SysMenuController.java`, `SysMenuQueryDto.java`, and `SysMenuServiceImpl.java`; `SysMsgListVo.java` and `bootstrap.yml` were excluded.",
  "ranges": "46-56",
  "source_extraction_id": "8d48c9ec5c6648e98d6d5fbefa6d5972",
  "version": 1,
  "memory_type": "events"
}
-->