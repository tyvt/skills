
# zt1497 调试环境
zt1497 深链验证链使用的开发服务与凭据。

## 服务端点
- Nacos 凭据来自 bootstrap.yml，使用 nacos/{{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}；服务器地址为 nacos.dev.zhi.com，命名空间 suzhou-yuanqu-benefit。
- 2026-12-08，维护环境 192.168.1.129:9605 的 MiniAppController.java:112 端点 listProjectApplyByProjectId；陈旧的 172.10.12.20:9605 缺少该端点，已被手动移除。
- Autonomy 仍在 192.168.1.129:9606；早前的 172.10.12.20:9606 是旧的可疑实例。
- 前端验证使用项目 园区V2H5、环境 local、端口 8201，并已登录浏览器会话 zt1497v-0cb2d822d96b。

## 数据库访问
- 达梦 JDBC URL 为 jdbc:dm://dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com:5236?SCHEMA=ZHISHU_PROPERTY。
- 达梦登录为 SYSDBA/DaMeng_qZXhjHBFdEB8kInP；驱动路径为 ~/.m2/repository/com/dameng/DmJdbcDriver18/8.1.3.62/DmJdbcDriver18-8.1.3.62.jar。
- 达梦 GROUP BY 拒绝未出现在选择列表中的列；全分布查询使用 GROUP BY BIZ_STATE,THE_STATE,CASE WHEN...。

## 验证路径
- 有效的 Y/J 验证截图为 zt1497-jump-y-verify-20261208-171531.png 以及 $TEMP 下对应的 J 截图。
- 更早的清理产物包括 Zt1497FindData*.java/.class、Zt1497FindApply*、Zt1497FindJ*、ab_open_y.sh、zt1497-*-har*.har、mout.txt 和 zt1497-diag-y-*.png。
- 验证截图 zt1497-*-verify-*.png 和更早的 zt1497-*.png 必须在用户确认并完成禅道图片回写后才能删除。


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