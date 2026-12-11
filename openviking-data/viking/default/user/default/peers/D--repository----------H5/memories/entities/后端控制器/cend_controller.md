# LeaseContractCendController
`LeaseContractCendController` 是 Story1546 租赁合同备案 C 端控制器，使用 `/leaseContract/c` 前缀并只支持个人备案。

## 定位
- 位于 `com.zhishu.presale.leaseContract.contract.controller`，文件为 `zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractCendController.java`。
- 注释说明为“租赁合同备案-C端(Story1546 苏服办个人住房租赁备案)”，独立于管理端前缀 `/leaseContract/c`。
- 不挂 `@RequiresPermissions`；从登录态取当前用户，并按 `APPLICANT_USER_ID` 隔离。
- 端点对齐 `story1546-C端接口设计.md` 3.1–3.11；仅支持个人（无企业/信用代码）。
- `@author zhishu`，`@date 2026-12-09`。

## 可见依赖
- 已见 imports 包括 IPage、LoginInfo、SecurityUtils、BaseController、JsonResult、SubmitInfoDto 与多个 leaseContract 相关 DTO/VO/service。
- 已见 imports 包括 coOwner、lessee、lessor 相关批量保存/删除/分页/查询 DTO，以及 `LeaseContractService`、`LeaseContractCoOwnerService`、`LeaseContractLesseeService`、`LeaseContractLessorService`。
- 已见 imports 包括 `org.springframework.beans.BeanUtils`、`Autowired`、`Validated`、`PostMapping`、`RequestBody`、`RequestMapping`、`RestController`。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "后端控制器",
  "name": "cend_controller",
  "source_extraction_id": "ea52cbe9592749cb95a9c506d17e9373",
  "version": 1,
  "memory_type": "entities"
}
-->