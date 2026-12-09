# 本地启动 zhi2-autonomy 注册 nacos 任务
本地启动 zhi2-autonomy 服务注册 nacos 并自测 decisionRangeIds 明文/密文兼容的交接任务链，chain_id=`本地启动zhi2-autonomy注册nacos`。

## 目标与约束
- 原始目标：本地启动zhi2-autonomy服务注册到 nacos 供测试；用户称「我部署了还是不对」，追加「确认改动，改完自测，需要兼容加密和不加密的情况」。
- 验收：本机 9606 启动并以 `zhi2-autonomy` 注册 nacos namespace `wuxi-xishan-benefit`；`decisionId=2130548898501509120` 的 `decisionRangeIds` 非空且含 `2130548907108220989`；兼容明文/密文证件号。
- 约束：不改本地 redis（hosts/portproxy 保持已删）；nacos redis 已改 `192.168.1.12:6379` 空密码勿回退；改动受 git 管理、交接期不提交；maxHops=10。
- 启动必须显式传两个 namespace=`wuxi-xishan-benefit`、nacos 凭据、`-Dfile.encoding=UTF-8`、JPush app-key/master-secret，漏任一项致配置全空/403。

## 根因与代码改动
- 根因：Redis 会话 `user_tokens:2a3b75ba-…`（192.168.1.12:6379/db0/无密码）`extensions.idNumber=320205199001010015` 为明文；自治 dev 库 `T_DECISION_RESPONSE` 该 decisionId 的 `DECISION_PLAYER_ID_NUMBER=9AAD7F29…`（SM4 大写密文）、`DECISION_RANGE_ID=2130548907108220989`；明文≠密文→fail-closed 返回空，非路由/部署问题（网关域名解析到 192.168.1.80/.30，直连本机同样空）。
- 代码改动：`APPDecisionServiceImpl.selfDecisionRangeIds`（约 1006-1032 行）构造候选列表 `[明文, SM4大写密文]`（去重），主路径逐候选查 `decisionPlayerService.listByIdNumberAndDecisionId` 合并去重，回退路径 `.eq(明文)` 改为 `.in(..., 候选列表)`，fail-closed 口径不变；复用本类 :539 `encryptionService.encrypt(..., SM4).toUpperCase()` 与 `OwnerCandidateApplyServiceImpl.java:516` 范式。
- 计划已批准：`D:\plan\estate-manage\self-decision-range-compat-20261209.md`，`status:approved`、`human_confirmed:true`、`approved_sha256=c464a9ce40b619385dadc40a20c8235bce4476755a9ea85bb2ac4571f8090f0c`、`approved_version:1`（plan_review pass 84/100，P0=0）。
- 改动文件：`zhi2-autonomy/zhi2-autonomy-server/src/main/java/com/zhishu/autonomy/app/service/impl/APPDecisionServiceImpl.java`（本会话 git diff 20+/6-，改动仍在）。

## 交接进展与坑
- hop3 文档：`D:\plan\estate-manage\HANDOFF-CHAIN-本地启动zhi2-autonomy注册nacos-hop3-20261209-1717.md`；上游 hop2 `...hop2-20261209-1700.md`；文档第5节写 hop=3，本会话按 schedule 提醒为第4跳。
- 本会话（hop4）已完成：9606 无监听；改动后重建 `mvn -q -pl zhi2-autonomy/zhi2-autonomy-server -am -DskipTests install` EXIT=0（jar/class 17:16 新编译）；重启服务验三标志 `Started application` + `nacos registry ... zhi2-autonomy 192.168.1.129:9606 register finished` + 9606 LISTENING（PID 28740）。
- 自测未执行（进行中）：正查找历史 token/curl 命令；待直连 `http://127.0.0.1:9606/v2.0/autonomy/AppDecision/getMaintainResult`，参数 `{"decisionId":"2130548898501509120","idNumber":"320205199001010015"}`。
- 坑：构建前须停 9606（否则 `maven-dependency-plugin:copy-dependencies` 因 `target/lib/*.jar` 占用 EXIT=1，非编译错误）；杀进程用 `powershell -NoProfile -Command "...Stop-Process -Id <pid> -Force"`（`taskkill //PID` 在 MSYS 转义错）。
- 坑：网关域名 `unlimited.c.h5...dev.zhi.com` 指向 192.168.1.80/.30（远程实例）；自测必须直连 `127.0.0.1:9606`，勿用网关判断本机改动是否生效。
- 启动命令：`cd /d/repository/estate-manage && java -Dfile.encoding=UTF-8 -jar zhi2-autonomy/zhi2-autonomy-server/target/zhi2-autonomy-server.jar --spring.profiles.active=dev --spring.cloud.nacos.username=nacos --spring.cloud.nacos.password=<nacos-taicang-dev 凭据槽> --spring.cloud.nacos.config.server-addr=nacos.dev.zhi.com:8848 --spring.cloud.nacos.discovery.server-addr=nacos.dev.zhi.com:8848 --spring.cloud.nacos.config.namespace=wuxi-xishan-benefit --spring.cloud.nacos.discovery.namespace=wuxi-xishan-benefit --jpush.app-key=cc8ba890a794cb06364404c9 --jpush.master-secret=f39ae0e4cafe2ff723d834d1`（nohup 后台，日志 `/tmp/zhi2-autonomy-run6.log`）。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "项目任务",
  "name": "本地启动zhi2-autonomy注册nacos",
  "source_extraction_id": "cb17d253f98147bca96e3e57f2648fac",
  "version": 1,
  "memory_type": "entities"
}
-->