# Summary
On 2026-12-09, while investigating why the "我的决策" decision-record list showed other owners' names including 周正清 and 吴灵燕, the investigation found that the `huishan` branch has no `maskPlayerNames` symbol and lacks the BUG #5508 name-masking fix present only on `yuanqu-wg`. The `huishan` branch intentionally returns other owners' records through optimization 35316, which queries by house instead of participant id, and `selectTMfDecisionRecordList` (`DecisionResponseMapper.xml:66`) has no `decision_id` filter in its first `<where>` clause. The user rejected the co-owner explanation, stating the displayed people were probably not co-owners, so verification of the actual query scope remained in progress.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: ...cda42dec 2987 【惠山物管】业主表决-线下录票增加窗口期、批量导入功能
=== maskPlayerNames on huishan? ===
542:                        logger.info("变更决策记录范围的查询方式，增加同一房屋其他业主的决策记录");
610:        decisionView.setDecisionOptionResponseAllList(responseVos);
633:        // 优化 35316 若A、B二人共有房屋，A表决完后，B查看表决时，可以在决策记录里看到对方的数据
643:        logger.info("变更决策记录范围的查询方式，增加同一房屋其他业主的决策记录");
704:        decisionView.setDecisionOptionResponseAllList(responseVos);
1191:    public DecisionView getMaintainResult(DecisionView decisionView) {

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: Critical: the `huishan` branch has **no `maskPlayerNames`** at all — that fix only exists on `yuanqu-wg`. Let me read the huishan `getMaintainResult` to fully confirm the root cause.
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]
     * 查询维修资金表决结果
     *
     * @param decisionView
     * @return
     */
    @Override
    public DecisionView getMaintainResult(DecisionView decisionView) {
        Long decisionId = decisionView.getDecisionId();
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (!ObjectUtils.isEmpty(decision)) {
            BeanUtils.copyProperties(decision, decisionView);
        }
        if (decisionWeightCalculateVersion.equals("v2")) {
            selectOptionH5V2(decisionView);
        } else {
            selectOptionH5(decisionView);//上次选择的选项IdList
        }
        return decisionView;
    }

    /**
     * 查询排序表决结果
     *
     * @param decisionView
     * @return
     */

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: The `huishan` branch intentionally includes co-owners' records (35316) but lacks the BUG #5508 name-masking fix present on `yuanqu-wg`. Let me confirm the huishan `selectOptionH5V2` query logic and the frontend desensitize header effect.
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\无锡锡山业主决策H5"; cwdSource="workingDirectory"]

        Long decisionId = decisionView.getDecisionId();

        List<Long> myResponse = new ArrayList<>();

        DecisionResponse decisionResponse = new DecisionResponse();
        decisionResponse.setDecisionId(decisionId);
        // 优化 35316 若A、B二人共有房屋，A表决完后，B查看表决时，可以在决策记录里看到对方的数据
//        if (ObjectUtil.isNotEmpty(idNumber)) {
//            decisionResponse.setDecisionPlayerIdNumber(idNumber);
//        }
        // 若传范围id 则查询相关的决策记录
        if (ObjectUtil.isNotEmpty(decisionView.getDecisionRangeId())) {
            decisionResponse.setDecisionRangeId(decisionView.getDecisionRangeId());
        }
        //不根据参与者id查询，根据房屋查询所有的参与者，根据参与者的playerId查询此房屋下所有的参与者
        //根据参与者id查询决策户室范围中的房屋id
        logger.info("变更决策记录范围的查询方式，增加同一房屋其他业主的决策记录");

        decisionResponse.setTheState(DataConstants.TheState.VALID);
        List<DecisionResponse> decisionResponses = decisionResponseMapper
                .selectTMfDecisionRecordList(
                        decisionResponse);
        if (!CollectionUtils.isEmpty(decisionResponses)) {
            for (DecisionResponse mfDecisionRecord : decisionResponses) {
                DecisionOptionResponse decisionOptionResponse = new DecisionOptionResponse();
                decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
                decisionOptionResponse.setDecisionResponseId(mfDecisionRecord.getDecisionResponseId());
                List<DecisionOptionResponse> decisionsAllOptionResponse = decisionOptionResponseMapper
                        .selectTMfOptionDecisionList(
                                decisionOptionResponse);
                if (!CollectionUtils.isEmpty(decisionsAllOptionResponse)) {

                    for (DecisionOptionResponse mfOptionDecision : decisionsAllOptionResponse) {
                        mfOptionDecision.setDecisionPlayerName(mfDecisionRecord.getDecisionPlayerName());
                    }
                    //多个选项只需保留一个选项
                    decisionOptionResponses.add(decisionsAllOptionResponse.get(0));
                    // 优化 本人的决策记录才展示签名信息（证件号大小写兼容）
                    if (StrUtil.isNotBlank(finalCtUserIdNumber)
                            && StrUtil.equalsIgnoreCase(finalCtUserIdNumber, mfDecisionRecord.getDecisionPlayerIdNumber())) {
                        decisionOptionResponseMIES.addAll(decisionsAllOptionResponse);
                        myResponse.add(decisionsAllOptionResponse.get(0).getDecisionResponseId());
                    }
                }

            }
        }
        if (!CollectionUtils.isEmpty(decisionOptionResponses)) {
            decisionOptionResponses.sort(Comparator.comparing(DecisionOptionResponse::getCreateTime).reversed());
        }
        if (!CollectionUtils.isEmpty(decisionOptionResponseMIES)) {
            decisionOptionResponseMIES.sort(Comparator.comparing(DecisionOptionResponse::getCreateTime).reversed());
            List<DecisionOptionResponse> decisions1OptionResponse = decisionOptionResponseMIES.subList(0, 1);
            if (decisions1OptionResponse != null || decisions1OptionResponse.size() > 0) {
                for (DecisionOptionResponse decisionOptionResponse : decisions1OptionResponse) {
                    // 本人的，展示签名
                    if (myResponse.contains(decisionOptionResponse.getDecisionResponseId())) {
                        Long decisionResponseId = decisionOptionResponse.getDecisionResponseId();
                        DecisionResponse dr = decisionResponseMapper
                                .selectTMfDecisionRecordByDecisionRecordId(
                                        decisionResponseId);
                        decisionOptionResponse.setSignature(dr.getSignature());
                    }
                }
            }
            decisionView.setDecisionOptionResponseList(decisions1OptionResponse);
        }
        fillMyDecisionInfo(decisionView, decisionOptionResponses);
        List<DecisionOptionResponseVo> responseVos = BeanUtil.copyToList(decisionOptionResponses, DecisionOptionResponseVo.class);
        responseVos.forEach(i -> {
            // 本人的，展示签名
            if (myResponse.contains(i.getDecisionResponseId())) {
                DecisionResponse dr = decisionResponseMapper
                        .selectTMfDecisionRecordByDecisionRecordId(i.getDecisionResponseId());
                i.setSignature(dr.getSignature());
            }
        });
        decisionView.setDecisionOptionResponseAllList(responseVos);
        return decisionOptionResponses;
    }

    /**
     * 填充「我的决策」页信息：统一取最后一次表决人的选项、姓名、签字、时间
     */

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 应该不是共有产权人
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: You're right to push back — the "35316 co-owner" comment may be misleading. Let me verify what the SQL actually filters on, since that determines the real scope.
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
changed=0
[Notice: scanComplete=false; pageComplete=true; scannedFiles=596; skippedFiles=4; skipReasons={"excluded":4,"invalid-encoding":2}; matchedObserved=17.]
Next: Narrow path to a smaller readable subdirectory and start a fresh query. Check skipReasons for exclusions and scan gaps. No stable continuation is available for an incomplete traversal.
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java:400 |             List<DecisionResponse> decisionResponses = decisionResponseMapper.selectTMfDecisionRecordList(
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java:460 |                                 .selectTMfDecisionRecordList(
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java:554 |                 .selectTMfDecisionRecordList(
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java:649 |                 .selectTMfDecisionRecordList(
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java:1026 |         List<DecisionResponse> decisionResponses = decisionResponseMapper.selectTMfDecisionRecordList(
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decision\service\impl\DecisionServiceImpl.java:3595 |                                     decisionResponseMapper.selectTMfDecisionRecordList(mfDecisionRecord1));
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decision\service\impl\DecisionServiceImpl.java:3601 |                                     decisionResponseMapper.selectTMfDecisionRecordList(mfDecisionRecord1));
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decision\service\impl\DecisionServiceImpl.java:3700 |                     decisionResponses.addAll(decisionResponseMapper.selectTMfDecisionRecordList(decisionResponse));
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decision\service\impl\DecisionServiceImpl.java:3705 |                     decisionResponses.addAll(decisionResponseMapper.selectTMfDecisionRecordList(decisionResponse));
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionManage\service\impl\DecisionManageServiceImpl.java:2658 |                                     decisionResponseMapper.selectTMfDecisionRecordList(mfDecisionRecord1));
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionManage\service\impl\DecisionManageServiceImpl.java:2664 |                                     decisionResponseMapper.selectTMfDecisionRecordList(mfDecisionRecord1));
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionManage\service\impl\DecisionManageServiceImpl.java:2763 |                     decisionResponses.addAll(decisionResponseMapper.selectTMfDecisionRecordList(decisionResponse));
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionManage\service\impl\DecisionManageServiceImpl.java:2768 |                     decisionResponses.addAll(decisionResponseMapper.selectTMfDecisionRecordList(decisionResponse));
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionRange\service\impl\DecisionRangeServiceImpl.java:137 |         List<DecisionResponse> decisionResponses = decisionResponseMapper.selectTMfDecisionRecordList(
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionResponse\mapper\DecisionResponseMapper.java:34 |     public List<DecisionResponse> selectTMfDecisionRecordList(DecisionResponse decisionResponse);
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\decisionResponse\service\impl\DecisionResponseServiceImpl.java:292 |         return decisionResponseMapper.selectTMfDecisionRecordList(decisionResponse);
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:66 |     <select id="selectTMfDecisionRecordList"
[Notice: 17 items displayed; complete=false; TruncatedBy: none; nextOffset=17; failed=0.]
...
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml (Lines 60-134 of 577) ===
[Notice: revision=6d8afdc25a9768b213876046b508a8dc2bd1fbdc4bb1576a483ddb4116c1f0c6; bytes=26390.]
60 |                signature,
61 |                decision_player_id_type,
62 |                face_recognition
63 |         from t_decision_response
64 |     </sql>
65 |
66 |     <select id="selectTMfDecisionRecordList"
67 |             parameterType="com.zhishu.autonomy.decisionResponse.domain.DecisionResponse"
68 |             resultMap="TMfDecisionRecordResult">
69 |         <include refid="selectTMfDecisionRecordVo"/>
70 |         <where>
71 |             the_state = '0'
72 |             <if test="decisionPlayerId != null ">
73 |                 and decision_player_id = #{decisionPlayerId}
74 |             </if>
75 |             <if test="decisionPlayerIdList != null and decisionPlayerIdList.size > 0">
76 |                 and decision_player_id in
77 |                 <foreach collection="decisionPlayerIdList" separator="," open="(" close=")" item="item">
78 |                     #{item}
79 |                 </foreach>
80 |             </if>
81 |             <if test="decisionPlayerName != null  and decisionPlayerName != ''">
82 |                 and upper(decision_player_name) = upper(#{decisionPlayerName
83 |                             })
84 |             </if>
85 |             <if test="decisionPlayerIdNumber != null  and decisionPlayerIdNumber != ''">
86 |                 and IDCARD18TO15(upper(decision_player_id_number)) = IDCARD18TO15(upper(#{decisionPlayerIdNumber
87 |                             }))
88 |             </if>
89 |             <if test="decisionPlayerPhone != null  and decisionPlayerPhone != ''">
90 |                 and upper(decision_player_phone) = upper(#{decisionPlayerPhone
91 |                             })
92 |             </if>
93 |             <if test="decisionResult != null  and decisionResult != ''">
94 |                 and upper(decision_result) = upper(#{decisionResult
95 |                             })
96 |             </if>
97 |             <if test="decisionTime != null ">
98 |                 and decision_time = #{decisionTime}
99 |             </if>
100 |             <if test="theState != null  and theState != ''">
101 |                 and upper(the_state) = upper(#{theState
102 |                             })
103 |             </if>
104 |             <if test="createUser != null  and createUser != ''">
105 |                 and upper(create_user) = upper(#{createUser
106 |                             })
107 |             </if>
108 |             <if test="recordUser != null  and recordUser != ''">
109 |                 and upper(record_user) = upper(#{recordUser
110 |                             })
111 |             </if>
112 |             <if test="recordTime != null ">
113 |                 and record_time = #{recordTime}
114 |             </if>
115 |             <if test="deptId != null ">
116 |                 and dept_id = #{deptId}
117 |             </if>
118 |             <if test="platformTenantId != null ">
119 |                 and platform_tenant_id = #{platformTenantId}
120 |             </if>
121 |             <if test="bizState != null  and bizState != ''">
122 |                 and upper(biz_state) = upper(#{bizState
123 |                             })
124 |             </if>
125 |             <if test="approveState != null  and approveState != ''">
126 |                 and upper(approve_state) = upper(#{approveState
127 |                             })
128 |             </if>
129 |             <if test="updateUser != null  and updateUser != ''">
130 |                 and upper(update_user) = upper(#{updateUser
131 |                             })
132 |             </if>
133 |             <if test="externalId != null  and externalId != ''">
134 |                 and upper(external_id) = upper(#{externalId
[Notice: 75 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=135; omitted=443; matched=577; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: Let me see the `decisionId`/`decisionRangeId` filters further down to confirm the query scope.
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=24; matchedTotal=24.]
[Notice: Match starts at D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:29; context follows.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:27 |         <result property="externalId" column="external_id"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:28 |         <result property="revision" column="revision"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:29 |         <result property="decisionId" column="decision_id"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:30 |         <result property="decisionRangeId" column="decision_range_id"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:31 |         <result property="signature" column="signature"/>
[Notice: Match starts at D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:30; context follows.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:28 |         <result property="revision" column="revision"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:29 |         <result property="decisionId" column="decision_id"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:30 |         <result property="decisionRangeId" column="decision_range_id"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:31 |         <result property="signature" column="signature"/>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:32 |         <result property="decisionPlayerIdType" column="decision_player_id_type"/>
[Notice: Match starts at D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:58; context follows.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:56 |                external_id,
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:57 |                revision,
D:\reposi

[...]

he_state = '0'
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:538 |         LEFT JOIN t_decision d
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:539 |                ON d.decision_id = dr.decision_id
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:540 |               AND d.the_state = '0'
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:541 |         WHERE r.the_state = '0'
[Notice: Match starts at D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:548; context follows.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:546 |              OR EXISTS (
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:547 |                     SELECT 1 FROM t_decision_player p
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:548 |                      WHERE p.decision_range_id = dr.decision_range_id
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:549 |                        AND p.the_state = '0'
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:550 |                        AND UPPER(p.decision_player_name) = UPPER(#{query.ownerName})
[Notice: Match starts at D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:561; context follows.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:559 |             AND EXISTS (
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:560 |                   SELECT 1 FROM t_decision dd
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:561 |                    WHERE dd.decision_id = dr.decision_id
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:562 |                      AND dd.the_state = '0'
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\resources\mapper\DecisionResponseMapper.xml:563 |                      AND dd.decision_title LIKE CONCAT('%', #{query.decisionTitle}, '%')
[Notice: 24 items displayed; complete=true; TruncatedBy: none; nextOffset=24; omitted=0; total=24; failed=0.]

(Omitted 19097 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-f54a5c75601f\05eb2325ce83-ops_grep.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: The `<where>` clause I saw has no `decision_id` filter yet. Let me check the rest of it (lines 134-165).

<!-- MEMORY_FIELDS
{
  "event_name": "decision_masking_gap",
  "goal": "Identify masking gap",
  "summary": "On 2026-12-09, while investigating why the \"我的决策\" decision-record list showed other owners' names including 周正清 and 吴灵燕, the investigation found that the `huishan` branch has no `maskPlayerNames` symbol and lacks the BUG #5508 name-masking fix present only on `yuanqu-wg`. The `huishan` branch intentionally returns other owners' records through optimization 35316, which queries by house instead of participant id, and `selectTMfDecisionRecordList` (`DecisionResponseMapper.xml:66`) has no `decision_id` filter in its first `<where>` clause. The user rejected the co-owner explanation, stating the displayed people were probably not co-owners, so verification of the actual query scope remained in progress.",
  "ranges": "1-51,66-100,102-172",
  "source_extraction_id": "ba70b3f87e3a41e9891c01acd00405f3",
  "version": 1,
  "memory_type": "events"
}
-->