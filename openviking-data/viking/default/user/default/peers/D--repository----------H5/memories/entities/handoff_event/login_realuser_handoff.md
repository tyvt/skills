# 租赁H5真用户登录交接
2026-12-11 cend-login-realuser 链处于 hop27（无 maxHops，未完成不得停），目标是用真实账号密码+图形验证码登录 C 端（非生产）。

## 目标与验收
- 原始目标：真实用户账号密码+图形验证码登录 C 端（非生产）；仅生产走苏服办 SSO；mine 按 `applicant_user_id` 后端兜底隔离；删 mock；补齐前端登录页与跳转。
- 验收：`POST /leaseContract/c/user/login` 返回 200+token + build:h5 通过 + agent-browser 截图 + 用户确认 + 仅本地 commit（不推送、无禅道回写）。
- 计划文件 `D:\plan\苏州市区租赁一件事H5\session-3acf7018-dcb4-4b75-b0db-16192b2f3e06.md`（status=approved/human_confirmed=true/risk=low），approved_sha256=`cbc797514fe8e305d759a1cd8ca8b4b8492250d71b8e9597f35afd833dd017b7`，勿重审勿改 frontmatter；runtime memory（USER.md/MEMORY.md 空）与文档无冲突，以文档为准。
- 后端 worktree `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend`（勿进主仓/他人 worktree）；前端 `D:\repository\苏州市区租赁一件事H5`。

## 已完成：决定性证据（hop26，勿重做）
- Feign/查用户/验证码全排除：真实链路 `POST 127.0.0.1:9213/leaseContract/c/user/captcha`→`{clientId,imgBase64}`，再 `POST .../user/login` body `{account,password,clientId,captcha}`；[CEND-LOGIN-DEBUG] `code=200 msg=操作成功 dataNull=false`→Feign 通道正常、LoginUser 非空；登录响应 401"账号或密码错误"（非"验证码错误或已失效"，CendLoginService.java:60）证明验证码已过。
- 库中 hash 正确：门户Dameng-dev2 conn `b88a0070-0b16-4e5a-bf22-82392b8e7e70`（172.9.1.1 同 namespace）、`COMMON_FRAMEWORK.SYS_USER`、USER_ID=`2094740000000000001`、hash=`$2b$10$5u50dO0wKiFkcsT0rfULk.yXU.UpfRKqi9wtpXgNsQag0rWta2ivi`、STATUS=0/DEL_FLAG=0，python `bcrypt.checkpw(密码,hash)=True`（排除密码写错）；账号在库勿补建、凭据/面板注入已完成（隐私库 `{{ov_privacy:.../suzhou-lease-h5-local-cend-login}}`）。
- 失败唯一锁定 `CendLoginService.java:86` `SecurityUtils.matchesPassword(password.toLowerCase(), user.getPassword())`（common-utils `SecurityUtils.java:193-196` 标准 BCryptPasswordEncoder.matches）；根因＝远程 `getUserInfo` 返回 `LoginUser.getSysUser().getPassword()` 为 null/被安全过滤/非该 hash。
- 前端验证环境（hop1–22）：agent-browser 会话 `cendlogin-1febfccb2285`，登录页为启动页、3 个 textbox + 登录按钮（input[0]=账号/input[1]=密码/input[2]=验证码、img=captcha）；阻塞证据截图 `C:\Users\ADMINI~1\AppData\Local\Temp\cend-login-blocker-20261211-175458.png` 已 present 入会话。
- hop1–25 已完成勿重跑：计划三稿+plan_review pass+ask 确认、基线 build、mine 兜底、验证码服务层、JDK21 编译排除、item1–item4、前端 5 文件改动（新建 src/pages/login/index.vue；改 pages.json:10、leaseContract.js:9、request.js 401 分支、App.vue onLaunch）；`npm run build:h5` exit 0；hop25 kill 旧进程+JDK21 重编译 BUILD_EXIT=0+重启 PID=34224/9213 Started。

## 已完成（hop27 当前进度）
- 在 `CendLoginService.java` 的 user（第79行定义）后追加 `[TEMP-DEBUG hop27]` 打点：`log.warn("[CEND-LOGIN-DEBUG] remote userNull={} remote password=[REDACTED]", user == null, user == null ? null : user.getPassword())`，约第80–83行；文件已更新成功并读回验证。
- 读回确认 PID 34224 cmdline=temurin21 java.exe（`D:\sdk\apps\temurin21-jdk\21.0.13-9.0`）运行目标 jar `zhi3-presale-3.0.0-SNAPSHOT.jar`；已 kill 并启动 JDK21 后台重编译 `mvn -pl zhi3-presale -am -DskipTests package`（日志落 TEMP，后台 job `pwsh-cf10ef26f08742f5`），编译进行中（`cend-hop27-build.log` 起初 0 字节）。
- TEMP 探针资产：`cend-login-probe.ps1`（cid 取自 cend-cid.txt、password 用 base64 `Y2VuZEAyMDI2`、captcha 硬编码 `Gnmi`、POST 9213 后读 `cend-hop25-presale.log` 末 12 条 CEND-LOGIN-DEBUG）、cend-cid.txt、cend-captcha*.png；presale 日志基线 669 行。

## 待办（直接动手）
- ① 重编译完成后后台重启（Tee 捕获 stdout）、重触发登录（captcha 需重取）读远程 password 真值。
- ② 据结果修后端：若远程 password 为 null→改为从库直取 hash 比对或让 RemoteUserService/SysUserController 返回 password，评估合规性；用户 hop20 已授权"排查并修复后端登录链路"，仅改登录校验实现、不扩计划边界，直到返回 200+token。
- ③ 验证门：agent-browser 实机验证→截图落 $env:TEMP 带时间戳→read_image/analyze_image 自检→正文 present + `!验证证据` 内嵌（正斜杠/尖括号/时间戳/.png）→ask_user_question 确认→提交前删 `CendLoginService.java:73-77` 全部临时 debug log→仅本地 commit。
- ④ 若再次触顶且未完成项非空，按模板交接 hop28（不设 maxHops、勿标"最后一跳"）；新会话先回报目标与待办，声明 runtime memory 空、以文档为准。

## 关键位置与坑
- 后端 `zhi3-presale/.../service/impl/CendLoginService.java`（login 57-100/debug 80-83/比对 86）、CendCaptchaService.java、LeaseContractCendController.java；Feign RemoteUserService.java/RemoteUserFallbackFactory.java、SysUserController.java `/getByUserName`；前端 src/pages/login/index.vue（传参 31-35 行）、src/api/leaseContract.js:9-10（前缀 /leaseContract/c）、request.js:21（默认 POST）。
- presale `bootstrap.yml` active=dev；Nacos `nacos.dev.zhi.com` namespace `suzhou-shiqu-fangchanzonghe`（数据源从 Nacos 拉，可能与直连门户Dameng-dev2 不同→远程 password 可疑根因方向）；日志 $env:TEMP/cend-hop25-presale.log、cend-hop25-build.log、cend-hop27-build.log；JDK21 `D:\sdk\apps\temurin21-jdk\21.0.13-9.0`、mvn 3.9.16。
- 验证码=干扰线+大小写字母（如 Gnmi/IPEY）非算术；solve-captcha.mjs 静默无输出勿反复试，改用 pwsh 取 base64 落 $env:TEMP/*.png → read_image/analyze_image，提示词强调忽略彩色干扰线、区分大小写，报"验证码错误或已失效"需重取；密码含 @ 经 pwsh 会脱敏成 [REDACTED]，用 `[Text.Encoding]::UTF8.GetString([Convert]::FromBase64String('Y2VuZEAyMDI2'))` 或写入 TEMP .ps1（cend-login-probe.ps1/cend-cid.txt/cend-captcha*.png 可复用）。
- 改动落盘前须先 todo_write 出计划（orchestrator-gate 硬门）；`D:\plan` 宽路径 grep 必须走 orchestrate op:"full"（真实执行 pwsh），op:"tool" 仅文本加工不执行；勿补建账号、勿裸调 9211（404+网关）、勿重试 Nacos HTTP 403、勿 grep/glob 仓库根（缩到子目录/单文件带行号）、勿前台跑 >30s build（后台+日志落 TEMP+半分钟读）、长命令经编排器需绝对路径 workdir、空日志须捕获 stdout（`*>&1 | Tee-Object`）。

<!-- MEMORY_FIELDS
{
  "category": "handoff_event",
  "name": "login_realuser_handoff",
  "source_extraction_id": "9b66601b382a4a18ac68de7d1bf8473a",
  "peer_id": "D--repository----------H5",
  "version": 5,
  "memory_type": "entities"
}
-->