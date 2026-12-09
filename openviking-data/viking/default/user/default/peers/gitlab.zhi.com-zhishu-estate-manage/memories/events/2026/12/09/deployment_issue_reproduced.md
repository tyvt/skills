# Summary
On 2026-12-09, the user reported deployment was still incorrect; a curl to getMaintainResult with decisionId=2130548898501509120 returned decisionRangeIds empty, showing new code 9cde2b08 was not effective in the dev environment.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...20 | 2. 用户新增反馈「我部署了还是不对」——已复现拿到事实：用户贴的 curl 调 `http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com/api/v2.0/autonomy/AppDecision/getMaintainResult`（Bearer token + `{"decisionId":"2130548898501509120","idNumber":"320205199001010015"}`），返回 HTTP 200 `{"code":200,"msg":"操作成功","data":{...,"decisionRangeIds":[]}}`。**decisionRangeIds 仍为空**——部署环境跑的是旧逻辑/旧实例，新代码（9cde2b08）未在该环境生效。下一步核心：确认该 dev 环境 zhi2-autonomy 部署实例是否已用新 jar 重启、网关是否路由到旧实例（参照记忆：Nacos 曾有新旧两个 9606 实例 192.168.1.129 与 172.10.12.20，旧实例致路由异常）。...

<!-- MEMORY_FIELDS
{
  "event_name": "deployment_issue_reproduced",
  "goal": "Diagnose deployment issue",
  "summary": "On 2026-12-09, the user reported deployment was still incorrect; a curl to getMaintainResult with decisionId=2130548898501509120 returned decisionRangeIds empty, showing new code 9cde2b08 was not effective in the dev environment.",
  "ranges": "66-68",
  "source_extraction_id": "7377997352ab4d3ab84153c91f4d2a10",
  "version": 1,
  "memory_type": "events"
}
-->