# Summary
On 2026-12-09, a getMaintainResult request for decisionId 2130548898501509120 returned empty decisionRangeIds even when called directly against local port 9606. A DB query of T_DECISION_PLAYER for that decisionId returned 0 rows, leading to the conclusion that the self-check fallback found no matching participation or vote records.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...Address:  192.168.1.30
=== direct local 9606 ===
{"code":200,"msg":"操作成功","data":{"decisionId":"2130548898501509120","decisionManageId":null,"decisionCode":"TPBJ20261209000003","complexId":"2016093095374884865","complexName":"花海家园","decisionTitle":"一般表决20261209测试8","decisionMatter":"一般表决20261209测试8一般表决20261209测试8","relBusiness":null,"decisionType":"NORMAL","decisionStartTime":"2026-12-09 15:52:12","decisionEndTime":"2026-12-11 23:59:59","decisionState":"2","decisionPlayerId":null,"idNumber":"320205199001010015","decisionRangeId":null,"decisionRangeIds":[],"filterChar":null,"minOptionNum":1,"mixOptionNum":1,"decisionWay":null,"filterDecisionType":null,"optionGroupList":null,"appOptionResults":null,"optionGroupResultList":null,"myOptionGroupList":null,"myOptionList":null,"decisionOptionResponseList":[],"decisionOptionResponseAllList":[],"decisionResponseList":null,"optionNum":3,"result":null,"resultExplain":null,"voteMsg":null,"decisionBusinessType":"4","decisionTypeList":null,"businessTypeList":null,"decisionTypeBS":null,"filterJSCS":null,"pjIdNumber":null,"decisionSortWeightList":null,"createTime":"2026-12-09 14:23:35","isWaiver":null,"isDoing":null,"waiverOption":null,"relBusinessType":"4","houseId":null,"ownerFileList":null,"optionType":null,"decisionSort":null,"remark":null}}
HTTP=200 TIME=0.024060

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom=D:\repository\estate-manage; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java (Lines 975-1030 of 1333) ===
[Notice: revision=f6c61ff30bf2e693c9ef6cdb05673e120a596ff1186a2d0be79589e30e33e71c; bytes=72534.]
975 |      */
976 |     @Override
977 |     public DecisionView getMaintainResult(DecisionView decisionView) {
978 |         Long decisionId = decisionView.getDecisionId();
979 |         Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
980 |         if (!ObjectUtils.isEmpty(decision)) {
981 |             BeanUtils.copyProperties(decision, decisionView);
982 |         }
983 |         // 后端自查登录人决策范围，彻底不依赖前端传参；空/异常 fail-closed 返回空列表
984 |         decisionView.setDecisionRangeIds(selfDecisionRangeIds(decisionId));
985 |         if (decisionWeightCalculateVersion.equals("v2")) {
986 |             selectOptionH5V2(decisionView);
987 |         } else {
988 |             selectOptionH5(decisionView);//上次选择的选项IdList
989 |         }
990 |         return decisionView;
991 |     }
992 |
993 |     /**
994 |      * 后端自查登录人在指定表决下的决策范围ID列表。
995 |      * 优先按 t_decision_player.id_number 与登录人 getIdNumber() 自查；
996 |      * 查空时回退按 t_decision_response（theState=VALID + decisionId + decisionPlayerIdNumber=登录人证件号）
997 |      * 反查决策范围ID，兼容 t_decision_player 无记录但已真实投票的表决。
998 |      * 未登录/空证件号/回退仍查空/异常一律 fail-closed 返回空列表，禁止退化为按 decisionId 全量查。
999 |      */
1000 |     private List<Long> selfDecisionRangeIds(Long decisionId) {
1001 |         try {
1002 |             CtUserLoginInfo ctUser = SecurityUtils.getCtUserLoginInfo();
1003 |             if (ctUser == null || StrUtil.isBlank(ctUser.getIdNumber())) {
1004 |                 return new ArrayList<>();
1005 |             }
1006 |             List<DecisionPlayer> players = decisionPlayerService
1007 |                     .listByIdNumberAndDecisionId(ctUser.getIdNumber(), decisionId);
1008 |             if (!CollectionUtils.isEmpty(players)) {
1009 |                 return players.stream().map(DecisionPlayer::getDecisionRangeId)
1010 |                         .filter(java.util.Objects::nonNull).distinct().collect(Collectors.toList());
1011 |             }
1012 |             // t_decision_player 无记录时回退按投票记录反查决策范围ID，保留不信任前端 rangeId 的安全口径
1013 |             List<DecisionResponse> responses = decisionResponseMapper.selectList(
1014 |                     new LambdaQueryWrapper<DecisionResponse>()
1015 |                             .eq(DecisionResponse::getTheState, DataConstants.TheState.VALID)
1016 |                             .eq(DecisionResponse::getDecisionId, decisionId)
1017 |                             .eq(DecisionResponse::getDecisionPlayerIdNumber, ctUser.getIdNumber())
1018 |             );
1019 |             if (CollectionUtils.isEmpty(responses)) {
1020 |                 return new ArrayList<>();
1021 |             }
1022 |             return responses.stream().map(DecisionResponse::getDecisionRangeId)
1023 |                     .filter(java.util.Objects::nonNull).distinct().collect(Collectors.toList());
1024 |         } catch (Exception e) {
1025 |             logger.warn("selfDecisionRangeIds 自查决策范围失败, decisionId={}", decisionId, e);
1026 |             return new ArrayList<>();
1027 |         }
1028 |     }
1029 |
1030 |     /**
[Notice: 56 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1031; omitted=303; matched=1333; failed=0.]
...
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 达梦表名大写。用 `SELECT *` 避开列名大小写猜测，直接看两表对该 decisionId 的记录。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: | PLATFORM_TENANT_ID | DEPT_ID | DECISION_PLAYER_ID | DECISION_PLAYER_NAME | DECISION_ID | DECISION_RANGE_ID | ID_NUMBER | PHONE | APPROVE_STATE | BIZ_STATE | THE_STATE | CREATE_USER | CREATE_TIME | UPDATE_USER | UPDATE_TIME | RECORD_USER | RECORD_TIME | REVISION | EXTERNAL_ID | REMARK | FROM_FLAG | ID_NUMBER2 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
(0 rows, 4ms)

<!-- MEMORY_FIELDS
{
  "event_name": "empty_range_diagnosis",
  "goal": "Diagnose empty decision ranges",
  "summary": "On 2026-12-09, a getMaintainResult request for decisionId 2130548898501509120 returned empty decisionRangeIds even when called directly against local port 9606. A DB query of T_DECISION_PLAYER for that decisionId returned 0 rows, leading to the conclusion that the self-check fallback found no matching participation or vote records.",
  "ranges": "21,41-69,121-123",
  "source_extraction_id": "5edd80998b2243a18c8484bfc344b83c",
  "version": 1,
  "memory_type": "events"
}
-->