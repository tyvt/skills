# HANDOFF-CHAIN-story1546-fe-be-dev-hop35（实体记录）
2026-12-09 读取的 story1546 C 端租赁前后端同步任务 hop35 九节交接文档，核心是证伪 token 卡点并定位 3.3/3.5/3.10 的 500 为 DB 缺列。

## 链路与触发
- 路径 `D:/plan/苏州市房地产检测V3后端仓库/HANDOFF-CHAIN-story1546-fe-be-dev-hop35-20261209-1812.md`，revision=2c546e7a1fb514deef40761250e1accb3e10c79d64271c63891449091b14862f、15517 字节、90 行；前序 hop34；本文件自包含续接信息。
- chain_id=story1546-fe-be-dev、hop=35；成本交接（会话等效成本 162k>150k，含 cache 重读，另有 0 步没有用量；上跳另有单步未命中 11k 极高提示）；hop35 全程只读诊断（curl 实调 + 日志 grep + 源码 read），无进行中 commit/build/验证门/ask。
- 不设 maxHops（AGENTS.md P0 + hop14–34 沿用）：终止只看第 4 节清空 + 第 9 节目标达成，再次触顶照排 hop36；交接 prompt 禁带 maxHops。
- 原始目标（用户原话逐字）：同步开始前后端开发；验收＝后端 7 项编译通过 ✅ + 前端 12 页验证门 ✅（hop24 已过，相似度 95/97/98、navbar 默认栏）+ 3.1–3.11 联调通；残余＝跑通 3.1–3.11 实测 + 提交 + 回写。

## hop35 关键结论（勿重做）
- 证伪「token 卡点」：hop34「必须先拿合法 token 才能联调」错误；`src/api/request.js:8-30` 只带 Content-Type 不带 Authorization，C 端 controller 不校验登录（仅 `LeaseContractCendController.java:64-71 currentUserId()` 读登录态，3.1 loginByTicket 是桩、:83 TODO）；直连 9213 的 3.1/3.6/3.9 均 HTTP 200/code 200。结论：不要再找 auth 服务/token。
- 3.1–3.11 全端点直连实测（均到达 controller，服务/路由/部署全通）：200＝3.1 loginByTicket、3.6 mine、3.9 coOwner/list；400 业务校验（正常，非空壳）＝3.2 请选择行政区域、3.4 主数据ID不能为空请先完成产权核验、3.7 请选择一条备案单据、3.8 lessee/lessor 租赁合同信息ID不能为空(code 1101)、3.11 延续登记来源单据不能为空；500＝3.3 verificationInfo、3.5 detail、3.10 certificate。
- 500 根因＝DB 缺列（非 token/代码逻辑）：日志 `D:/root/logs/zhi2/zhi3-presale/application.log:1116-1126` 报 DataIntegrityViolationException / `dm.jdbc.driver.DMException: 第1 行附近出现错误: 无效的列名[APPLICANT_TYPE]`；出错 SQL 为 `LeaseContractMapper.selectById` 查 `t_lease_contract`（:1120-1122 SELECT 含 applicant_type），调用链 `LeaseContractServiceImpl.getDetail(LeaseContractServiceImpl.java:1218)` 为 3.3/3.5/3.10 共用；story1546 代码已加 applicant_type 映射，但达梦表 `t_lease_contract` 未加 APPLICANT_TYPE 列。
- 服务存活复核：netstat 9213(PID 21976 presale)/8080(PID 29508 gateway)/8202(PID 30760 nginx)/8848(Nacos) 全 LISTENING；presale 命令行 `java -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar`。
- jar 分布取证：主仓有 `common-framework/target/common-framework-3.0.0-SNAPSHOT.jar`（含 CommonFrameworkApplication + AuthController，可独立跑 auth 服务），worktree 仅 common-api/common-utils/zhi3-presale 三个 jar；已证无需 token，此方向仅备查勿再投入。

## 未完成（按优先级）
- P0 补达梦列打通 3.3/3.5/3.10 的 500：先用 DBX 只读查 `t_lease_contract` 列（USER_TAB_COLUMNS）确认 APPLICANT_TYPE 缺失及类型；再定 DDL 加列（`ALTER TABLE t_lease_contract ADD applicant_type VARCHAR2(...)`）还是修映射（LeaseContractVo/Mapper XML 的 applicant_type）；用户四项确认含 applicantType=先查库；改 DB 越权/高风险，动手前 ask_user_question 确认，修后带真实合同 id 重测到 200。
- P1 真实 payload 跑通 3.1–3.11：400 是空 payload 的业务校验非缺陷；需真实数据串（3.2 产权核验拿 id → 3.4 save → 3.5 detail → … → 3.11）解 index「请求失败」；3.2 需行政区域等必填参数（见 DTO 与 `story1546-C端接口设计.md`）。
- P2 C 端 mine/进度节点深化 + 提交 + 回写禅道附图：后端 worktree `feature/story1546-cend` + 前端新仓 `D:/repository/苏州市区租赁一件事H5`；禅道任务免二次问（用户确认通过＝提交推送+回写都做，除非明示暂不提交）；若新增 UI 接线按验证门出图→用户确认→提交/回写→最后清产物；未完成非空且再触顶则交接 hop36。

## 约束、锚点与坑
- 用户四项确认（不可推翻）：scope=前后端同步；后端分支=feature/story1546-cend 基于 dev HEAD 3fa8caf0a1ef；applicantType=先查库；SSO=先 mock 后补。用户返工确认：全 12 页、设计稿 100% 还原、截图相似度对比、逐页重做后重验；已否决骨架方案；navbar 用 uni-app 默认栏（hop17 已删净）。
- 验证/部署：视口 390×844（hop19）、mock 相似度 hop24 已过；前端验证门 P0＝截图→自检→正文 present+正斜杠内嵌→用户确认→才提交/回写→最后清产物，图确认前禁删；port 8202、C 端后端直连 9213（.env VITE_BASE_API），禁绕过面板直改 nginx；dsh-plan-gate 代码落地前先 todo_write，计划已 approved+human_confirmed 无需重审。
- 文件锚点：前端 API `D:/repository/苏州市区租赁一件事H5/src/api/leaseContract.js`（:7 `const P='/leaseContract/c'`、:9-17 各接口、:19-34 lessee/lessor/coOwner）、`src/api/request.js:6`；500 锚点 `LeaseContractServiceImpl.java:1217-1218 getDetail`；表字段 `t_lease_contract.applicant_type`（达梦缺列，查列用 USER_TAB_COLUMNS）；登录控制器 `AuthController.java:28 @RequestMapping("/security/auth")`（worktree 未打进 presale jar，仅备查）；网关路由 Nacos data-id `common-gateway.yml` namespace `suzhou-shiqu-fangchanzonghe` presale route 44–49 行 Path=/v3.0/presale/**+StripPrefix=1（未改）。
- 12 页路由：index/selectIdentity/propertyVerify/stepHouseInfo/stepLeaser/stepTenantry/stepAnnex/detailLeaser/detailTenantry/certificate/addPersonInfo/repeatRecord；hash `http://127.0.0.1:8202/#/pages/leaseContract/<page>`；设计稿根 `C:/Users/Administrator/Downloads/C端租赁/C端租赁/{1,2,3,4,5,_1.._12}/code.html`（`_7` 412KB 勿整读）。
- 坑（勿重做）：勿再找 auth 服务/token；500 日志真凶在 application.log（非 worktree LOG_PATH_IS_UNDEFINED 空文件），error.log 多为 2026-10-25 seata 连不上 192.168.1.110:18091 旧噪声忽略；空 payload 400 勿判缺陷/勿改代码，联调用真实 payload；grep 定位+read offset/limit 勿全仓整读；勿重跑 hop35 token 证伪/全端点实测/500 定位、hop34 build/服务/token 诊断、hop33 重编重启/env 改 9213、hop32 网关与 C 端控制器、hop31 服务/build、hop30 面板/Nacos、hop29/28 接线、验证门用户确认、后端编译、G1/G2、hop10–13、hop18–24；否决项：单位承租/出租、统一社会信用代码、房屋归属发起人校验、企业档案分支、管理端接口改动、`_9` 单位页。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "tech_doc",
  "name": "story1546_handoff_hop35",
  "source_extraction_id": "483fa8a267de4c54b69473b2d6b74fa2",
  "version": 1,
  "memory_type": "entities"
}
-->