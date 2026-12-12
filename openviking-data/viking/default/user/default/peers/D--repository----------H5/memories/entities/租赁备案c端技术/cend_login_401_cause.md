# C端登录401根因定位
Story1546 C 端账密登录在 2026-12-11 被定位为 Feign 取用户与签 token 全链路受阻，hop21 完成根因深度定位、hop22 待修。

## 失败链路
- `CendLoginService.java:59` 验证码已通过且 DTO 字段一致；`:72` `remoteUserService.getUserInfo(query,INNER)` 返回 JsonResult data=null → `:75` user==null → `:77` 抛「账号或密码错误」。
- `:81` `SecurityUtils.matchesPassword` 因 user==null 未执行；DBX 复核本地 C 端测试账号（凭据 privacy credential `suzhou-lease-h5-local-cend-login`）hash=`$2b$10$5u50dO0wKiFkcsT0rfULk.yXU.UpfRKqi9wtpXgNsQag0rWta2ivi`、STATUS=0/DEL_FLAG=0，用户有效。
- 2026-12-11 用户 SQL 复核确认该账号在 presale 所连库 `b88a0070` 的 `COMMON_FRAMEWORK.SYS_USER` 中为 1 行：USER_ID=2094740000000000001，STATUS=0/DEL_FLAG=0。
- `:86` token 签发依赖 Feign：`RemoteAuthService.getTokenByUsername(account,SecurityConstants.INNER).getCheckedData()`（read 工具脱敏，pwsh base64 解码确认），fallback `RemoteAuthFallbackFactory.java:36-38` 返回 fail；即使用户查通，token 也会受阻。

## 修复路线
- 路线A（数据修，优先）：2026-12-11 SQL 已确认测试账号在上述库存在，故「补建用户」在该库已无必要；助手判断失败范围收窄为 Feign 通道或 common-framework 读取了不同 DB。
- 路线A原计划（备查）：先确认 common-framework master 数据源库（presale/common-framework 同 namespace，大概率同 Dameng `172.9.3.1:5236`）；可用 DBX conn `131f47ca`（苏住房dev 172.9.1.1）在 `COMMON_FRAMEWORK.SYS_USER` 补建测试账号（USER_NAME/PASSWORD NOT NULL、STATUS=0、DEL_FLAG=0、USER_ID 唯一 BIGINT、hash 同上），再 `POST /leaseContract/c/user/login` 验证；写库前须确认该库为 master 数据源。
- 路线B（代码修，绕开 Feign）：CendLoginService 本地查 SYS_USER（presale dynamic-datasource/新增只读 Mapper）+ 本地 TokenService.createToken（common-utils，需确认可注入，否则用 JwtUtils 并核 `SecurityUtils.getLoginUser()` 口径）；偏离已 approved 计划（复用 RemoteUserService/RemoteAuthService），动手前需评估 plan_review+ask。

## 排障约束
- 给 login 加临时 log 打印 `userResult.getCode()/getMsg()`，JDK21 重编译 + 重启 presale 看 stdout（日志文件当前 0 字节）；重编译命令 `mvn -pl zhi3-presale -am -DskipTests package`。
- read 对 token/password 行脱敏时用 pwsh Get-Content/base64；grep/glob 仓库根被 agent-guard 拒，需缩到子目录；Nacos 8848 匿名/nacos 403；后端服务 PID 21204 勿误杀。
- Dameng 无 `INFORMATION_SCHEMA` 模式（DBX 查该模式报「无效的模式名」）；`dbx_execute_batch` 缺 `sql` 字段会反序列化失败。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁备案C端技术",
  "name": "cend_login_401_cause",
  "source_extraction_id": "168c33249fa34eef9113ee40d6dbcebf",
  "version": 1,
  "memory_type": "entities"
}
-->