# 租赁合同附件上传后端接口与配置
story1546 C端租赁合同附件上传的后端接口、配置查询规则与 AppendixConfig 实体字段。

## 上传接口
- `AppendixController.java:34` 类路径 `@RequestMapping("/file/appendix")`；`:170 @PostMapping("/upload")` 为登录态上传、`:182 @PostMapping("/uploadAnonymous")` 为免登录上传（需网关白名单放行）；交接中"无上传接口"的前提错误
- 上传入参 `@RequestParam("file") MultipartFile` + `AppendixUploadParam`（busId/appendixConfigId/busCode 三个 `@NotBlank`），返回 `AppendixVo`（含 appendixId）
- `AppendixConfigController.java:34 @RequestMapping("/file/appendixConfig")`；`:63 @PostMapping("/listByBusCode")` 入参 `@RequestBody String busCode`（裸 JSON 字符串如 `"zlhtba"`）；`:52 @PostMapping("/listByBusCodeAndParam")` 用 `@RequestParam busCode,param`
- 配置查询未带登录 token 时返回 500 服务器异常，须带 token（此前 400/500 是缺 token，非接口不存在）；后端注释 `LeaseContractController.java:35`「要件附件上传/查询/删除由前端直接调用 common-framework 的 t_appendix 服务」
- `LeaseContractSaveDto.java:87`「前端先调 t_appendix 上传拿到 appendixIds 再随单据提交挂载，busCode=zlhtba」；busCode=`zlhtba`，sub-code：`zlhtba_djbasqs`（登记备案申请书，恒必传）、`zlhtba_zcglwts`（资产管理委托书）、`zlhtba_gyrtyczzm`（共有人同意出租证明）

## AppendixConfig 实体字段
- 承载 `zlhtba_djbasqs` 的字段是 `appendixConfigCode`（非计划中写的 `configCode`），主键是 `appendixConfigId`（2026-12-11 读实体确认）
- 实体路径 `D:\repository\苏住房后端\common-framework\common-framework-server\src\main\java\com\zhishu\file\appendixConfig\domain\AppendixConfig.java`；estate-manage 同类路径亦存在

## 关联记录
- 网关与端口现状见 `lease_h5_gateway`；前端请求层改造见 `appendix_upload_frontend`。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5后端接口",
  "name": "appendix_upload_backend",
  "source_extraction_id": "bc6cca1039d6453bb031d86701d4a66d",
  "version": 1,
  "memory_type": "entities"
}
-->