# zhi3-prefund 后端本地启动与验证
苏州市房地产监测V3 的预售资金后端服务，bug7312 复现时本地启动并注册测试环境 Nacos 的目标服务。

## 仓库与配置
- 后端仓库位于 `D:\repository\苏州市房地产检测V3后端仓库\zhi3-prefund`（目录名为「检测」，区别于前端项目的「监测」），是 Maven 多模块项目中的 zhi3-prefund 子模块。
- bootstrap.yml：server.port=9214，spring.application.name=zhi3-prefund，profiles.active=dev，启动类 `com.zhishu.prefund.ZhishuPrefundApplication`。
- Nacos：username=nacos，密码走 `{{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}`；discovery 与 config 的 server-addr 均为 `nacos.dev.zhi.com`，namespace 均为 `suzhou-shiqu-fangchanzonghe`。
- shared-configs 依次加载 application.yml、shared-druid.yml、shared-redis.yml、shared-seata.yml、frontend-config.yml、zhi3-prefund.yml（后缀取 file-extension=yml）。

## 验证相关
- springdoc 标题「预售资金业务接口文档（zhi3-prefund）」，knife4j.enable=true；multipart max-file-size=100MB、max-request-size=1000MB；日志写 logs/zhi3-prefund/debug.log。
- fdc-v3 test 环境查询：port=8102，frontend_url=http://localhost:8102，backend_gateway=http://127.0.0.1:8080，login_user 为空、secret_ref 非法未解析，status=enabled。
- 2026-12-09 联调拓扑：本机 IP 为 192.168.1.129 与 172.27.48.1、无 8080 监听；响应头 x-proxy-url=192.168.10.10:8080 为测试网关地址；网关域名 unlimited.g.h5.admin.web.v3.fangdichan.shiqu.suzhou.dev.zhi.com 解析到 192.168.1.30 与 192.168.1.80。
- 数据库为达梦，JDBC 为 jdbc:dm://dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236。
- 后端日志 traceId 字段恒为空（traceId[]）且仅记录 ERROR：/v2.0/zhi3-prefund/version 反复抛 NoResourceFoundException；2026-12-09 直连本地 9214 接口返回 500「服务器异常」，根因未定位。

## 构建与 common-api
- 后端仓库根 `D:\repository\苏州市房地产检测V3后端仓库`，根 pom java.version=21、version 3.0.0；本地 Maven 仓库 `D:/maven-repo`，机器默认 JAVA_HOME 为 JDK8，v3 构建须显式 JDK21（`D:\sdk\apps\temurin21-jdk\current`，21.0.13）；common-api 源码模块在仓库根 `common-api/`，唯一内部依赖 common-utils（版本由根 pom 钉版）；需先在 JDK21 下 `mvn -o -pl common-api -am install -DskipTests` 装入 `D:/maven-repo`，再 `mvn -o -pl zhi3-prefund package -DskipTests`。
- 本地 common-api jar 原为 2026-04-07 旧快照，缺最新类导致 zhi3-prefund 编译 `cannot find symbol`（hop12 JDK21 单模块 exit=1，真因非本次改动）；2026-12-09 已在 JDK21 下重装 common-utils / common-api 补齐 PlatformVersionHolder，均 BUILD SUCCESS，不再阻塞。
- 勿重跑全量 `-am`：失败点在无关兄弟模块 common-flowable / data-property / service-expand 的 2.6.1-SNAPSHOT vs 3.0.0-SNAPSHOT 版本错配；若 common-api 自身编译也因版本错配失败，缩到只装 common-api 及其 api 依赖，不碰 flowable/data-property/service-expand server。
- 2026-12-09 新产物：`苏州市房地产检测V3后端仓库/zhi3-prefund/target/zhi3-prefund-3.0.0-SNAPSHOT.jar`（13:23，318MB，含 the_state='0' 修复），package exit 0；旧 jar（D:/maven-repo/com/zhishu/zhi3-prefund/3.0.0-SNAPSHOT/zhi3-prefund-3.0.0-SNAPSHOT.jar，2026-11-02，317MB）不含修复勿用。
- 2026-12-09 本地服务已启动：9214 LISTENING（PID 8644，IPv4+IPv6），注册 dev nacos 成功（192.168.1.129:9214）；新会话先 `netstat -ano | grep :9214` 确认，在跑勿重启、已停按启动命令重起。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi3_prefund_startup",
  "source_extraction_id": "fd842e39195e47c384b8cf780e43bee2",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->