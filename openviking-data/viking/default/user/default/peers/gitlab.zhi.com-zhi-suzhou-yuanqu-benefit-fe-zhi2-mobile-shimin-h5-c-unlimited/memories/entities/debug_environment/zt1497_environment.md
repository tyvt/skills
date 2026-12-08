# zt1497 debug environment
Development services and credentials used for the zt1497 deep-link verification chain.

## Service Endpoints
- Nacos credentials come from `bootstrap.yml` using `nacos/{{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}`; server address is `nacos.dev.zhi.com`, namespace `suzhou-yuanqu-benefit`.
- On 2026-12-08, maintenance `192.168.1.129:9605` has `MiniAppController.java:112` endpoint `listProjectApplyByProjectId`; stale `172.10.12.20:9605` lacked it and was manually removed.
- Autonomy remains at `192.168.1.129:9606`; earlier `172.10.12.20:9606` was an old suspect instance.
- Frontend validation uses project `园区V2H5`, env `local`, port 8201, with logged browser session `zt1497v-0cb2d822d96b`.

## Database Access
- Dameng JDBC URL is `jdbc:dm://dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236?SCHEMA=ZHISHU_PROPERTY`.
- Dameng login is `SYSDBA/DaMeng_qZXhjHBFdEB8kInP`; driver path is `~/.m2/repository/com/dameng/DmJdbcDriver18/8.1.3.62/DmJdbcDriver18-8.1.3.62.jar`.
- Dameng `GROUP BY` rejects non-selected columns; use `GROUP BY BIZ_STATE,THE_STATE,CASE WHEN...` for full-distribution queries.

## Verification Paths
- Valid Y/J verification screenshots were `zt1497-jump-y-verify-20261208-171531.png` and the matching J screenshot under `$TEMP`.
- Earlier cleanup artifacts include `Zt1497FindData*.java/.class`, `Zt1497FindApply*`, `Zt1497FindJ*`, `ab_open_y.sh`, `zt1497-*-har*.har`, `mout.txt`, and `zt1497-diag-y-*.png`.
- Verification screenshots `zt1497-*-verify-*.png` and earlier `zt1497-*.png` must be deleted only after user confirmation and Zentao image write-back.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "debug_environment",
  "name": "zt1497_environment",
  "source_extraction_id": "607894f853b14917bfb3efb737db2f55",
  "version": 1,
  "memory_type": "entities"
}
-->