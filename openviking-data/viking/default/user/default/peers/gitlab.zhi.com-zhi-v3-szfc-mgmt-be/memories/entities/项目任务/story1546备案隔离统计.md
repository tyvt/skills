# Story1546 C端 mine 深化
该任务位于苏州市房地产检测V3后端仓库，要求 C端「我的备案」按申请用户隔离并提供四态统计。

## 需求与现状
- story1546 要求 C端「我的备案」按申请用户隔离并给出四态统计；当前 `/mine` 是空壳桩，counts 全 0、list 空、total=0，对应 `LeaseContractCendController.java:137-149`。
- `currentUserId()` 依赖 `SecurityUtils.isLogin()`，mock 下恒 null；`loginByTicket` 仍为 TODO。
- `LeaseContract` 继承 `BaseApprovalDO`，已有 `applicantType`、`recordContractCode`，无 `applicantUserId`。
- `CendMineVo` 已定义 counts/list/total，QueryDto 含 pageNum/pageSize/bizState。

## 隔离设计
- 设计文档要求 `APPLICANT_USER_ID` 隔离；hop38 已用 JDBC 补 `APPLICANT_TYPE`，勿重补；`APPLICANT_USER_ID` 待补。
- 框架 `createUser` 为 userName 且 C端无登录态，隔离键为 null 时不过滤、返回全量以兼容 SSO mock。
- DB `T_LEASE_CONTRACT` 计划补可空列 `APPLICANT_USER_ID VARCHAR(64)`，走 hop38 JDBC 先例，驱动/账号从 Nacos 读取、不落盘，禁用 dbx（SQL_BLOCKED），并用 JDBC 查列存在。

## 实施落点
- `LeaseContract.java:225` 后计划加入 `private String applicantUserId;`；建档落该字段，`save()` 与 `extensionSave()` 对已有单据仅在非 null 时更新，null 保留原值。
- 建档/保存/延续登记调用 service 时传入 `currentUserId()`，落点为 `LeaseContractCendController.java:90/112/240`，mock 阶段为 null，不补 SSO 桩。
- `mine` 查询仅在 userId 非空时过滤 `applicantUserId`，bizState 非空再过滤；四态计数与分页共用同一过滤条件，沿用已有 `this.page(new Page<>(pageNum,pageSize),wrapper)` 范例并可复用 MyBatis-Plus 分页。

## 接口与验证
- `/mine` 将调用 service.mine 组装 `CendMineVo`，ItemVo 映射 leaseContractId、houseAddress、statusLabel、applicantType、applyDate、leasePeriod、recordContractCode。
- 构建命令为 `mvn -pl zhi3-presale -am -DskipTests package`，验证目标为 worktree 内 7 项编译通过；未执行时写「未执行」。
- 接口验证要求 curl 3.6 `/mine` 在无登录态下 counts 为全库四态实数、list 非空、total>0，带 bizState 筛选生效，不重跑 hop41 已完成端点。
- 前端验证要求 agent-browser 实机打开 C端 mine 页、截图落 `$env:TEMP` 带时间戳、read_image 自检、同一正文 `present` + `![验证证据](<C:/.../Temp/xxx-YYYYMMDD-HHMMSS.png>)` 内嵌、用户确认后再提交推送和禅道回写附图（免二次问），最后清产物；变化受 git 管理，回滚用 git revert，不重跑 hop38 补列、hop41 curl、hop33 build、hop24 验证门。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "项目任务",
  "name": "Story1546备案隔离统计",
  "source_extraction_id": "b0e106e8c66b4b06a87e2d9c1b42b47c",
  "version": 1,
  "memory_type": "entities"
}
-->