# C端登录401根因诊断
2026-12-11 苏州市区租赁一件事H5 与 story1546-cend 后端本地联调时 C端登录返回 401「账号或密码错误」；失败点定位在 `CendLoginService.java:86` 密码校验（用户已查到、验证码已通过），早期疑为登录查询读取库与直连校验库不一致导致 hash 不匹配，后被 DBX 推翻。

## 现象与收窄
- localhost:8202 登录页、账号/密码/验证码输入和 v-model 正常；浏览器登录、直接 POST `/user/login`、经 8202 反代 `POST /leaseContract/c/user/login` 均返回 401 `{"code":401,"msg":"账号或密码错误"}`；排除浏览器交互或 OCR。
- 错误非「验证码错误或已失效」说明 `captcha.verify` 通过（`equalsIgnoreCase`，大小写无关）；`[CEND-LOGIN-DEBUG] getUserResult code=200 msg=操作成功 dataNull=false`、CID=5a1f8bfa40ee42a988fc50780004f691 的登录仍 401，验证码 `Gnmi` 通过，排除 Feign 降级与查无用户，失败收窄到第 86 行 `matchesPassword(...)`，非第 72–77 行用户为空。
- presale 以 `from-source: inner` 经 Feign 调 common-framework 的 `getByUserName`，服务端查自身库 `COMMON_FRAMEWORK.SYS_USER`；账号 `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}}` 在 presale 达梦库存在但查询返回 null，早期误判 common-framework 读另一库，后被 DBX 推翻。

## DBX 查证与根因
- DBX 复核：测试账号（凭据已脱敏）在门户 Dameng-dev2（presale 运行时库 172.9.3.1）存在，STATUS=0/DEL_FLAG=0，BCrypt hash 与密码校验为 True；在苏住房 dev（172.9.1.1，约 3.5w 账号）不存在。
- hop22：测试账号已在门户 Dameng-dev2，连接 conn b88a0070，SYS_USER USER_ID=2094740000000000001，STATUS=0、DEL_FLAG=0；“用户没建/建错库”不成立，失败范围收窄为 Feign 通道、common-framework 读别的库或安全网关拦截。
- Dameng-dev2 的 SYS_USER 共 606 账号；账号由 hop19 建在 presale 业务库 Dameng-dev2。
- 直连库取到该用户 hash `$2b$10$5u50dO0wKiFkcsT0rfULk.yXU.UpfRKqi9wtpXgNsQag0rWta2ivi`；`matchesPassword` 为标准 `BCryptPasswordEncoder.matches`，密码本就小写、`toLowerCase` 无影响。排查中一度认为第 86 行失败仅可能为 `loginUser.getSysUser()==null`，或远程 `getUserInfo` 返回 hash 与直连库不一致。
- 2026-12-11 DBX 查证：该账号在 `COMMON_FRAMEWORK.SYS_USER` 的 USER_ID=2094740000000000001、`DEPT_ID=NULL`，STATUS/DEL_FLAG/USER_ACCOUNT_STATE 均为 0，presale 与 common-framework 走同一 Feign 均能拿到正确密码 hash；最终根因为 `DEPT_ID=NULL` 致 dept 装配为 null（NPE 链路详见 RemoteAuthService 记忆），非读另一库、非密码问题。

## 链路引用
- Feign 查询路径、数据源、Nacos namespace、9211/Nacos 直调结果和 token 签发依赖见「common-framework 用户查询链路」卡片。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "cend_login_datasource",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "version": 7,
  "memory_type": "entities"
}
-->