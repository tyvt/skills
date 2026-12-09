# Summary
On 2026-12-09, the plan file `self-decision-range-compat-20261209.md` was approved and human_confirmed with approved_version 1. It required changing only `APPDecisionServiceImpl.selfDecisionRangeIds` to query candidates [plaintext idNumber, SM4 uppercase ciphertext], merge non-null decisionRangeIds from `listByIdNumberAndDecisionId`, change the fallback to `.in(getDecisionPlayerIdNumber, candidates)`, keep fail-closed behavior, and verify direct 9606 `getMaintainResult` returns decisionRangeId 2130548907108220989.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...[Notice: revision=883aba6b32c5d5602bbe760a176ced942352185bd7037942e7a9a62cdd62ee19; bytes=3271.]
1 | ---
2 | status: approved
3 | human_confirmed: true
4 | approved_sha256: c464a9ce40b619385dadc40a20c8235bce4476755a9ea85bb2ac4571f8090f0c
5 | approved_version: 1
6 | session: 本地启动zhi2-autonomy注册nacos-hop3
7 | ---
8 |
9 | # 计划：selfDecisionRangeIds 兼容明文/密文证件号...
...
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...23 | 仅改 `APPDecisionServiceImpl.selfDecisionRangeIds`（约 1002-1023 行）：
24 | 1. 取 `ctUser.getIdNumber()` 明文后构造候选列表 `[明文, SM4大写密文]`：加密开启且两者不同时保留两个，否则去重为单个；空证件号仍直接返回空列表。
25 | 2. 主路径：对候选逐个调用 `decisionPlayerService.listByIdNumberAndDecisionId(候选, decisionId)`，合并非空 `decisionRangeId` 并去重。
26 | 3. 回退路径：把单值 `.eq(getDecisionPlayerIdNumber, 明文)` 改为 `.in(getDecisionPlayerIdNumber, 候选列表)`，其余 `theState=VALID` + `decisionId` 条件不变。
27 | 4. 保持 fail-closed 安全口径：两条路径都查空仍返回空列表，不退化为按 decisionId 全量查；异常仍 catch 返回空并 warn。
28 |
29 | ## 验证计划
30 | - 重建 jar：`mvn -q -pl zhi2-autonomy/zhi2-autonomy-server -am -DskipTests install`（后台+日志监听，>30s 不前台直跑）。
31 | - 重启本机 9606（沿用交接文档第 6 节命令，nohup 后台），等约 28s 验 `Started application` + `nacos registry ... register finished` + 9606 LISTENING。
32 | - 直连 `http://127.0.0.1:9606/v2.0/autonomy/AppDecision/getMaintainResult` 用同 token 与参数，断言 `decisionRangeIds` 含 `2130548907108220989`。
33 | - 回归明文存储场景：候选含明文，确保原明文数据仍命中（若库内无明文样本则以逻辑审阅说明）。
[Notice: 33 items displayed; complete=true; TruncatedBy: none; nextOffset=34; omitted=0; matched=33; failed=0.]

<!-- MEMORY_FIELDS
{
  "event_name": "cipher_compat_plan",
  "goal": "Approve ciphertext compatibility plan",
  "summary": "On 2026-12-09, the plan file `self-decision-range-compat-20261209.md` was approved and human_confirmed with approved_version 1. It required changing only `APPDecisionServiceImpl.selfDecisionRangeIds` to query candidates [plaintext idNumber, SM4 uppercase ciphertext], merge non-null decisionRangeIds from `listByIdNumberAndDecisionId`, change the fallback to `.in(getDecisionPlayerIdNumber, candidates)`, keep fail-closed behavior, and verify direct 9606 `getMaintainResult` returns decisionRangeId 2130548907108220989.",
  "ranges": "115-117,128-135",
  "source_extraction_id": "802afe45eb1045288011d3caff1128cb",
  "version": 1,
  "memory_type": "events"
}
-->