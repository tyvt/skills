# C端真实用户登录联调链（cend-login-realuser）
该链从 hop1 延续，2026-12-11 到 hop26，目标是用真实用户打通 C 端登录并按登录用户 ID 隔离列表，当前阻塞在后端登录返回失败待取证。

## 目标与提交约束
- 原始目标：C 端列表按登录用户 applicant_user_id 隔离（后端兜底、applicantType=Null 不误显示）；补账号密码+图形验证码登录页（仅生产用苏服办 SSO）；删除 mock；用真实用户测试。
- 提交方式锁定：仅本地 commit，不推送、无禅道回写。
- 交接文档为唯一事实源，runtime memory（USER.md/MEMORY.md）为空无冲突；chain_id=cend-login-realuser，hop25→hop26，无 maxHops，未完成不得停。
- 计划三稿+plan_review pass+人工确认已过（approved_sha256=cbc7975…，勿重审勿改）；mine 兜底、验证码服务层、前端 5 文件改动、build:h5 exit 0 已完成。

## 决定性证据与关键文件
- 待办：先取验证码 clientId+captcha，触发 POST /leaseContract/c/user/login，从 $env:TEMP/cend-hop25-presale.log 读 [CEND-LOGIN-DEBUG] 的 code/msg/dataNull，区分 Feign 降级 fail（msg 含"获取用户失败"，走 common-api 降级工厂）与查无用户 fail，勿跳过直接猜。
- 关键文件：验证码 .../service/impl/CendCaptchaService.java、Controller .../controller/LeaseContractCendController.java、Feign common-api/.../system/api/user/RemoteUserService.java(:23 注解/:38 getUserInfo)、降级 .../factory/RemoteUserFallbackFactory.java:35-37、SysUserController.java(:84 /system/user、:274 /getByUserName)。
- 临时 debug log 在 CendLoginService.java 第 72 行 getUserInfo 之后（第 73–77 行）log.warn("[CEND-LOGIN-DEBUG] getUserResult code/msg/dataNull ...")，提交前须删除。

## 择路与验证
- Feign 降级则排查 RemoteUserService/网关/Nacos 通道（用户 hop20 已授权排查修复后端登录链路，走 Route B 绕开 Feign 需评估合规性）；查无用户则核对隐私库凭据的库状态/用户名匹配逻辑。
- 改后端后须 kill 当前 presale 进程 → JDK21 后台重编译（日志落 TEMP）→ 重启捕获 stdout → 重触发登录验证 200+token。
- 2026-12-11 本跳：旧 presale 进程 PID=21204 因占用 jar 致 repackage 失败（BUILD_EXIT=1）已被用户 kill 并确认死亡；JDK21 后台重编译 BUILD_EXIT=0（完成于 2026-12-11T18:32:12+08:00，四模块 SUCCESS），新 jar 后台重启服务 Started（2026-12-11T18:32:34，端口 9213、Nacos zhi3-presale 192.168.1.129:9213 注册完成）；新进程 PID 待查，改代码/重启前须先查当前 PID 再 kill；登录接口尚未触发验证。
- 登录修通后重走前端验证门：agent-browser 截图落 $env:TEMP（带时间戳）→ 自检 → 正文内嵌验证证据 → 用户确认 → 提交前删 debug log → 仅本地 commit。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "cend_login_realuser",
  "source_extraction_id": "c48be3a388444a829f2bfed2f2778896",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->