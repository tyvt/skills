# zhi3-presale 模块
`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 工作副本的 `zhi3-presale` 模块承载租赁合同备案 C 端接口与登录服务（2026-12-11 查证）。

## 依赖
- pom 依赖：`szfc-mgmt`、`zhi3-presale`、`spring-cloud-starter-bootstrap`、`nacos-discovery/config`、`sentinel`、`loadbalancer`、`seata`、`dynamic-datasource`、`mysql-connector-java`、`DmJdbcDriver18`、`common-api`、`portal-integration-spring-boot-3-starter`、`lombok`、`commons-net`、`jsch` 及构建插件。

## 服务与配置
- `RemoteAuthService`/`RemoteUserService` 注入先例：`LeaseContractCendController`、`ApprovalServiceImpl`（L9/L94/L455）。
- `src/main/resources/bootstrap.yml`：端口 9213，profile dev，application.name=zhi3-presale；Nacos `nacos.dev.zhi.com`、namespace `suzhou-shiqu-fangchanzonghe`（账号 nacos，密码脱敏），discovery/config 同址。
- shared-configs 依次加载 application.yml、shared-druid.yml、shared-redis.yml、shared-seata.yml、frontend-config.yml、zhi3-presale.yml；数据源外置 Nacos shared-druid.yml，本地无明文 datasource URL。
- multipart：max-file-size 100MB、max-request-size 1000MB；allow-bean-definition-overriding=true；springdoc 标题「预售业务服务接口文档（zhi3-presale）」，knife4j 开启。
- Liquibase changelog：`zhi3-presale/src/main/resources/liquibase/presale/dm/sql/changelog/`（达梦 SQL）。

## 运行时数据库
- 运行时库为 DBX「门户Dameng-dev2」：dameng `dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236`，与 bootstrap namespace `suzhou-shiqu-fangchanzonghe` 匹配；DBX「房地产监测V3」连接也指向该 host。
- 该库含 schema `ZHISHU_PRESALE` 及表 T_LEASE_CONTRACT、T_LEASE_CONTRACT_LESSEE、T_LEASE_CONTRACT_LESSOR、T_LEASE_CONTRACT_CANCEL、T_LEASE_CONTRACT_CO_OWNER，确认为本模块运行时库。
- 另一候选库「苏住房dev」dameng `172.9.1.1:5236` 属不同系统，含 ZHISHU_PROPERTY/ZHISHU_EVALUATION/ZHISHU_BENEFIT schema 与 COMMON_FRAMEWORK.SYS_USER（约 3.5 万账号），非本模块运行时库。
- Nacos 配置读取需鉴权：无鉴权读 shared-druid.yml、zhi3-presale.yml 返回 403；凭据库未见 suzhou Nacos 账号（仅有 nacos-taicang-dev），故改由 DBX 直连确认运行时库。
- 2026-12-11 PID 21204 连接显示 presale 仅连 Dameng `172.9.3.1:5236`（即 Dameng-dev2）、Nacos `192.168.1.71:9848`、Redis/其他 `192.168.1.110:16379/18091`；未见本地 common-framework 服务监听，Nacos 查询 common-framework 实例因鉴权返回 403。

## 登录与 Feign
- `CendLoginDto`（`zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/domain/cend/CendLoginDto.java`，2026-12-11）字段 account、password、clientId、captcha；注释称非生产环境用账号密码+图形验证码登录，生产环境苏服办 SSO 不适用；前端登录载荷与该 DTO 匹配。
- `FeignServiceConstants.COMMON_FRAMEWORK` 默认服务名 `${feign-service.framework:common-framework}`，注释称 common-framework 整合 zhi2-gateway/commons/system/report/security/msg/print/file/app-analytics；`getUserInfo` 的 Feign 目标为 common-framework。
- 安全常量（2026-12-11 用户提供）：`SecurityConstants.FROM_SOURCE="from-source"`（CONST 43）、`INNER="inner"`（CONST 48）、`INNER_AUTH_CODE="6545AF878454A0AA8DDECDCAE29D6EEE"`（CONST 53）；取用户/签 token 的 Feign 使用 from-source:inner。


<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "zhi3_presale_module",
  "source_extraction_id": "1c6d25b3a0ce4ec2a3beae051d6e7d36",
  "version": 6,
  "memory_type": "entities"
}
-->