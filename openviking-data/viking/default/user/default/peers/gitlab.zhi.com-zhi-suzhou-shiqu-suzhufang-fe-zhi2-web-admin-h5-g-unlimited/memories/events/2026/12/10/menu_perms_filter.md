# Summary
On 2026-12-10, the menu management search was updated to support permission-character filtering. SysMenuQueryDto gained a perms field, SysMenuController and SysMenuServiceImpl applied perms filtering, and src/views/system/menu/index.vue added a perms query parameter, input, and search handling.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: The file D:\repository\苏住房后端\common-framework\common-framework-server\src\main\java\com\zhishu\system\menu\service\impl\SysMenuServiceImpl.java has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: diff --git a/common-framework-server/src/main/java/com/zhishu/system/menu/controller/SysMenuController.java b/common-framework-server/src/main/java/com/zhishu/system/menu/controller/SysMenuController.java
index 0f23c37a..cc74a1f0 100644
--- a/common-framework-server/src/main/java/com/zhishu/system/menu/controller/SysMenuController.java
+++ b/common-framework-server/src/main/java/com/zhishu/system/menu/controller/SysMenuController.java
@@ -55,7 +55,7 @@ public class SysMenuController extends BaseController {
     public JsonResult list(
             @RequestHeader(RequestHeaders.ZHI_PROJECT_ID) String projectId,
             SysMenuQueryDto queryDto) {
-        if (queryDto.getParentId() == null && StringUtils.isBlank(queryDto.getMenuName())) {
+        if (queryDto.getParentId() == null && StringUtils.isBlank(queryDto.getMenuName()) && StringUtils.isBlank(queryDto.getPerms())) {
             queryDto.setParentId(0L); // 默认从最顶层开始
         }
         List<SysMenu> menus = menuService.listByProjectId(projectId, queryDto);
diff --git a/common-framework-server/src/main/java/com/zhishu/system/menu/domain/SysMenuQueryDto.java b/common-framework-server/src/main/java/com/zhishu/system/menu/domain/SysMenuQueryDto.java
index 19590817..0719c33c 100644
--- a/common-framework-server/src/main/java/com/zhishu/system/menu/domain/SysMenuQueryDto.java
+++ b/common-framework-server/src/main/java/com/zhishu/system/menu/domain/SysMenuQueryDto.java
@@ -29,6 +29,11 @@ public class SysMenuQueryDto {
      */
     private String menuName;

+    /**
+     * 权限字符
+     */
+    private String perms;
+
     /**
      * 类型（M目录 C菜单 F按钮）
      */
diff --git a/common-framework-server/src/main/java/com/zhishu/system/menu/service/impl/SysMenuServiceImpl.java b/common-framework-server/src/main/java/com/zhishu/system/menu/service/impl/SysMenuServiceImpl.java
index 448253d3..f39d7250 100644
--- a/common-framework-server/src/main/java/com/zhishu/system/menu/service/impl/SysMenuServiceImpl.java
+++ b/common-framework-server/src/main/java/com/zhishu/system/menu/service/impl/SysMenuServiceImpl.java
@@ -95,6 +95,7 @@ public class SysMenuServiceImpl
         }
         LambdaQueryWrapper<SysMenu> queryWrapper = new LambdaQueryWrapper<SysMenu>()
                 .like(StringUtils.isNotBlank(queryDto.getMenuName()), SysMenu::getMenuName, queryDto.getMenuName())
+                .like(StringUtils.isNotBlank(queryDto.getPerms()), SysMenu::getPerms, queryDto.getPerms())
                 .eq(StringUtils.isNotBlank(queryDto.getVisible()), SysMenu::getVisible, queryDto.getVisible())
                 .eq(StringUtils.isNotBlank(queryDto.getStatus()), SysMenu::getStatus, queryDto.getStatus())
                 .eq(StringUtils.isNotBlank(queryDto.getIfUseAuth()), SysMenu::getIfUseAuth, queryDto.getIfUseAuth())
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: diff --git a/src/views/system/menu/index.vue b/src/views/system/menu/index.vue
index bc569fbb3c..5b5635f18c 100644
--- a/src/views/system/menu/index.vue
+++ b/src/views/system/menu/index.vue
@@ -229,6 +229,7 @@ export default {
       // 查询参数
       queryParams: {
         menuName: undefined,
+        perms: undefined,
         status: undefined,
         visible: undefined

@@ -285,6 +286,15 @@ export default {
             placeholder: '请输入菜单名称'
           }

+        },
+        {
+          label: '权限字符',
+          model: 'perms',
+          type: 'input',
+          attrs: {
+            placeholder: '请输入权限字符'
+          }
+
         },
         {
           label: '显示状态',
@@ -422,7 +432,7 @@ export default {
     },
     /** 搜索按钮操作 */
     handleQuery() {
-      this.getList(this.queryParams.menuName || this.queryParams.status)
+      this.getList(this.queryParams.menuName || this.queryParams.perms || this.queryParams.status)

     },
     /** 重置按钮操作 */

<!-- MEMORY_FIELDS
{
  "event_name": "menu_perms_filter",
  "goal": "Add permission search",
  "summary": "On 2026-12-10, the menu management search was updated to support permission-character filtering. SysMenuQueryDto gained a perms field, SysMenuController and SysMenuServiceImpl applied perms filtering, and src/views/system/menu/index.vue added a perms query parameter, input, and search handling.",
  "ranges": "1,20-42,44-51",
  "source_extraction_id": "cc54e62e505b44bb80397d98358c9851",
  "version": 1,
  "memory_type": "events"
}
-->