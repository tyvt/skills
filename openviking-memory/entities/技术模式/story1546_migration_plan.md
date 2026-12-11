# Story1546 接口迁移方案
Story1546 接口迁移以苏州房地产检测 V3 后端为 V3 目标工作区，参考 V0/V1 与 C端页面核对结果落地接口和复用组件。

## 迁移依据
- 来源为两个旧仓指定分支的只读源码，方式为 git show origin/<branch>:<path>，未切换工作树。
- V0 = D:/repository/租赁一件事V0 的 origin/shiqu-stock-dev；V1 = D:/repository/租赁一件事V1 的 origin/shiqu-dev。
- C端页面核对依据：设计稿 C:/Users/Administrator/Downloads/C端租赁/C端租赁（17 页 code.html）、参考前端 D:/repository/宿迁苏服办（src/pages/leaseContract + src/api）、新 C端仓 D:/repository/苏州市区租赁一件事H5。
- 设计文档已包含第 7 节苏服办用户对接、第 8 节产权核验外部接口与 V0/V1→V3 迁移说明、第 9 节 C端页面核对结论与后端调整清单。

## 可复用组件
- common-api 新增了 RemoteUserService、SysUserInfoVo、UserDetailVo 和 SysUserLoginAlias。
- RemoteUserService.java:29 可直接用：addSsoUser(:135)、getByLoginAlias(:501)、getByIdNumber(:157)、getByPhone(:146)、queryThirdLoginUser(:372)、getByUserName(:38)。
- common-api/.../user/domain/SysUserInfoVo.java:18、UserDetailVo.java:13、.../userCompany/domain/SysUserLoginAlias.java:29 是用户/证件/登录别名 VO。
- zhi3-presale/.../leaseContract/contract/third/BdcVerificationClient.java:37 已有 verify(String qy, String cqzh, String qlrzjh)(:71) 与 leaseContract.bdc.check-url / mock-enabled / connect-timeout / read-timeout 配置(:40/48/52/56)，产权核验迁移在现有 client 上扩展，不新建。

## 苏服办与接口映射
- 苏服办：ticket 校验与 Suqian 网关调用新建 C端 client，参照 SfbUserRemoteService 的 form+MD5+AES；换 token 后不另建本地用户表，改用 RemoteUserService.getByLoginAlias / getByIdNumber 找人、无则 addSsoUser，再由 C端 TokenService 发本地令牌。
- 接口映射：/sfb/loginByTicketZuLingV3（source=LEASE）映射为 V3 C端 /sfb/loginByTicket；userInfoZuLingV3 映射为复用 SysUserInfoVo/UserDetailVo 的 /userInfo。

## 业务接口与数据调整
- 产权核验：在 BdcVerificationClient 上扩展，移植双结构分派解析（QshyRemoteResultParser 逻辑），沿用 mock-enabled 开关，补齐 resourceId/username 等配置项。
- 业务接口：在 leaseContract 模块按 V0 备案记录模型落 save/submit/mine/list，第二步房源信息回填参考 V1 RentController/RentCustomController 字段口径。
- 共有人与附件：子表与提交校验补 T_LEASE_CONTRACT_CO_OWNER + HAS_CO_OWNER + 同意出租证明附件；不改表结构（字段在对应表扩展），渠道沿用字典「苏服办」=2。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "story1546_migration_plan",
  "source_extraction_id": "6aab201f317d4d8893bb8a4d07d15bd0",
  "version": 4,
  "memory_type": "entities"
}
-->