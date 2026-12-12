# Story1546 后端 C 端代码位置
Story1546 租赁 H5 的后端 C 端代码目录、接口设计文档位置、登录 DTO/VO 与 service 层结构。

## 代码与文档
- 后端 C 端代码位于 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\`，含 `CendLoginVo.java`、`CendLoginByTicketDto.java`、`CendVerificationVo.java`、`CendMineQueryDto.java`、`CendMineItemVo.java`、`CendMineVo.java`、`CendProgressNode.java`、`CendDetailVo.java`、`CendCertificateVo.java` 和 controller 目录 `LeaseContractCendController.java`。
- C 端接口设计文档位于 `D:\repository\苏州市房地产检测V3后端仓库\story1546-C端接口设计.md`，与 `-wt-story1546-cend` 工作树路径不同。

## 登录类
- `CendLoginVo.java`（@date 2026-12-09，C端登录返回/苏服办个人用户）字段：`token` 本地访问令牌、`userId` 本地用户ID、`userName` 脱敏姓名、`idNumberMask` 脱敏证件号。
- `CendLoginByTicketDto.java`（@date 2026-12-09，C端苏服办 ticket 登录入参）字段：`ticket` 苏服办SSO票据（required=true）、`source` 来源标识（固定LEASE）。

## Service 层
- service 层含 coOwner（LeaseContractCoOwnerService/Impl）、contract/cancel（LeaseContractCancelService/Impl）、contract/doc（LeaseContractDocGenerateService）、lessee（LeaseContractLesseeService/Impl）、lessor（LeaseContractLessorService/Impl）、contract（LeaseContractService/Impl）。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "story1546_backend_cend",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 9,
  "memory_type": "entities"
}
-->