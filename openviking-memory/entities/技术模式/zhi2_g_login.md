# 苏住房G端登录500根因与UV验证代理配置
苏住房G端验证环境的登录500根因、公司测试网关地址与绕行代理方案。

## 登录500根因
- 根因是共用认证服务 common-framework 的 Feign 头契约不匹配：RemoteUserService.getByExternalUserName（RemoteUserService.java:393-396）未带 zhi-project-id
- SysUserController.java:288-292 强制要求 zhi-project-id 头且无默认值，触发 MissingRequestHeaderException，导致 500（cf-9211.log:703/704）
- 最小修复 a：SysUserController.java:290 给 zhi-project-id 加 defaultValue=SecurityConstants.INNER（对齐同文件 :313 既有模式）
- 第二层潜在阻断：BANK_AUTH_ENABLED 缺少列，待评估

## 网关与代理配置
- 公司 G 测试网关：`http://unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.test.zhi.com/`（部署面板 suzhufang-g/test，端口 8167）
- 本地 G nginx `suzhufang-g-local.conf:31/36/38-40` 全代理到 `127.0.0.1:8080`（本地网关）
- 本地 8165 全为 `127.0.0.1:8080`；本地 G 有 local(8165) 与 test(8167) 两个配置；手改会被生成器覆盖，需查目标分支

## 验证方案与约束
- 用户决定：不改后端源码，改把服务注册到 Nacos，并让本地前端直接代理到公司环境网关，绕开本地 9211 的 500 认证服务
- 验证要求：agent-browser 纯前端验证，禁止直接调接口绕过；查测库是否有表，没有则用 dev 网关
- UV 验证：C 端只埋点不显示数字，仅 G 端展示；部署 service-expand 在 G 端验证 UV 从 1→2（禅道 #3014 / 故事 1558）
- UV 依赖登录态：匿名 record 只加 PV 不加 UV；C/G 用户相同，卡点在共用认证链路的 G 端 500，非用户不同或苏住房 C 端
- 硬门：本链无人值守，无人工确认不得改码；受控重启 9211 或 yulin-vs-dev 切换须用户裁决


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2_g_login",
  "source_extraction_id": "78521360c9b14e5e9024be6b747bc9c8",
  "version": 1,
  "memory_type": "entities"
}
-->