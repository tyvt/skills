# zentao3021-floorplan-ui100 交接链路
苏州市房地产监测V3 的楼盘表 UI100% 链路用于推进 code.html 基准对齐与遗留待办交接，未完成项非空时不得主动停止。

## 规则与约束
- AGENTS.md P0（2026-11-23）规定链路不设上限；文档与提醒中写的 `maxHops=10` 不作为停止依据，未完成不得因跳数终止。
- 文档豁免截图与前端验证门 P0（强制截图+用户确认）冲突时，按文档仅口头回报、不截图/提交/推送/部署，但保留 computed style 验证要求。
- 上一步 32k 上下文未命中主因是长 instructions 注入；后续只用窄 grep/窄读。
- 交接 prompt 只保留四项、不带 `maxHops`、用 `new_once`；四项为文档路径、第9节、chain 元信息、一句目标。

## 交接记录
- 2026-12-02 已按 P0 写出 hop2 文档 `D:/plan/苏州市房地产监测V3/HANDOFF-CHAIN-zentao3021-floorplan-ui100-hop2-20261202-1639.md`；链路 `zentao3021-floorplan-ui100` 为 hop=2，未完成项非空继续。
- hop2 下一跳会话 `session-bdaeb328-59e2-4f0c-bd6c-7ba5ce3d9a1b`，计划触发 `2026-12-02 16:46:24`（Asia/Shanghai）。
- hop3 文档写入 `D:\plan\苏州市房地产监测V3\HANDOFF-CHAIN-zentao3021-floorplan-ui100-hop3-20261202-1710.md`，chain_id=zentao3021-floorplan-ui100，hop=3；下一跳约18秒后投递，schedule id=`schedule-bf1e5bb0-76d0-4fd3-9b1d-e3dd5d406778`，target=new_once，用于回报最后一次房号字号改动并请用户实机确认。
- 2026-12-02 成本触顶后按 session-handoff 写 hop4 文档 `D:\plan\苏州市房地产监测V3\HANDOFF-CHAIN-zentao3021-floorplan-ui100-hop4-20261202-1731.md`；文档9节、hop=4、未完成项非空。
- hop4 下一跳 `schedule-ceed0739…`（原文截断）计划 17:31:59 投递到新会话，target=new_once；链路未终止（hop4<10、第4节非空），按 P0 不得因跳数主动停止。
- 2026-12-02 hop=5 完成新需求「外层整体的边框线也要加一下」：预售合同签订页新增 `.fp-outer-frame` 包裹项目名称工具条+楼盘表格子，用户 localhost:8082 实机确认可见；未完成项清零，链路 `zentao3021-floorplan-ui100` 终止、不排下一跳。按交接文档用户豁免：不截图/提交/推送/禅道回写。

<!-- MEMORY_FIELDS
{
  "category": "前端任务",
  "name": "楼盘表UI交接链路",
  "source_extraction_id": "0236da0293444fefbc93aaeb2f02fb84",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->