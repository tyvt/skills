# Summary
On 2026-12-09, a direct self-test against the local zhi2-autonomy service on port 9606 for decisionId=2130548898501509120 returned HTTP=200 with decisionRangeIds:["2130548907108220989"], non-empty and containing the target ID. This confirmed the plaintext/SM4-uppercase-ciphertext compatibility fix in APPDecisionServiceImpl.java:1006-1032, where selfDecisionRangeIds builds [plaintext, SM4 ciphertext] candidates queried by both main and fallback paths with merge and dedup; the approved plan was self-decision-range-compat-20261209.md (sha256=c464a9ce...), and gateway-side re-test remained pending because the gateway domain resolves to remote instances 192.168.1.80/.30.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
curl_exit=0
{"code":200,"msg":"操作成功","data":{"decisionId":"2130548898501509120","decisionManageId":null,"decisionCode":"TPBJ20261209000003","complexId":"2016093095374884865","complexName":"花海家园","decisionTitle":"一般表决20261209测试8","decisionMatter":"一般表决20261209测试8一般表决20261209测试8","relBusiness":null,"decisionType":"NORMAL","decisionStartTime":"2026-12-09 15:52:12","decisionEndTime":"2026-12-11 23:59:59","decisionState":"2","decisionPlayerId":null,"idNumber":"320205199001010015","decisionRangeId":null,"decisionRangeIds":["2130548907108220989"],"filterChar":null,"minOptionNum":1,"mixOptionNum":1,"decisionWay":null,"filterDecisionType":null,"optionGroupList":null,"appOptionResults":null,"optionGroupResultList":null,"myOptionGroupList":null,"myOptionList":null,"decisionOptionResponseList":[{"createUser":"admin","createTime":"2026-12-09 15:52:39","updateUser":null,"updateTime":null,"deptId":null,"theState":"0","bizState":"0","approveState":null,"recordTime":null,"recordUser":null,"remark":null,"externalId":null,"dataScope":null,"decisionOptionResponseId":"2130571311440207874","decisionResponseId":"2130571311117246465","decisionOptionId":"2130548898795110400","decisionOptionName":"同意","score":"1","goal":"1","platformTenantId":null,"revision":null,"sort":"","signature":"/zhi2-dev/2026/u/1/f/0b027918-0f59-4be3-b96f-77403da952c2.png","decisionResponseIds":null,"decisionPlayerName":"测试业主"}],"decisionOptionResponseAllList":[{"decisionOptionResponseId":"2130571311440207874","decisionResponseId":"2130571311117246465","decisionOptionId":"2130548898795110400","decisionOptionName":"同意","score":"1","goal":"1","sort":"","signature":"/zhi2-dev/2026/u/1/f/0b027918-0f59-4be3-b96f-77403da952c2.png","decisionPlayerName":"测试业主","createTime":"2026-12-09 15:52:39"}],"decisionResponseList":null,"optionNum":3,"result":null,"resultExplain":null,"voteMsg":null,"decisionBusinessType":"4","decisionTypeList":null,"businessTypeList":null,"decisionTypeBS":null,"filterJSCS":null,"pjIdNumber":null,"decisionSortWeightList":null,"createTime":"2026-12-09 14:23:35","isWaiver":null,"isDoing":null,"waiverOption":null,"relBusinessType":"4","houseId":null,"ownerFileList":null,"optionType":null,"decisionSort":null,"remark":null}}
HTTP=200 TIME=0.046423

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 自测通过：`decisionRangeIds:["2130548907108220989"]`，非空且含目标 ID，HTTP=200。第 4 节未完成项已清零 → 链路终止，不排下一跳。
...
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 链路终止（任务完成）：第 4 节未完成项已全部清空，按 reminder 约定不排下一跳。

**目标达成**（hop 4，chain_id=本地启动zhi2-autonomy注册nacos）
- 改动后重建：`mvn -q -pl zhi2-autonomy/zhi2-autonomy-server -am -DskipTests install` → **EXIT=0**，class/jar 时间戳 17:16，日志 `/tmp/zhi2-rebuild-hop4.log`。
- 重启本机 9606：三标志齐 — `Started application in 17.132s`、`nacos registry, DEFAULT_GROUP zhi2-autonomy 192.168.1.129:9606 register finished`、9606 LISTENING（PID 28740）。日志 `/tmp/zhi2-autonomy-run-hop4.log`。
- 直连自测：`POST http://127.0.0.1:9606/.../getMaintainResult`，同 token/参数 → **HTTP=200**，`decisionRangeIds:["2130548907108220989"]`（非空且含目标 ID），`TIME=0.046s`。证据 `/tmp/zhi2-selftest-hop4.txt`。明文/密文兼容修复生效，fail-closed 口径不变。

**关键证据**
- 改动：`APPDecisionServiceImpl.java:1006-1032` selfDecisionRangeIds 构造 `[明文, SM4大写密文]` 候选，主路径/回退路径均按候选查，合并去重。
- 计划：`self-decision-range-compat-20261209.md`（approved、human_confirmed、sha256=c464a9ce…）。

**待定项**
- 服务保持运行（PID 28740）供你测试；后台 job `bash-01cb8efd81cb411a` 刻意不终止（终止会连带杀掉服务）。
- 本次为**本机直连**验证；网关域名解析到远程实例（192.168.1.80/.30），你在网关侧复测同一 `decisionId` 是否非空，取决于该远程实例是否已部署含本次改动的 jar —— 这不在本地链路范围内。
- 改动受 git 管理，未提交（你未要求）；如需回滚 `git revert` 即可。

<!-- MEMORY_FIELDS
{
  "event_name": "decision_range_fix_verified",
  "goal": "Verify decisionRangeIds fix",
  "summary": "On 2026-12-09, a direct self-test against the local zhi2-autonomy service on port 9606 for decisionId=2130548898501509120 returned HTTP=200 with decisionRangeIds:[\"2130548907108220989\"], non-empty and containing the target ID. This confirmed the plaintext/SM4-uppercase-ciphertext compatibility fix in APPDecisionServiceImpl.java:1006-1032, where selfDecisionRangeIds builds [plaintext, SM4 ciphertext] candidates queried by both main and fallback paths with merge and dedup; the approved plan was self-decision-range-compat-20261209.md (sha256=c464a9ce...), and gateway-side re-test remained pending because the gateway domain resolves to remote instances 192.168.1.80/.30.",
  "ranges": "41-42,46-51",
  "source_extraction_id": "65dd2a02235342f7ae697ff9eb959a8b",
  "version": 1,
  "memory_type": "events"
}
-->