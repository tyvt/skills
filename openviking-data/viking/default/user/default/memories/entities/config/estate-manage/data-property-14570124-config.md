---
decision_id: estate-manage/data-property-14570124-config
source_repo: estate-manage/data-property
commit_sha: 14570124ed38b6a3ef3d4c2b1f4d817236d20cf5
created: 2026-06-26
dedup_key: config:7ff6a716e61ecb1a
memory_type: config
---

# 316【物管平台】历史数据导入，物业数据及维修资金数据导入 - 后端开发



feat(building): 添加楼幢和房屋Excel批量导入功能

- 新增BuildingExcelImportService接口及实现类，支持楼幢信息批量导入
- 新增HouseExcelImportService接口及实现类，支持房屋信息批量导入
- 在BuildingController中添加importTemplate和import接口用于楼幢导入
- 在HouseController中添加importTemplate和import接口用于房屋导入
- 实现Excel数据解析、校验和批量入库逻辑
- 添加导入模板下载功能
- 实现导入数据验证和错误反馈机制
- 新增相关领域对象如BuildingImportVo、HouseExcelImportVo等
- 添加导入常量定义和读取监听器

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->