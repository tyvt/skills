# Summary
On 2026-12-08, the local zhi2-property service was restarted from the estate-manage target jar on port 9604 with Nacos discovery disabled; the 404 on parameterless GET was expected, and the service still did not provide /property/msg/page.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...21 | 3. **⑥⑩ 存量代码、②③ msgUrl 代码链路已摸清**（前序 hop17/18 结论，见第 7 节）。
22 | 4. **本地 property 服务已重新启动**：JAR `D:/repository/estate-manage/zhi2-property/zhi2-property-server/target/zhi2-property-server.jar`，命令 `java -Dfile.encoding=UTF-8 -Dspring.cloud.nacos.discovery.register=false -jar <jar> --server.port=9604`，日志 `$TEMP/property-local-hop18.log`，后台 job `bash-40ccea0f591d4b2d`，9604 已起（404 为 GET 无参预期）。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...58 | - **本地 property 服务不提供 /property/msg/page**（无 appMsg 代码，返回 total=0）；msg/page 走 common-framework 网关。...

<!-- MEMORY_FIELDS
{
  "event_name": "property_service_restarted",
  "goal": "Record service startup",
  "summary": "On 2026-12-08, the local zhi2-property service was restarted from the estate-manage target jar on port 9604 with Nacos discovery disabled; the 404 on parameterless GET was expected, and the service still did not provide /property/msg/page.",
  "ranges": "16-18,40",
  "source_extraction_id": "dbf4ebdf811a4efa8b2aa3ccf1029680",
  "version": 1,
  "memory_type": "events"
}
-->