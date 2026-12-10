---
audit_status: valid
last_checked: 2026-11-29T10:44:54+08:00
verdict_note: zsImport/index.vue 命中 zs-import-error-dialog，导入弹窗改用 mini+自定义class 修复属实。
---
# zsDialog 无 small 尺寸修复
zsDialog 只支持 mini(616px x 60vh) 和 medium，没有 small 尺寸；误用 zs-size="small" 会移除 size limit 并拉伸 import dialog，因此改用 mini 和自定义 height styles 修复。

## 根本原因
- zsDialog 只支持 mini(616px x 60vh) 和 medium 尺寸，没有 small
- Import dialog 误用了 zs-size="small"，导致 size limit 丢失并完全拉伸

## 解决方案
- 修复为 zs-size="mini"
- 添加 custom-class="zs-import-error-dialog"，设置 height:auto; max-height:70vh
- Error list 在 max-height:320px 内滚动

## 验证与归属
- 验证：提取自 source=cursor session=9d52f4b7-89a2-4fd9-a013-65731f1b3cf7
- 文件：zhi1-web-admin/src/components/zsImport/index.vue、projectinfo/components/table.vue、utils/index.js、houseImport/components/houseTable.vue、utils/request.js、components/zsDialog/index.vue
- 项目：Xinghua property management zhi1-web-admin；code baseline：none

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "zsdialog_no_small",
  "source_extraction_id": "2df6cf0a466f49eb8a7ddc9e7c5b735d",
  "version": 1,
  "memory_type": "entities"
}
-->