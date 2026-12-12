# zhi3-presale数据源
zhi3-presale 在 Story1546 登录排障中的数据源配置、运行时连接与本地依赖边界如下（2026-12-11 查证）。

## 配置与连接
- bootstrap.yml namespace=`suzhou-shiqu-fangchanzonghe`（Nacos 快照 tenantId=`5ac309b4-8d42-4e4f-a6fd-07e2265ee36b`）；shared-druid.yml 仅连接池参数，JDBC url 在 Nacos `zhi3-presale.yml`/`common-framework.yml`，本地快照无此二文件。
- 运行时 TCP 建连 Dameng `172.9.3.1:5236`（=dameng.v2.fangchanzonghe=门户Dameng-dev2 conn `b88a0070`，测试账号所在库）+ Nacos `192.168.1.71:9848` + Redis `192.168.1.110`。

## 候选库核查
- DBX 候选库核查：苏住房dev conn `131f47ca`（Dameng `172.9.1.1:5236`）`COMMON_FRAMEWORK.SYS_USER` 共 35003 账号，本次登录测试 username 查询 0 行（测试账号不在该库）。
- Nacos 快照 `suzhou-shiqu-suzhufang-v2` 命名空间下 zhi2-autonomy/benefit/credit 均连 `172.9.1.1:5236`。

## 代码边界
- presale 无本地 SYS_USER Mapper：zhi3-presale 源码无 `selectUserByUserName`/`SysUserMapper`/`JdbcTemplate` 用法。
- pom 无 common-security/common-utils 显式声明（仅 DmJdbcDriver18/mysql-connector/dynamic-datasource），编译期可见 common-api（RemoteUserService）。
- common-utils 的 TokenService/JwtUtils 不在 presale 显式依赖清单。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁备案C端技术",
  "name": "presale_datasource",
  "source_extraction_id": "168c33249fa34eef9113ee40d6dbcebf",
  "version": 1,
  "memory_type": "entities"
}
-->