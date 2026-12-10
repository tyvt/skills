# DBX 新 ZenTao 笔记
DBX 新 ZenTao 是用于检查和回写惠山 ZenTao 记录的数据库访问路径。

## 数据库事实
- DBX 新 ZenTao 使用 MySQL；DESCRIBE 可用，而 ALL_TAB_COLUMNS 不可用。

## 查询变通方法
- 长单元格会在 200 个字符处被截断，因此需要使用 UNION ALL 分段。

<!-- MEMORY_FIELDS
{
  "category": "database_notes",
  "name": "dbx_new_zentao",
  "source_extraction_id": "748827b492384189b6c34f2f0a091299",
  "version": 1,
  "memory_type": "entities"
}
-->