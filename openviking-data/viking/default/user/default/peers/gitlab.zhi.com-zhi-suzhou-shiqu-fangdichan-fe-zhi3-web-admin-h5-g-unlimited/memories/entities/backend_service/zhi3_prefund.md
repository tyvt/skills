# zhi3-prefund
The zhi3-prefund backend service uses Spring Boot with Nacos-based configuration and a dev active profile.

## Configuration
- Application name is `zhi3-prefund`; Tomcat port is `9214`; active Spring profile is `dev`.
- The bootstrap configuration file is `D:\repository\苏州市房地产检测V3后端仓库\zhi3-prefund\src\main\resources\bootstrap.yml`.
- Multipart limits are `max-file-size: 100MB` and `max-request-size: 1000MB`.
- Bean definition overriding is enabled with `allow-bean-definition-overriding: true`.
- Logging writes to `logs/${spring.application.name}/debug.log`; `io.swagger.models.parameters.AbstractSerializableParameter` is set to `error`.

## Nacos
- Nacos username is `nacos`; password is a privacy vault placeholder: `{{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}`.
- Discovery and config server address is `nacos.dev.zhi.com`.
- Discovery and config namespace is `suzhou-shiqu-fangchanzonghe`; config file extension is `yml`.
- Shared config data IDs are `application.yml`, `shared-druid.yml`, `shared-redis.yml`, `shared-seata.yml`, `frontend-config.yml`, and `zhi3-prefund.yml`.

## Integration
- Seata application ID is `${spring.application.name}`.
- Springdoc title is `预售资金业务接口文档（zhi3-prefund）`, meaning presale funds business API documentation.
- Knife4j is enabled with `knife4j.enable: true`.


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