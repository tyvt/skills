# CendLoginService C端登录机制
CendLoginService 是苏州市房地产检测V3 后端 zhi3-presale 模块中 Story1546 的 C 端登录服务，支持非生产账号密码+图形验证码与生产苏服办 SSO 两种模式。

## 登录模式与配置
- `login.mode` 配置默认 `password`（非生产，账号密码+验证码）；`sso` 模式用于生产，走苏服办 ticket。
- `loginByTicket` 仅在 sso 模式支持，非 sso 环境抛“当前环境不支持ticket登录”，按 loginAlias 调 getUserInfoByLoginAlias；ticket trim 后为空抛“ticket为空”，user/userName 为空抛“ticket无效”。
- 验证码用本模块 CendCaptchaService 做一次性 Redis 校验，错误统一抛出由 controller 归一为401。
- 票据真实验签需等 SSO 凭据到位后按配置接入，凭据/验签密钥走配置项不硬编码；当前用 ticket 别名映射保证接口可用。

## 登录流程
- `login(CendLoginDto)` 先用 `cendCaptchaService.verify(clientId, captcha)` 校验验证码，失败抛“验证码错误或已失效”，controller 归一为401且不区分验证码/账号错误；验证码在 debug 日志行之前校验，401 且无新 debug 行说明短路在验证码阶段，到达行74说明验证码通过。
- 2026-12-12 片段 :75-83 确认账号不存在与密码不匹配均抛 `CendLoginException("账号或密码错误")`，不暴露用户存在性；`:81`（旧记录 :89）用 `SecurityUtils.matchesPassword(password.toLowerCase(), user.getPassword())` 本地 BCrypt 比对（与 `CtAuthController.justLogin` 约定一致），`:89-93` 回填 token/userId/maskName/maskIdNumber。
- 验证码通过后调 `remoteUserService.getUserInfo`；排障期日志行74输出 `getUserResult code/msg/dataNull`，行81输出 `remote userNull/password`；行74/81 为临时打点，2026-12-11 收尾时 `[CEND-LOGIN-DEBUG]` 已全部删除，`REMAIN_DEBUG=0`，不是常驻机制。
- token 签发依赖 Feign：早期第94行（2026-12-11 base64 解码确认；旧记录第86行，行号随源码编辑位移）为 `remoteAuthService.getTokenByUsername(account, SecurityConstants.INNER).getCheckedData()`；2026-12-12 片段显示该调用已位于 :86，服务端只校验账号状态，密码已在 presale 本地校验通过。
- `createToken` :62-70 仅接受 `TokenType.APP`/`TokenType.USER`，否则抛 `ServiceException("TOKEN类型错误")`，生成 token 后 `loginInfo.setVersion(TokenVersion.V2.getCode())`。

## 代码位置与依赖
- worktree：`D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend`，模块 zhi3-presale。
- 文件：`zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/CendLoginService.java`。
- 2026-12-11 用户查证 `TokenService` 源码位于 `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend/common-utils/src/main/java/com/zhishu/common/security/service/TokenService.java`，不是此前所说的 common-framework 源码路径；旧记录称 zhi3-presale 编译期不可见 common-framework 的 TokenService/CtAuthService/CtUserService，并据此判断无法在 presale 本地生成 token。
- presale 直接依赖列表含 `szfc-mgmt`、`zhi3-presale`、spring-cloud、seata、dynamic-datasource、mysql-connector-java、`DmJdbcDriver18`、`common-api`、portal-integration starter、lombok、commons-net、jsch 及构建插件，未见 `common-utils`；能否本地引用 `TokenService` 仍需按实际构建依赖确认。

<!-- MEMORY_FIELDS
{
  "category": "后端机制",
  "name": "cend_login_service",
  "source_extraction_id": "4226d76b6b3c492da3b59a47e47674ae",
  "peer_id": "D--repository----------H5",
  "version": 3,
  "memory_type": "entities"
}
-->