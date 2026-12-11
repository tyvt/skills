# listMixins 列表页基础跳转实现
zhi2-web-admin 的 src/mixins/listMixins.js 提供列表页新增、详情、编辑的标准跳转方法，通过 formMode query 参数区分模式。

## 跳转方法
- handleAdd() 直接 push `${this.$route.path}/add`，query 带 formMode='add'；如需带参数须在页面重写。
- handleView(row) 先校验 row、primaryKey 及 row[primaryKey] 非空，异常时提示「参数异常，无法跳转详情页」并 return；通过后 push `${this.$route.path}/${row[primaryKey]}`，query formMode='view'。
- handleUpdate(row) 校验同上，异常提示「参数异常，无法跳转编辑页」；通过后 push 同路径模板，query formMode='edit'。
- 错误提示优先用 this.$message?.error?.()，不可用回退 console.error()。

## 路由路径工具
- 同仓工具函数 getRouterPathByFilePath(filePath) 与 getRouterPathByFilePathNew(filePath)（约 L169/L179）按文件路径解析路由 path；既有记录显示 getRouterPathByFilePath 位于 src/utils/ruoyi.js。
- 约 L431 注释说明按当前用户已授权工单详情菜单重建 path，避免跳转落入 404「页面未授权或不存在」。

## 归属
- 涉及文件：zhi2-web-admin/src/mixins/listMixins.js、同仓路由路径工具文件
- 所属项目：苏住房G

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "list_mixins_navigation",
  "source_extraction_id": "478a897917fc44bc854c42215fbbed71",
  "version": 1,
  "memory_type": "entities"
}
-->