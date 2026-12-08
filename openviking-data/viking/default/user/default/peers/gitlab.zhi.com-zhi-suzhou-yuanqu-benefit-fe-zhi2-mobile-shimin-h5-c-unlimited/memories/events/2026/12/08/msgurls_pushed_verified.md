# Summary
On 2026-12-08, four zt1497 msgUrls were pushed to G end and DB-verified with 6 Zt1497SysMsg rows: Y msgId 2130202032359874561, J msgId 2130218134720749570, elect msgId 2130218295366787074, and decision msgId 2130218296100790274.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...10 |
11 | ## 已完成
12 | 1. **4 类 msgUrl 已推送 G 端并在 DB 核实**：`Zt1497SysMsg` JDBC 探针显示 6 行带 msgUrl，其中本跳新增 3 条：
13 |    - ③J `2130218134720749570` → `/pages_sinking_fund/apply-list?projectId=64162&stage=J`（`g_push.py add 64162 J` + `publish`，均 200）
14 |    - ⑥elect `2130218295366787074` → `/pages_owner/elect/ResultStatistics?id=64162`
15 |    - ⑩decision `2130218296100790274` → `/pages_owner/decision/common/ResultStatistics?id=64162`
16 |    - ②Y 存量 `2130202032359874561` → `apply-list?projectId=64162&stage=Y`（hop15 推）。
17 | 2. **4 类落地页实机截图**（magpie 自检全部有效非空、已 present+内嵌入会话）：
18 |    - `$TEMP/zt1497-jump-elect-20261208-164111.png`（51052B）：结果统计/选举结果正常渲染。
19 |    - `$TEMP/zt1497-jump-decision-20261208-164111.png`（115139B）：统计结果/表决结果正常渲染。
20 |    - `$TEMP/zt1497-jump-y-20261208-164111.png` / `-j-`（各 32580B）：路由正确落到「维修申请」页，但显示「网络异常，请点击重试」，即 ②③ 数据接口 401 限制。
21 | 3. **⑥⑩ 存量代码、②③ msgUrl 代码链路已摸清**（前序 hop17/18 结论，见第 7 节）。
22 | 4. **本地 property 服务已重新启动**：JAR `D:/repository/estate-manage/zhi2-property/zhi2-property-server/target/zhi2-property-server....
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...49 | - 建表：T_MSG_READ_RECORD 已存在（ZHISHU_PROPERTY，10 行）；/read 接口前序 10 条 Updates:1 通过。
50 | - 4 类 msgUrl：G 端推送 200 + DB 6 行核实通过；...

<!-- MEMORY_FIELDS
{
  "event_name": "msgurls_pushed_verified",
  "goal": "Verify four msgUrls",
  "summary": "On 2026-12-08, four zt1497 msgUrls were pushed to G end and DB-verified with 6 Zt1497SysMsg rows: Y msgId 2130202032359874561, J msgId 2130218134720749570, elect msgId 2130218295366787074, and decision msgId 2130218296100790274.",
  "ranges": "9-16,32",
  "source_extraction_id": "dbf4ebdf811a4efa8b2aa3ccf1029680",
  "version": 1,
  "memory_type": "events"
}
-->