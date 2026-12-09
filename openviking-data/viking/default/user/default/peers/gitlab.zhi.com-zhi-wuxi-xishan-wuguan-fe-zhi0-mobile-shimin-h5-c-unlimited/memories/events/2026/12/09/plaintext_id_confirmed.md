# Summary
The implementation analysis confirmed that t_decision_player.id_number uses plaintext ID-card values, compared with IDCARD18TO15(upper(id_number)) against the login user's plaintext ID number.
# 2026-12-09 (Wednesday) ChatLog:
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
  "event_name": "plaintext_id_confirmed",
  "goal": "Confirm ID format",
  "summary": "The implementation analysis confirmed that t_decision_player.id_number uses plaintext ID-card values, compared with IDCARD18TO15(upper(id_number)) against the login user's plaintext ID number.",
  "ranges": "148-177",
  "source_extraction_id": "22d105c761254f34abcc37e11c736391",
  "version": 1,
  "memory_type": "events"
}
-->