# LeaseContractCendController 租赁合同备案 C 端模块
该模块位于苏州市房地产检测 V3 后端仓库的 Story1546 worktree，承载苏服办个人住房租赁备案 C 端接口与查询入参。

## 位置与身份
- 代码路径为 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract`，已见 `CendMineQueryDto.java` 与 `LeaseContractCendController.java`
- `CendMineQueryDto` 注释为“C端我的备案查询入参(Story1546 3.6)”，作者 `zhishu`，日期 2026-12-09，实现 `Serializable`，`serialVersionUID=1L`
- `LeaseContractCendController` 注释为“租赁合同备案-C端(Story1546 苏服办个人住房租赁备案)”，作者 `zhishu`，日期 2026-12-09

## 接口约束
- 控制器映射前缀为 `/leaseContract/c`，独立于管理端，不挂 `@RequiresPermissions`，从登录态取当前用户并按 `APPLICANT_USER_ID` 隔离
- 接口端点对齐 `story1546-C端接口设计.md` 3.1–3.11，仅支持个人用户，不支持企业或统一社会信用代码
- `currentUserId()` 通过 `SecurityUtils.isLogin()` 与 `SecurityUtils.getLoginInfo()` 获取当前用户 ID，未登录返回 `null`
- 控制器注入 `LeaseContractService`、`LeaseContractLesseeService`、`LeaseContractLessorService`、`LeaseContractCoOwnerService`

## 已见端点
- `POST /user/loginByTicket` 接收 `CendLoginByTicketDto`，返回含当前用户 ID 的 `CendLoginVo`；`TODO(B4)` 标记 ticket 校验、建/找本地用户、`TokenService.createToken` 待凭据到位后补
- `POST /propertyRightVerification` 接收 `LeaseContractVerificationDto`，设置 `applicantUserId` 后调用 `leaseContractService.propertyRightVerification`；固定个人权利人分支，不校验房屋归属发起人，并建档 `BIZ_STATE=0`
- `POST /verificationInfo` 接收 `LeaseContractIdDto`，调用 `getDetail` 后将主表落库值复制到 `CendVerificationVo` 并设置 `bizState`
- `POST /save` 接收 `LeaseContractSaveDto`，用于分步暂存/保存的 upsert，并保持 `BIZ_STATE=0`

## 查询与日志
- `CendMineQueryDto` 字段为 `pageNum`（页码，默认 1）、`pageSize`（每页条数，默认 10）、`bizState`（状态筛选：0待提交/1审核中/2已备案/驳回态）
- 2026-12-11 调试日志中，包含 `administrativeArea=8`、`obligeeCardType=0`、`obligeeCardNo=test`、`propertyOwner=x`、`idType=1`、`idNumber=110101199001011234` 的请求返回 `code=200`、`msg=操作成功`、`data=2131209960820625410`
- 同批日志中，`body={}` 返回 `code=500`、`msg=请选择行政区域`、`data=null`；`body=null` 返回 `code=1104`、`msg=请求参数格式错误或类型不匹配`、`data=null`


<!-- MEMORY_FIELDS
{
  "category": "代码模块",
  "name": "lease_contract_cend",
  "source_extraction_id": "93f071f8d2e0401bb3251b07e707651c",
  "version": 1,
  "memory_type": "entities"
}
-->