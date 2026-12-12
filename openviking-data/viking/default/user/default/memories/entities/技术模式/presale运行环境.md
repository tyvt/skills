# presale 运行环境
2026-12-11 C端登录联调时 zhi3-presale 本地进程、连接和日志状态的查证记录。

## 进程与连接
- 本机仅 presale（PID 21204）与 dbx JRE 运行，无本地 common-framework；Nacos 鉴权 403 无法查实例。
- presale 运行时连接 Dameng 172.9.3.1:5236（多条 ESTABLISHED），另连接 192.168.1.110:16379、192.168.1.71:9848。
- 本轮未见 presale 到 172.10.x 的已建立连接；Feign 调用需要 HTTP 到 172.10.x。

## 日志与本地配置
- presale 的 application.log/error.log 均为 0 字节（2026-12-09 18:05:41）；bootstrap.yml 实际日志路径为 logs/zhi3-presale/debug.log，而非 target/LOG_PATH_IS_UNDEFINED。
- 本地 bootstrap.yml base-url `http://192.168.1.199:8018/`、sso-success-url `/#/index`、sso-failure-url `/#/login`。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "presale运行环境",
  "source_extraction_id": "9c6f7d41098e44448b1e459c63f5d102",
  "version": 1,
  "memory_type": "entities"
}
-->