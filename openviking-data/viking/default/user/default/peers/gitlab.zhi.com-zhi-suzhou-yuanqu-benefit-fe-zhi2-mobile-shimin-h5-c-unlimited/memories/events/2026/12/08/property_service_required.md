# Summary
On 2026-12-08, the user instructed that zhi2-property must be started locally to verify the announcement mark-read chain, overriding earlier handoff guidance that no local property service existed and not to search locally; this local-testing requirement must not be skipped.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...9 | - hop15 用户选择：**「先修复已读接口500再提交」**，即修 500 → 解决 /read 404 → 重验 UI → 验证门 → 提交推送 + 禅道回写附图。
10 | - hop16 用户新指令（覆盖旧交接文档「本地无 property 服务、勿本地找」）：**「你本地启动property服务测试啊」**——必须本地启动 zhi2-property 验证已读链路。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...59 | - 勿在本地硬找远程 172.10.12.20 部署；用户已改为本地启动测试。
60 | - 前端 build 与 JVM 同时跑会 OOM；build 前先停 JVM。
61 |
62 | ## 新会话第一步...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...29 | - 完成判定＝已读接口 200 + 红点消失 + 深链（hop15 已过） + 用户确认 + 提交推送 + 禅道 1497 附图回写 + 临时 nginx 还原 + 本地服务停 + 产物清零。...

<!-- MEMORY_FIELDS
{
  "event_name": "property_service_required",
  "goal": "confirm local service testing",
  "summary": "On 2026-12-08, the user instructed that zhi2-property must be started locally to verify the announcement mark-read chain, overriding earlier handoff guidance that no local property service existed and not to search locally; this local-testing requirement must not be skipped.",
  "ranges": "5,39,58",
  "source_extraction_id": "e5615bf70e654ae184accc5aa0c3b504",
  "version": 1,
  "memory_type": "events"
}
-->