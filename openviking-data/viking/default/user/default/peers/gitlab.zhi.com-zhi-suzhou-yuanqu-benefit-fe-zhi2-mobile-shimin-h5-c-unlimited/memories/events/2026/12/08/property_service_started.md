# Summary
On 2026-12-08, the local zhi2-property service was built with 'mvn -pl zhi2-property-server -am clean package -DskipTests -q' and started from D:/repository/estate-manage/zhi2-property/zhi2-property-server/target/zhi2-property-server.jar using java -Dfile.encoding=UTF-8 -Dspring.cloud.nacos.discovery.register=false with --server.port=9604 (job bash-98a5f1e846be49ed); clean build was required to avoid stale PubLedgerMapper.xml referencing the deleted PubLedgerListDto, UTF-8 encoding was required to avoid Nacos MalformedInputException, and discovery had to stay enabled with register=false or Feign could not find common-framework (503).
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...xml` 引用已删除类 `PubLedgerListDto` 致启动失败）；JAR=`D:/repository/estate-manage/zhi2-property/zhi2-property-server/target/zhi2-property-server.jar`；启动命令 `java -Dfile.encoding=UTF-8 -Dspring.cloud.nacos.discovery.register=false -jar <jar> --server.port=9604`（当前后台 job `bash-98a5f1e846be49ed`，另加过 `-Dliquibase.should-run=true -Dspring.liquibase.should-run=true`，无效）。Nacos dev 可达（192.168.1.71:8848），配置可读；必须 `file.encoding=UTF-8`，否则 Nacos 配置 `MalformedInputException`；...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...49 | - 禅道回写/提交推送/产物清理：未进行。
50 |
51 | ## 已知坑与禁止重做
52 | - 本地 property 必须 `mvn clean package`（残留 mapper XML 引用 `PubLedgerListDto` 已删除类）；...

<!-- MEMORY_FIELDS
{
  "event_name": "property_service_started",
  "goal": "record local service setup",
  "summary": "On 2026-12-08, the local zhi2-property service was built with 'mvn -pl zhi2-property-server -am clean package -DskipTests -q' and started from D:/repository/estate-manage/zhi2-property/zhi2-property-server/target/zhi2-property-server.jar using java -Dfile.encoding=UTF-8 -Dspring.cloud.nacos.discovery.register=false with --server.port=9604 (job bash-98a5f1e846be49ed); clean build was required to avoid stale PubLedgerMapper.xml referencing the deleted PubLedgerListDto, UTF-8 encoding was required to avoid Nacos MalformedInputException, and discovery had to stay enabled with register=false or Feign could not find common-framework (503).",
  "ranges": "12-15,33",
  "source_extraction_id": "e5615bf70e654ae184accc5aa0c3b504",
  "version": 1,
  "memory_type": "events"
}
-->