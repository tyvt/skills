# 租赁H5 C端登录改造（cend-login-realuser）
苏州市区租赁一件事H5 项目 C 端非生产登录与 mine 数据隔离改造的既定方案、审核必改要求、技术锚点与工程约束（hop2，2026-12-11 交接）。

## 既定方案与决策
- 用户已确认且不可推翻：非生产环境用账号密码+图形验证码登录，仅生产环境用苏服办 SSO，不要再问登录方式。
- 增量计划已审批通过：status=approved、human_confirmed=true、risk=low、review_override=false、approved_sha256=cbc797514fe8e305d759a1cd8ca8b4b8492250d71b8e9597f35afd833dd017b7、session=session-3acf7018-dcb4-4b75-b0db-16192b2f3e06、title=C端非生产账号密码+验证码登录与生产SSO分流、真实用户mine隔离。
- 前端补登录页与跳转逻辑；登录接口账号密码需校验图形验证码，登录前无 uid，验证码 Redis 键需改为一次性 clientId/uuid。
- C 端 mine 列表按 applicant_user_id 隔离；用户否决「洗数据」路线，勿向 APPLICANT_TYPE 为 NULL 的 17 行补值。
- 提交方式=仅本地 commit（不推送）；本任务非禅道单，无回写。
- 验收口径：非生产账号密码+验证码登录、真实用户可登录、mine 按 applicant_user_id 隔离、mock 删除、前端登录页与跳转、build:h5 通过+agent-browser 截图+用户确认后本地 commit。

## 审核必改要求
- P0①：后端 mine() 隔离兜底——从登录态 token 取 applicantUserId，为 null 返空/401，明确列出 mine 文件改动（不只是前端列表筛选）。
- P0②：为 /user/login 加环境开关/profile，生产直接 404/403 防绕过 SSO-only；定义真实测试用户如何建；处理接口未登录即可访问账号密码登录的问题。
- P1③：补苏服办票据校验清单（票据来源/校验接口/公钥或验签/用户映射），确保生产 SSO 能落真实数据。

## 技术锚点
- 后端登录空壳 LeaseContractCendController.java:65-85（currentUserId 依赖 SecurityUtils.isLogin）、:90-119（loginByTicket TODO）；隔离 LeaseContractServiceImpl.java:256(save)、1884-1938(mine)、1940-1949(mineBaseWrapper，:1942 null 不过滤为根因)。
- 可复用设施 common-framework ctAuth/controller/CtAuthController.java:34-64（loginOrSign/justLogin）、ctAuth/service/CtAuthPictureCodeService.java:11、impl/CtAuthPictureCodeServiceImpl.java:31-47（Redis 键 CT_PICTURE_CODE+userId）。
- 前端 src/pages.json:9-22（待加 login 路由/启动页）、src/pages/leaseContract/index.vue、src/stores/identity.js:4-18、draft.js、src/api/request.js:11-18（authHeader 已具备）、src/api/leaseContract.js:9（loginByTicket 空壳）、src/App.vue:4-6（待加鉴权跳转）。
- 环境：网关 9213（非 8080）、注册表 key=suzhou-lease-h5、token header=Authorization: Bearer、前端 token 只放 identity store。
- 仓库：后端 worktree D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend（只在此改）；前端新仓 D:/repository/苏州市区租赁一件事H5（当前目录，已 git init）。

## 工程约束与坑
- 计划审批硬门：改代码前出增量 md 计划→plan_review→用户确认→回填 approved_sha256；新改动重送审，被 reject 须按 issues 修订重送；计划目录 D:/plan/苏州市区租赁一件事H5/。
- 前端验证门（P0）：UI 完成后 agent-browser 实机验证+$env:TEMP 时间戳截图+read_image 自检+用户确认后才 commit。
- 工具坑：op:full execution 本机 INVALID_EXECUTION、dsh-explore 子代理派发失败；git 根/大目录 grep/glob 被 orchestrator-gate 拦，须缩到单文件/单模块或用 pwsh 精确路径；pwsh Get-ChildItem -Recurse -Filter + Select-String 对已知子目录可用；编辑计划 md 前 edit-preflight 校验 old_string 须命中盘上真实文本（脱敏行先 grep -n 取真值再局部 read），否则报 FS_EDIT_NOT_FOUND（曾把「建/找本地用户」误写成「建/找用户」被拦）。
- 数据坑：DB 列名 CHANNEL（非 CHANEL）、无 APPLY_DATE（用 CREATE_TIME）、APPLICANT_TYPE VARCHAR(128 BYTE)；上次 mock 回填脚本已执行 10 行勿重跑。
- 其他：nginx conf 标 AUTO-GENERATED，手改须同步 gen 脚本模板+注册表且 upsert 带全字段；附件页 hash 路由 http://127.0.0.1:8202/#/pages/leaseContract/stepAnnex；实施前须先跑基线 build（计划已审批通过但尚未改代码/未 build/无截图）。

<!-- MEMORY_FIELDS
{
  "category": "登录改造方案",
  "name": "cend_login_realuser",
  "source_extraction_id": "4d6ccbc3124b454592c7ac1e5cf9bec3",
  "version": 3,
  "memory_type": "entities"
}
-->