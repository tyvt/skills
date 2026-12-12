# presale 应用配置
`zhi3-presale` 的 Nacos `application.yml` 与快照数据源配置，2026-12-11 查证，决定 Feign 服务落点和数据库。

## Feign 与服务映射
- `feign-service` 中 system/msg/print/file/security 映射 `common-framework`；flowable→`common-flowable`；building/company→`data-property`；article/chat/survey/transaction/unified→`service-expand`。
- `dept.dataBase.user: RYCLOUD`；`zhishu.datascope` 指向 `COMMON_FRAMEWORK.SYS_DEPT`/`SYS_USER_DEPT`。
- `encryption.enabled: true`（sm4）。

## 数据源快照
- Nacos 快照：zhi2-external 在 `192.168.1.101:15236`（SCHEMA=ZHISHU_EXTERNAL）。
- Nacos 快照：zhi2-autonomy/benefit/maintenance/property/external 在 `172.9.1.1:5236`。
- Nacos 快照：zhi2-credit/evaluation 在 `dameng.v2.suzhufang.shiqu.suzhou.test.zhi.com:5236`。

<!-- MEMORY_FIELDS
{
  "category": "后端配置",
  "name": "presale应用配置",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "version": 1,
  "memory_type": "entities"
}
-->