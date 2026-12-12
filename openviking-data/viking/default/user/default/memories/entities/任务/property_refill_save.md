# 续填保存与产权重新核验改造
苏州市区租赁一件事H5/后端任务链「产权核验分步暂存回填」。2026-12-12 hop10 交接至 hop11（累计等效成本 1.00M 触顶自动交接档位 1.00M、档位 mid）：三步验证①②通过、③因登录 token=null 致新单 uid=NULL、UI 列表无法出现新单；hop10 定位决定性根因为本地 auth 服务签不出 JWT（非 reload 丢 token），接续 hop11 改走 verificationInfo 直验并收尾。

## 目标与验收
- 用户原话：「第一步应核验产权信息，怎么要填合同签订日期？」「还有暂存呢，总要存的」；选定方向为后端改 /save 支持分步暂存（非前端去 /save）。
- 用户要求：暂存后返回列表页、重新发起回填暂存信息；每次都重新核验（即使数据没改），有暂存数据第一步进入就拉数据回填。
- 续填产权字段可编辑，保存/下一步均重新走 propertyRightVerification，next() 不变。
- 完成判定：三步实机验证通过（①暂存不报合同签订日期+toast 暂存成功 ②redirectTo 回列表 ③列表出现新暂存单 BIZ_STATE=0、点开回填四字段）+截图用户确认+提交推送+第4节未完成清零。

## 链状态与计划审批
- chain_id=产权核验分步暂存回填；不设 maxHops、不标「最后一跳」，终止只看未完成清空/目标达成。hop3 第70行约定触顶交接 hop=4，hop7→hop8，hop8→hop9，hop9→hop10，hop10→hop11。
- 新会话第一步：回报目标与待办、读第5节 chain 元信息，第4节非空则续接；不重做诊断1-6。hop6 交接文档 D:/plan/苏州市区租赁一件事H5/HANDOFF-CHAIN-产权核验分步暂存回填-hop6-20261212-1105.md（new_once 11:01:33）。
- 原计划 v1：approved/human_confirmed、approved_version 1、risk low、review_override false，sha256 bd533316831f8698858a0c2da45c19910128748a8a3eb4aca69d48545ebcb57b，文件 D:/plan/苏州市区租赁一件事H5/session-0978e0d2-e59c-4205-956a-bb5dfee15f7f.md；审核 PASS 78/100、0 P0、3 P1 灰区（property 分支落库接口、列表项 id 与合同/核验 id 映射、补后端分支单测覆盖空值/非 property/草稿状态/权限归属）。
- 缺陷A/B 补充计划（hop8）：2026-12-12 approved/human_confirmed、plan_review pass/84/无 P0，文件 D:/plan/苏州市区租赁一件事H5/session-9fe6267e-b2c1-47da-8eeb-5cd33ec81ec2.md，approved_sha256 ac15fcf25de0ab3ece184db1f28a57d0cd146d84fab2d2b2ec3b44e63b80f67b。缺陷A/B 偏离 v1，禁止裸改绕过 gate。

## 已完成改动与根因
- 后端 save property 分支：LeaseContractSaveDto 增 currentStep，ServiceImpl:740-748 仅非空 applicantType 时 updateById、跳过校验与租赁字段更新；非 property 分支 applicantUserId 仅 dto 非空时写（775-777）；建档 257 行 setApplicantUserId 由 Controller currentUserId() 注入，/save 不写 uid。
- H5 onMounted finally tryRefillDraft 回填；index.vue:55-65 openItem 待提交跳 propertyVerify?id=xxx；confirmSave 暂存成功改 redirectTo（原 propertyVerify.vue:200 switchTab 对非 tabBar 无效=缺陷A）。
- 缺陷B 修复：Controller currentUserId() 与 Service mine() 增已验签 JWT user_id claim 兜底。
- 诊断1：approved 计划第35行步骤5 要求 confirmSave 暂存成功 switchTab「保持现有行为」，改 redirectTo 属偏离须补计划审批。诊断2/3：DB 取证定位 currentUserId→SecurityUtils.isLogin→SecurityContextHolder.LOGIN_INFO，旧暂存单 2131579917051998209 APPLICANT_USER_ID=NULL/APPLICANT_TYPE=1/BIZ_STATE=0/APPROVE_STATE=NULL，mineBaseWrapper eq(applicantUserId) 排除 NULL 归属单。诊断4/5 五项假设（claim key/Redis key/过期校验/getUserId/请求带 token）已排除。诊断6（hop7）：根因定死 Redis miss 无 JWT claim 兜底，前端 token 链排除前端缺 token。诊断1-6 均完成不得重做。
- 空表单暂存提示「请先填写行政区域与证书编号、证件号」属必填正常。

## 构建部署与 hop9 实机验证
- 2026-12-12 缺陷修复后：H5 npm run build DONE Build complete；后端 JDK21 mvn -pl zhi3-presale -am -DskipTests package BUILD SUCCESS（4 模块全 SUCCESS）；旧 java PID 31996 停、新 PID 27548 起，9213 就绪；jar 时间戳 14:41:14 > 源码 14:38:41，jcmd 证实 PID 27548 user.dir=D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend/zhi3-presale/target、java=D:/sdk/apps/temurin21-jdk/21.0.13-9.0/bin/java.exe、user.name=Administrator，加载含修复新 jar（修复确已编译并运行）。
- 部署：FE http://localhost:8202/、gateway http://127.0.0.1:9213；登录账号/密码为 privacy 引用（hop8 已 resolve）；浏览器会话 leasefix-1febfccb2285。
- ①填全表单点暂存弹「是否暂存当前申请？」确认框、无「请填写合同签订日期」报错（核心 bug 消除 PASS），确认后 toast「暂存成功」(e24) PASS；填值：行政区域=张家港市（uni-app picker 需 eval item.click()+confirm.click() 才生效，DOM change 事件无效）、证书编号 SU-TEST-20261212-001、产权人姓名 测试产权人、证件号 320501199001011234。
- ②暂存后 uni.redirectTo 回列表：URL #/pages/leaseContract/propertyVerify → #/pages/leaseContract/index PASS（缺陷A PASS）。
- DB（dameng 连接 d4e4e9b7-06e4-4487-b8bf-4c4270255c61，表 ZHISHU_PRESALE.T_LEASE_CONTRACT）：新单 LEASE_CONTRACT_ID=2131642573041528834，CREATE_TIME=2026-12-12 14:49:28，OBLIGEE_CARD_NO=SU-TEST-20261212-001，BIZ_STATE=0，APPLICANT_USER_ID=NULL。

## 未完成与下一步（hop10 新根因，推翻 hop9 reload 假设）
- 决定性根因（token 从未签发）：CendLoginService.login()（.../service/impl/CendLoginService.java:86）调 remoteAuthService.getTokenByUsername(...).getCheckedData() 返回 null；直连 POST http://127.0.0.1:9211/security/auth/getTokenByUsername（头 from-source: inner，体登录用户名）实测 {"code":200,"msg":"<traceId>","data":null}——本地 auth 服务签不出 JWT。此前「之前读一次非空、reload 后变空」是 [REDACTED] 脱敏假象，非真的丢 token。
- 证据链：HAR C:/Users/Administrator/.agent-browser/tmp/har/har-1797059227343.har 成功登录 body 的 "token" 为 null（charcodes 110,117,108,108）；浏览器 pinia identity store token=""(len=0)、userId=2094740000000000001、userName=C*******；setLogin({token:'[REDACTED]',...}) 验证前端 store 赋值正常；/mine 等请求 authLen=0 无 Authorization→currentUserId() 无 JWT claim→新单 uid=NULL→mine() 按 applicantUserId 过滤必空。
- 已排除的旧排查（结论失效但事实仍成立）：TokenConstants.HEADER=Authorization/PREFIX="Bearer " 与前端一致、TokenService.createToken 用 getUserIdKey()→SecurityConstants.USER_ID_KEY="user_id"、JwtUtils.getUserId 读同一 claim；claim key 本身无误，问题在 token 根本没签发。
- 缺陷B 判定：uid=NULL 源于本地 auth 环境签不出 token（环境/基建问题），非代码缺陷；hop8 的 JWT claim 兜底在无 token 时无法生效，很可能代码无需再改；禁止删 mine 的 applicantUserId 过滤（破坏 Story1546 P0①隔离）。旧下一步「重登拿 token 再建单查 DB APPLICANT_USER_ID」不再适用。
- ③验证改道：UI 列表出现新单本机无法通过正常登录达成（「我的备案申请」显示 0 待提交/「没有数据哦~」，如实标注环境限制）；改用 verificationInfo(id)（LeaseContractCendController.java:159-168 仅 getDetail(dto.getId())+copyProperties，不依赖 uid）对 id=2131642573041528834 直验四字段：证书编号 SU-TEST-20261212-001、产权人 测试产权人、证件号 320501199001011234、区域 张家港市。若坚持走 UI 列表须先让 auth 能签 token（查 common-framework AuthServiceImpl.java:567 getTokenByUsername→remoteUserService.getUserInfo 为何空）。
- 状态：三步验证 ①PASS②PASS③FAIL；verificationInfo 直验未执行、截图未产出、提交推送未执行。
- 验证门与收尾：截图落 $env:TEMP 带时间戳 PNG → read_image/analyze_image 自检 → 同一正文 present + !验证证据（正斜杠+尖括号+时间戳+.png+/Temp）→ask_user_question 确认，确认前禁止提交；确认后提交推送 H5 master + 后端 worktree feature/story1546-cend（无禅道链接不回写、非免问）；最后清 TEMP 验证码图/har-1797059227343.har/构建日志/.task-state/后端 worktree _review.json，截图等用户确认后最后删。

## 硬约束
- 缺陷A/B 偏离 approved v1，禁止直接 edit/write，须先补计划审批（dsh-plan-gate 硬门）：补计划→plan_review 桥接（$json | python -m src.jsonbridge，workdir=D:/dsh/langgraph-orchestrator，先确认目录存在）→人工确认→回填 sha256/human_confirmed。
- 缺陷B 只走 JWT 已验签 claim 兜底，不依赖 Redis 命中、不回退 tokenType/claim key；禁止删除 mine 的 applicantUserId 过滤（破坏 Story1546 P0①隔离、放行 17 行 NULL applicantType 单据）；禁止无 token 原生 fetch 调 mine、禁止整读 1989 行后端 service。
- 前端验证门顺序截图展示→用户确认→提交推送→最后删图，截图未出/用户未确认前禁止提交推送。
- 提交推送 H5 master + 后端 worktree D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend（分支 feature/story1546-cend），勿动 dev 主检出；无禅道链接不回写且本链非免问；后端重编前停占用 jar 的 java 进程并用 JDK21。
- 过程产物清零：TEMP 验证码图/日志/.task-state、后端 worktree 残留 _review.json。验证环境配置/构建排查/验证码识别/脱敏读取/PowerShell 坑/关键文件锚点见「苏州租赁H5本地验证环境」实体。

<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "property_refill_save",
  "source_extraction_id": "3fe4ec6aa24a443c95fb4f6b2baeec57",
  "version": 13,
  "memory_type": "entities"
}
-->