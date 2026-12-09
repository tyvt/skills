# 苏住房C端dev网关环境
苏州苏住房（suzhou-shiqu-suzhufang）C端移动查询 H5 项目用于 visitLog 埋点验证的 dev 网关与 Nacos 注册环境。

## Nacos 配置与实例
- dev Nacos 地址 `192.168.1.71`，namespace `suzhou-shiqu-suzhufang-v2`；service-expand 的 `bootstrap.yml` 配置 `active: dev`、Nacos `nacos.dev.zhi.com`、该 namespace（账号 nacos，密码存凭据库）。
- dev Nacos 健康实例：common-gateway `172.10.1.1:8080`、service-expand `172.10.1.1:9610`（可达）、data-property `192.168.1.158:9603`、zhi2-property `172.10.1.1:9604`。
- dev 网关地址为 `http://172.10.1.1:8080`，`/v2.0/code` 返回 200，service-expand 已在网关注册，无需重启本地后端。

## 验证阻点与本地状态
- `http://172.10.1.1:8080/v2.0/article/visitLog/count` 返回 404，网关缺 visitLog 路由，是 G 端政策详情 UV 由 1→2 验证的精确阻点。
- 2026-12-02 改用域名 G 开发网关 `http://unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.dev.zhi.com`（测试账号 15190562801）完成 visitLog 埋点实测，record/count 接口均可用，四类内容 record 后 PV/UV 正常递增，已绕过上述 IP 网关 404 阻点（详见埋点验证事件）。
- 本地 8165 的 `/api/v2.0/` 代理未指向 dev 网关；本地 9610 以 `test + discovery=false` 启动（历史遗留、未注册），不再重启它。
- 测库无 `T_VISIT_LOG`、dev 库有该表，因此验证使用 dev 网关；本地环境样例域名 `unlimited.g.h5.admin.web.v2.fangdichan.shiqu.suzhou.dev.zhi.com` 为 dev 前端入口候选，需面板确认。
- DBX「苏住房dev」连接为 `dameng 172.9.1.1:5236`；埋点业务表为 `SERVICE_EXPAND.T_VISIT_LOG`，同库另有 `SYSDBA.T_VISIT_LOG` 同名表，默认会话 schema 下的空表不是业务数据。
- 测试账号 `15190562801` 在登录 profile 与 `COMMON_FRAMEWORK.SYS_CT_USER` 中均对应 `USER_ID=2096898199250911232` 和同一手机号。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "苏住房C端dev网关环境",
  "source_extraction_id": "97fff791ac524215bf3a6ea21fbe76e0",
  "version": 3,
  "memory_type": "entities"
}
-->