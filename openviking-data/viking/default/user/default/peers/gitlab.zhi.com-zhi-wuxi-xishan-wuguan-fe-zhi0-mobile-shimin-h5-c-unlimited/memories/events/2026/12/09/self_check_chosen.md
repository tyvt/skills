# Summary
The implementation analysis chose the local listByIdNumberAndDecisionId self-check scope after verifying its existing calls in APPDecisionServiceImpl and DecisionResponseServiceImpl.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=521; skippedFiles=521; skipReasons={"excluded":4,"pattern":519}; matchedObserved=2; matchedTotal=2.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionPlayer\service\DecisionPlayerService.java
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionPlayer\service\impl\DecisionPlayerServiceImpl.java
[Notice: 2 items displayed; complete=true; TruncatedBy: none; nextOffset=2; omitted=0; failed=0.]
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=521; skippedFiles=51; skipReasons={"excluded":4,"pattern":49}; matchedObserved=5; matchedTotal=5.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java:1230 |             List<DecisionPlayer> players = decisionPlayerService.listByIdNumberAndDecisionId(idNumber, decisionResponse.getDecisionId());
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java:1545 |         List<DecisionPlayer> decisionPlayers = decisionPlayerService.listByIdNumberAndDecisionId(idNumber, decisionId);
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionPlayer\service\DecisionPlayerService.java:31 |     List<DecisionPlayer> listByIdNumberAndDecisionId(String idNumber, Long decisionId);
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionPlayer\service\impl\DecisionPlayerServiceImpl.java:52 |     public List<DecisionPlayer> listByIdNumberAndDecisionId(String idNumber, Long decisionId) {
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionResponse\service\impl\DecisionResponseServiceImpl.java:291 |             List<DecisionPlayer> players = decisionPlayerService.listByIdNumberAndDecisionId(idNumber, decisionResponse.getDecisionId());
[Notice: 5 items displayed; complete=true; TruncatedBy: none; nextOffset=5; omitted=0; total=5; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: pull 带来的新代码里，`listByIdNumberAndDecisionId` 已在 `:1230 / :1545` 被调用——需确认远程是否已部分实现自查及加密口径，避免重复造轮子。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java (Lines 1215-1274 of 1703) ===
[Notice: revision=2fd5980b274f7419528170444a951abb9d72be999749c6b0ab181ec505d036fa; bytes=92785.]
1215 |         if (StrUtil.isBlank(idNumber) && SecurityUtils.isLogin()) {
1216 |             idNumber = SecurityUtils.getCtUserLoginInfo().getIdNumber();
1217 |         }
1218 |
1219 |         Long decisionRangeId = decisionView.getDecisionRangeId();
1220 |
1221 |         DecisionResponse decisionResponse = new DecisionResponse();
1222 |         decisionResponse.setDecisionId(decisionId);
1223 |         decisionResponse.setDecisionRangeId(decisionRangeId);
1224 |         decisionResponse.setTheState(DataConstants.TheState.VALID);
1225 |         //            decisionResponse.setBizState(DataConstants.BizState.FINISHED);
1226 |         List<DecisionResponse> decisionResponses = decisionResponseMapper.selectTMfDecisionRecordList(
1227 |                 decisionResponse);
1228 |         List<Long> playerIds = new ArrayList<>();
1229 |         if (idNumber != null) {
1230 |             List<DecisionPlayer> players = decisionPlayerService.listByIdNumberAndDecisionId(idNumber, decisionResponse.getDecisionId());
1231 |             playerIds = players.stream().map(DecisionPlayer::getDecisionPlayerId).distinct().collect(Collectors.toList());
1232 |         }
1233 |         // 不是本人的响应，不展示签名
1234 |         for (DecisionResponse respons : decisionResponses) {
1235 |             if (!playerIds.contains(respons.getDecisionPlayerId())) {
1236 |                 respons.setSignature(null);
1237 |             }
1238 |         }
1239 |
1240 |         List<DecisionResponseVo> vos = BeanUtil.copyToList(decisionResponses, DecisionResponseVo.class);
1241 |         decisionView.setDecisionResponseList(vos);
1242 |         Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
1243 |         BeanUtils.copyProperties(decision, decisionView);
1244 |
1245 |         DecisionOption decisionOption = new DecisionOption();
1246 |         decisionOption.setDecisionId(decisionId);
1247 |         decisionOption.setTheState(DataConstants.TheState.VALID);
1248 |         List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
1249 |
1250 |         List<DecisionOptionResponse> decisionOptionResponses = listLastDecisionOptionResponse(decisionView, playerIds);//上次选择的选项IdList
1251 |         decisionView.setDecisionOptionResponseList(decisionOptionResponses);
1252 |         decisionView.setMyOptionList(optionList);
1253 |
1254 |         return decisionView;
1255 |     }
1256 |
1257 | //    @Override
1258 | //    public List<AppActNumVO> selectActNum(DecisionView decisionView) {
1259 | //        List<AppActNumVO> list = new ArrayList<>();
1260 | //        String idNumber = decisionView.getIdNumber();
1261 | //
1262 | //        List<String> stringList = Arrays.asList("业主表决", "业委会选举", "监委会选举");
1263 | //        if (StringUtils.isBlank(idNumber)) {
1264 | //            logger.info("权利人证件号为空");
1265 | //            for (String name : stringList) {
1266 | //                AppActNumVO appActNumVO = new AppActNumVO();
1267 | //                appActNumVO.setName(name);
1268 | //                appActNumVO.setNum(0);
1269 | //                list.add(appActNumVO);
1270 | //            }
1271 | //        } else {
1272 | //            for (String name : stringList) {
1273 | //                AppActNumVO appActNumVO = new AppActNumVO();
1274 | //                appActNumVO.setName(name);
[Notice: 60 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1275; omitted=429; matched=1703; failed=0.]
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java (Lines 1525-1554 of 1703) ===
[Notice: revision=2fd5980b274f7419528170444a951abb9d72be999749c6b0ab181ec505d036fa; bytes=92785.]
1525 |         List<DecisionOptionResponse> decisionOptionResponses = decisionOptionResponseMapper.selectTMfOptionDecisionList(
1526 |                 decisionOptionResponse);
1527 |         return decisionOptionResponses;
1528 |
1529 |     }
1530 |
1531 |
1532 |     /**
1533 |      * 查询每个选项下的其他附件
1534 |      */
1535 |     @Override
1536 |     public List<AttachmentVo> listDecisionOptionFile(AttachmentRequestVo requestVo) {
1537 |         if (ObjectUtil.isNotEmpty(requestVo.getBusId())) {
1538 |             return remoteAttachmentService.list(requestVo).getCheckedData();
1539 |         }
1540 |         return new ArrayList<>();
1541 |     }
1542 |
1543 |     @Override
1544 |     public Long getDecisionRangeId(Long decisionId, String idNumber) {
1545 |         List<DecisionPlayer> decisionPlayers = decisionPlayerService.listByIdNumberAndDecisionId(idNumber, decisionId);
1546 |         if (!CollectionUtils.isEmpty(decisionPlayers)) {
1547 |             return decisionPlayers.get(0).getDecisionRangeId();
1548 |         }
1549 |         return null;
1550 |     }
1551 |
1552 |     @Override
1553 |     public List<Long> listDecisionRangeId(Long decisionId) {
1554 |         Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
[Notice: 30 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=1555; omitted=149; matched=1703; failed=0.]
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionPlayer\service\impl\DecisionPlayerServiceImpl.java (Lines 45-74 of 108) ===
[Notice: revision=a517eda0fe36e45cd51e78bd50ad82f65a394412fb7e270ca639de706e264195; bytes=3678.]
45 |     @Override
46 |     public List<DecisionPlayer> list(DecisionPlayer decisionPlayer) {
47 |         decisionPlayer.setTheState(DataConstants.TheState.VALID);
48 |         return decisionPlayerMapper.selectTMfDecisionPlayerList(decisionPlayer);
49 |     }
50 |
51 |     @Override
52 |     public List<DecisionPlayer> listByIdNumberAndDecisionId(String idNumber, Long decisionId) {
53 |         DecisionPlayer decisionPlayer = new DecisionPlayer();
54 |         decisionPlayer.setIdNumber(idNumber);
55 |         decisionPlayer.setTheState(DataConstants.TheState.VALID);
56 |         decisionPlayer.setDecisionId(decisionId);
57 |         return decisionPlayerMapper.selectTMfDecisionPlayerList(decisionPlayer);
58 |     }
59 |
60 |     /**
61 |      * 新增决策需参与人
62 |      *
63 |      * @param decisionPlayer 决策需参与人
64 |      * @return 结果
65 |      */
66 |     @Override
67 |     public int add(DecisionPlayer decisionPlayer) {
68 |         decisionPlayer.setTheState(DataConstants.TheState.VALID);
69 |         decisionPlayer.setCreateUser(SecurityUtils.getUsername());
70 |         decisionPlayer.setCreateTime(DateUtils.getNowDate());
71 |         return decisionPlayerMapper.insertTMfDecisionPlayer(decisionPlayer);
72 |     }
73 |
74 |     /**
[Notice: 30 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=75; omitted=34; matched=108; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 关键口径待确认：计划要求写代码前核对 `t_decision_player.id_number` 与登录人证件号的明文/SM4 口径。查 mapper 对 idNumber 的处理。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=26; skippedFiles=24; skipReasons={"pattern":24}; matchedObserved=22; matchedTotal=22.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:11 |         <result property="idNumber" column="id_number"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:34 |                id_number,
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:66 |             <if test="idNumber != null  and idNumber != ''">
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:67 |                 and IDCARD18TO15(upper(id_number)) = IDCARD18TO15(upper(#{idNumber}))
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:142 |           and (id_number = #{idNumber} or id_number = IDCARD18TO15(#{idNumber}))
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:161 |             <if test="idNumber != null">id_number,
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:203 |             <if test="idNumber != null">#{idNumber},
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:249 |             <if test="idNumber != null">id_number =
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:250 |                 #{idNumber},
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:349 |         id_number,
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:371 |             #{item.idNumber,jdbcType=VARCHAR},
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:417 |                upper(LISTAGG(IDCARD18TO15(a.id_number), ',') WITHIN GROUP (ORDER BY a.id_number)) pjIdNumber
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionPlayerMapper.xml:429 |             and id_number = #{idNumber}
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:11 |         <result property="decisionPlayerIdNumber" column="decision_player_id_number"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:40 |                decision_player_id_number,
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:86 |                 and IDCARD18TO15(upper(decision_player_id_number)) = IDCARD18TO15(upper(#{decisionPlayerIdNumber
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:149 |             <if test="idNumberList != null and idNumberList.size>0">
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:150 |                 and decision_player_id_number in
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:151 |                 <foreach collection="idNumberList" open="(" separator="," close=")" item="item">
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:188 |             <if test="decisionPlayerIdNumber != null">decision_player_id_number,
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:301 |             <if test="decisionPlayerIdNumber != null">decision_player_id_number =
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:403 |                 <if test="item.decisionPlayerIdNumber != null">decision_player_id_number =
[Notice: 22 items displayed; complete=true; TruncatedBy: none; nextOffset=22; omitted=0; total=22; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 关键口径已确认：`DecisionPlayerMapper.xml:67` 用明文 `IDCARD18TO15(upper(id_number))` 比对，现有代码（`:1545`/`:1230`）也以登录人明文证件号传入且功能在用 → `t_decision_player.id_number` 为明文口径，与登录人 `getIdNumber()` 一致。按计划二选一，采用本地 `listByIdNumberAndDecisionId` 自查范围。

开始实施三处改动。先改 `DecisionView` 加承载字段、`getMaintainResult` 加自查范围。

<!-- MEMORY_FIELDS
{
  "event_name": "self_check_chosen",
  "goal": "Choose self-check scope",
  "summary": "The implementation analysis chose the local listByIdNumberAndDecisionId self-check scope after verifying its existing calls in APPDecisionServiceImpl and DecisionResponseServiceImpl.",
  "ranges": "71-177",
  "source_extraction_id": "22d105c761254f34abcc37e11c736391",
  "version": 1,
  "memory_type": "events"
}
-->