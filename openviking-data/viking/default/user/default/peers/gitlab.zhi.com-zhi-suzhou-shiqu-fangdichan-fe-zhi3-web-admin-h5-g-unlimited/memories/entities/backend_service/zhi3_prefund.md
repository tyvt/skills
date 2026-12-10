# zhi3-prefund（实体记录）


# zhi3-prefund
zhi3-prefund 后端服务使用 Spring Boot 与基于 Nacos 的配置，激活 dev profile。

## 配置
- 应用名为 `zhi3-prefund`；Tomcat 端口为 `9214`；激活的 Spring profile 为 `dev`。
- bootstrap 配置文件是 `D:\repository\苏州市房地产检测V3后端仓库\zhi3-prefund\src\main\resources\bootstrap.yml`。
- multipart 限制为 `max-file-size: 100MB` 和 `max-request-size: 1000MB`。
- 通过 `allow-bean-definition-overriding: true` 启用 Bean 定义覆盖。
- 日志写入 `logs/${spring.application.name}/debug.log`；`io.swagger.models.parameters.AbstractSerializableParameter` 设为 `error`。

## Nacos
- Nacos 用户名是 `nacos`；密码是隐私 vault 占位符：`{{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}`。
- 发现与配置服务器地址是 `nacos.dev.zhi.com`。
- 发现与配置命名空间是 `suzhou-shiqu-fangchanzonghe`；配置文件扩展名是 `yml`。
- 共享配置 data ID 为 `application.yml`、`shared-druid.yml`、`shared-redis.yml`、`shared-seata.yml`、`frontend-config.yml` 和 `zhi3-prefund.yml`。

## 集成
- Seata 应用 ID 是 `${spring.application.name}`。
- Springdoc 标题是 `预售资金业务接口文档（zhi3-prefund）`，即预售资金业务 API 文档。
- Knife4j 通过 `knife4j.enable: true` 启用。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "backend_service",
  "name": "zhi3_prefund",
  "source_extraction_id": "910ffadd69b24650b520d8bd4e301cc8",
  "version": 1,
  "memory_type": "entities"
}
-->