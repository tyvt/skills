# 租赁合同备案 C 端提交接口
该接口位于苏州市房地产检测V3后端仓库的租赁合同备案 C 端，提交端点接收通用审批提交 DTO。

## 位置与范围
- 控制器路径：`zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractCendController.java`
- 通用 DTO 路径：`common-api/src/main/java/com/zhishu/commonApi/flowable/api/domain/dto/SubmitInfoDto.java`
- 后端工作副本：`苏州市房地产检测V3后端仓库-wt-story1546-cend`
- 路由前缀：`/leaseContract/c`
- 控制器注释说明端点对齐 `story1546-C端接口设计.md` 3.1–3.11，仅支持个人，无企业或信用代码。

## 权限与提交
- 控制器不挂 `@RequiresPermissions`，从登录态取当前用户，并按 `APPLICANT_USER_ID` 隔离。
- `POST /leaseContract/c/submit` 的方法签名为 `submit(@RequestBody SubmitInfoDto dto)`。
- 提交方法调用 `leaseContractService.submit(dto)` 后返回 `JsonResult.success(true)`。
- `SubmitInfoDto` 包含 `id`、`busCode`、`path`、`deptId`、`submitTittle`、`procDefId`、`variables`、`startUserId`、`startUserName`、`oldTaskId`。
- `id` 标注 `@NotNull(message = "数据主键不能为空")`，说明为“业务数据ID”。

## 验证与归属
- 源码路径由用户在 2026-12-11 提供。
- 源码片段显示控制器注释日期为 2026-12-09，作者为 `zhishu`。
- 该实体记录的是 C 端提交接口源码状态，不等同于管理端附件上传模式。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "lease_contract_cend",
  "source_extraction_id": "a1acf5ade6e14b9794e1fd0f9e7a3bda",
  "version": 1,
  "memory_type": "entities"
}
-->