# 备案要件 busCode 解析（苏州V3）
苏州市房地产监测V3 的 `companyRecord.js` 集中定义了备案/变更执照要件与基本信息页的 busCode 解析，以及 B 端机构基本信息内联变更路由判定。

## 执照要件 busCode 解析
- `resolveLicenseAppendixBusCode(route)`：`route` 为空返回 `LICENSE_BUS_CODE`；优先取路由 meta（含 matched 父级）的 `busCode` 并字符串化。
- 无 meta busCode 时，用 `getRouteMetaValue(route, 'filePath')` 生成候选路径（`/change/detail`→`/change/index`、`/detail`→`/index`、原路径），逐个用 `findRouterByFilePath(path)?.meta?.busCode` 回退。
- 再遍历 `LICENSE_APPENDIX_MENU_FILE_PATHS` 取菜单 meta 的 busCode；全部未命中则回退 `LICENSE_BUS_CODE`。
- `LICENSE_APPENDIX_MENU_FILE_PATHS` 含 8 个详情 filePath：`company/companyRecordAgency/detail`、`company/companyRecordAgency/change/detail`、`company/companyManagement/develop/detail`、`company/companyManagement/property/detail`、`company/companyManagement/companyBasicInfo/detail`、`toB/agencyRecord/detail`、`toB/agencyEntryNetwork/detail`、`toB/companyRecord/detail`。

## 备案与基本信息 busCode
- `resolveDeveloperRecordAppendixBusCode()` 固定返回 `DEVELOPER_REGISTER_APPENDIX_BUS_CODE`（与开发企业入网注册一致）。
- `resolveAgencyRecordAppendixBusCode(route, organType)` 先 `resolveOrganType`，再返回 `resolveInstitutionRegisterAppendixBusCode(resolvedOrganType)`；备案/变更要件与机构入网一致，勿用菜单 meta 的 busCode（如 `jgjbxx`），基本信息查看页用专用 busCode。
- `resolveAgencyBasicInfoAppendixBusCode(route, organType)` 对 `ORGAN_TYPE_LEASE` 返回 `LEASE_BASIC_INFO_APPENDIX_BUS_CODE`，否则返回 `AGENCY_BASIC_INFO_APPENDIX_BUS_CODE`（固定，不复用入网注册 busCode）。

## 内联变更路由判定
- `AGENCY_RECORD_INLINE_CHANGE_FILE_PATHS` 含 `toB/agencyRecord/detail`、`zljg/companyRecord/detail`、`zljg/agencyRecord/detail`，用于 B 端机构基本信息+本页内变更（勿跳转其它域菜单）。
- `isAgencyRecordInlineChangeFilePath(filePath)` 以 `filePath` 为空返回 `false` 开始判定是否属于内联变更路径（源码片段在此处截断）。

## 验证与归属
- 所属项目：苏州市房地产监测V3
- 来源文件：`D:/repository/苏州市房地产监测V3/zhi2-web-admin/src/api/company/companyRecord.js`
- 会话时间：2026-12-10


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "record_appendix_buscode",
  "source_extraction_id": "37b1b846a4ea4c8b9450818b318826b0",
  "version": 1,
  "memory_type": "entities"
}
-->