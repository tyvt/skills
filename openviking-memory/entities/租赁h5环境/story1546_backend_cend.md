# Story1546 后端 C 端联调
Story1546 租赁 H5 的后端 C 端代码位置、接口设计文档、接口行为与 service 层结构。

## 代码位置
- 后端 C 端代码位于 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\`，含 `CendLoginVo.java`、`CendLoginByTicketDto.java`、`CendVerificationVo.java`、`CendMineQueryDto.java`、`CendMineItemVo.java`、`CendMineVo.java`、`CendProgressNode.java`、`CendDetailVo.java`、`CendCertificateVo.java`，及 controller 目录的 `LeaseContractCendController.java`。
- C 端接口设计文档位于 `D:\repository\苏州市房地产检测V3后端仓库\story1546-C端接口设计.md`（与 -wt-story1546-cend 工作树路径不同）。

## 接口行为（2026-12-11 核对）
- `/leaseContract/c/propertyRightVerification` 调外部 BDC 核验并建档（BIZ_STATE=0，返回 leaseContractId）。
- `/leaseContract/c/verificationInfo` 按 id 回填房源信息。
- `/leaseContract/c/save` 分步暂存并对同一 BIZ_STATE=0 单据局部 upsert。
- /leaseContract/c/detail 返回备案详情与提交申请→系统受理→区县审核→备案完成四步进度。
- `/leaseContract/c/submit` 由 `LeaseContractServiceImpl.submit(SubmitInfoDto)`（L1281）处理：id 必填（=leaseContractId）、detail 存在且 bizState=PENDING_SUBMIT；前置校验 `assertFilledForSubmit`、`checkRecordAttachments`、`verifyAndStoreBdcData`（禅道2555：提交时调不动产查验接口复核产权，无返回数据中断提交，有数据三方报文 JSON 落库供审核页【产权校验】按钮比对）；deptId 由 convertAdministrativeArea(administrativeArea) 转换；startProcessInstance 后 endTime 非 null 为单轮审批终审通过走 finishFiled，否则置 BIZ_STATE=READ_COMMITTED、APPROVE_STATE=IN_APPROVAL 并 syncChildrenState。

## Service 层（2026-12-11）
- leaseContract 后端 service 层含 coOwner（`LeaseContractCoOwnerService`/`LeaseContractCoOwnerServiceImpl`）、contract/cancel（`LeaseContractCancelService`/`LeaseContractCancelServiceImpl`）、contract/doc（`LeaseContractDocGenerateService`）、lessee（`LeaseContractLesseeService`/`LeaseContractLesseeServiceImpl`）、lessor（`LeaseContractLessorService`/`LeaseContractLessorServiceImpl`）、contract（`LeaseContractService`/`LeaseContractServiceImpl`）。

## 接口抽检与数据回填（2026-12-11）
- `POST /leaseContract/c/mine` 返回 code=200；applyDate 已按设计返回 yyyy-MM-dd（如 2026-10-12），不再带 ISO 时区。
- 历史 mock 数据 applicantType 为 null，需洗库回填或重新发起备案（发起备案→选出租人/承租人→产权核验下一步，新流程带 applicantType 且 save 写入）；2026-12-11 已在测试库执行回填脚本，详见事件「房源申请身份回填执行」。
- 回填脚本位于 cend 仓 zhi3-presale/.../manual/V3.0.0-20261211-backfill-applicant-type-mock.sql。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "story1546_backend_cend",
  "source_extraction_id": "f1d293778dd844f2bf83d82f05fb71b0",
  "version": 4,
  "memory_type": "entities"
}
-->