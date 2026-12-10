# 社区模块编辑按钮权限码修复
苏住房G（zhi2-web-admin）property/community 列表页编辑按钮因缺少 permissionType，权限码被拼成 `property:community:undefined`，后按标准 editButton 写法补上 `permissionType: 'edit'` 修复。

## 权限码拼接链路
- `src/mixins/permsMixins.js:8-10`：`permsPrefix = ${moduleName}:${businessName}`；第 12-24 行 basePerms 将动作映射为 `:list/:detail/:query/:add/:edit/:remove/:submit/:approval/:export/:import`，第 18 行 edit 对应 `:edit`。
- `src/components/zs-operate-column/zs-operate-column.vue:103`：用 `moduleName:businessName:permissionType` 拼权限码并调用 checkPermission；第 15、24 行 data-testid 用 `button.permissionType || index`。
- `src/mixins/table.js:139`：标准 `editButton` 使用 `permissionType: 'edit'`。

## 问题与根因
- `src/views/property/community/index.vue:84-91` 的编辑按钮设了 `permission: true` 却未写 `permissionType`，导致 zs-operate-column.vue:103 拼出 `property:community:undefined`，权限判定失效。
- 该页 moduleName=property、businessName=community，权限前缀为 `property:community`，edit 动作正确权限码应为 `property:community:edit`。

## 修复要点
- 参照标准 editButton 给编辑按钮补 `permissionType: 'edit'`，落点为 `src/views/property/community/index.vue`。
- 属 permissionType 缺失类问题：zs-operate-column 中带 `permission: true` 的按钮必须显式写 permissionType，否则拼出 `:undefined`。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "苏住房G技术修复",
  "name": "community_edit_perm",
  "source_extraction_id": "1c5ce519016742f1aa55cc6f25bddabd",
  "version": 1,
  "memory_type": "entities"
}
-->