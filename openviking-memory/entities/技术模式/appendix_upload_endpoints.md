# AppendixController 后端附件接口
控制层类 `AppendixController` 位于 `com.zhishu.file.appendix.controller`，类级路径为 `@RequestMapping("/file/appendix")`。

## 接口路径
- 通用上传完整路径为 `POST /file/appendix/upload`
- 匿名上传完整路径为 `POST /file/appendix/uploadAnonymous`
- 匿名删除完整路径为 `POST /file/appendix/deleteAnonymous`，方法 `deleteByIds(@RequestBody AppendixOperationVo appendixOperationVo)` 返回 `JsonResult<Integer>`，内部调用 `appendixService.deleteByIdsAnonymous(...)`；`@Log(title = "附件管理", businessType = BusinessType.DELETE)`；注释说明免登录、企业注册等匿名场景专用，需在网关白名单 `security.ignore.whites` 放行 `/file/appendix/deleteAnonymous`
- MinIO 鉴权改造·变更包二：匿名删除仅允许删除 bus_id 为空（未绑定）或 bus_code 在 `file.anonymous-delete.bus-codes` 白名单内的附件，其余一律拒绝（匿名任意删除洞收口）
- `@PostMapping("/list")` 对应 `list(@RequestBody AppendixRequestVo requestVo)`，返回 `JsonResult<List<AppendixVo>>`
- `getById(@RequestBody Long id)` 通过 `BeanUtil.toBean(appendixService.getById(id), AppendixSimplifiedVo.class)` 返回 `JsonResult<AppendixSimplifiedVo>`
- `@PostMapping("/listByAppendixConfigIdAndBusIdAndBusCode")` 接收 `appendixConfigId`、`busId`、`busCode` 查询附件
- 查询接口片段还包括 `/listAppendixSimplifiedByBusIdAndBusCode`、`/listAppendixPackage`、`/listAppendixPackageByBusIds`、`/listAppendixPackageSimplified`

- 附件配置控制器 `AppendixConfigController` 类路径 `@RequestMapping("/file/appendixConfig")`，提供 `/page`、`/listByBusCodeAndParam`、`/listByBusCode`、`/detail`、`/add`、`/update`、`/export`；可按 busCode 查配置以取得 appendixConfigId。
- `/listByBusCode` 签名为 `listByBusCode(@RequestBody String busCode)`，入参是裸字符串 body，返回 `JsonResult<List<AppendixConfig>>`（结果含 `appendixConfigId`）；`/listByBusCodeAndParam` 用 `@RequestParam(value = "busCode",required = false) String busCode` 与 `@RequestParam(value = "param",required = false) String param`；`/page` 入参为 `AppendixConfigPageQuery`。
- `AppendixConfigVo` 字段含：`appendixConfigId`(Long)、`busCode`、`appendixConfigName`、`fileType`、`fileMaxAmount`、`uploadState`、`fileMaxSize` 等。

## 上传方法
- `upload(@RequestParam("file") MultipartFile file, AppendixUploadParam param) throws Exception` 返回 `JsonResult<AppendixVo>`
- `AppendixService.upload(MultipartFile file, AppendixUploadParam param)` 返回 `AppendixVo`
- `AppendixServiceImpl.upload(...)` 调用 `doUpload(file, appendixUploadParam, true)`
- `uploadAnonymous(@RequestParam("file") MultipartFile file, AppendixUploadParam param) throws Exception` 返回 `JsonResult<AppendixVo>`
- `AppendixService` 与 `AppendixServiceImpl` 均提供 `uploadAnonymous(MultipartFile file, AppendixUploadParam param)` 方法

- `AppendixUploadParam` 必填字段：`busId`(业务单据id)、`appendixConfigId`(附件配置id)、`busCode`(业务编码)，均带 `@NotBlank`；可选字段：`version`、`dirVersionId`、`companyId`、`projectId`、`buildingId`、`unitId`、`roomId`、`remark`。
- `AppendixVo` 字段：`appendixConfigId`、`appendixConfigName`、`appendixId`、`busId`、`busCode`、`fileName`、`fileType`、`fileSize`、`fileSite`、`fileThumbnailSite`、`createUser`、`createTime`、`updateUser`、`updateTime`、`remark`、`previewTicket`
- 上传接口返回的附件主键字段名是 `appendixId`，不是 `id`（前端取上传结果须用 appendixId）

## 行为与约束
- 代码注释说明匿名上传校验逻辑与 `upload` 完全一致，仅未登录时创建人存 `null`
- 代码注释说明需在网关白名单 `security.ignore.whites` 放行 `/file/appendix/uploadAnonymous`
- 控制器注入 `AppendixService` 和 `AppendixConfigService`
- 相关代码使用 `org.springframework.web.multipart.MultipartFile`

## 来源与归属
- 来源路径：`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-framework\src\main\java\com\zhishu\file\appendix\controller\AppendixController.java`
- 相关服务文件：`AppendixService.java`、`AppendixServiceImpl.java`
- `AppendixServiceImpl.java` 片段位于第 474-487 行附近
- 用户展示该后端代码用于确认存在通用附件上传接口

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "appendix_upload_endpoints",
  "source_extraction_id": "b0fa018feeee4fc6b466a4367b2a64b8",
  "version": 3,
  "memory_type": "entities"
}
-->