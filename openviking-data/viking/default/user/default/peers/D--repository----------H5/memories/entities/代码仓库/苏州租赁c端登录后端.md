# 苏州租赁C端登录后端
Story1546 C端登录后端仓库，工作树根目录为 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend`，承载 zhi3-presale 模块的租赁合同备案 C 端账号密码+图形验证码登录（生产走苏服办 SSO）。

## 仓库范围
- 分支/故事：story1546-cend；服务模块：zhi3-presale。
- 主类 `CendLoginService`、登录模式、账号密码流程、ticket 流程与 DTO/VO 明细由「CendLoginService」服务卡片承载。
- `CendLoginVo` 的字段、注解与证件号脱敏细节由 `CendLoginVo` 卡片承载。

## 诊断引用
- 登录 401 的数据源错配、Feign 查询链路和提交约束由「Cend 本地登录 401 后端数据源错配」及「common-framework 用户查询链路」卡片承载。
- 建档 APPLICANT_USER_ID=NULL / isLogin()=false 的 token 链根因由「C端登录态失效根因链」卡片承载。

<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "苏州租赁C端登录后端",
  "source_extraction_id": "fe6018883b8844cab60ea5de65aac097",
  "peer_id": "D--repository----------H5",
  "version": 7,
  "memory_type": "entities"
}
-->