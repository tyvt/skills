- 当前采用搭建最小 agentic harness 的口径，且已证网关 `http://127.0.0.1:3425/v1` 支持 tool_calls（实测 finish_reason=tool_calls）；不再按纯文本受控对照冒充真实 agent 成功率。
- 真实执行 harness 的取舍是评分与 runner 改造、成本会上升；本轮用户仍确认环境为搭建最小 agentic harness。
- 网关可达 35 模型、spent=0（未返回 pricing），成本按 token 计，别指望金额熔断。
- 报告仍须诚实标注执行环境局限，并在收尾 REPORT-v2 消化执行环境局限说明这一 P1。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B执行环境",
  "source_extraction_id": "95ee077ef07a4dea95fd97627ef99d26",
  "version": 1,
  "memory_type": "preferences"
}
-->