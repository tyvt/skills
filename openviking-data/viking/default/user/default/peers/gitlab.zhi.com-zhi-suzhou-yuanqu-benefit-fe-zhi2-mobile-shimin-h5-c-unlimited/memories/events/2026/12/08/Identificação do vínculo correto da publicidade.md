# Identificação do vínculo correto da publicidade（记录）
Em 2026-12-08, a análise de PublicityApiImpl, PublicityMaintenanceCallBackServiceImpl, PublicityServiceImpl, DecisionService e MiniAppController confirmou que, para registros após 2021, relBusinessCode não é confiavelmente o ID do projeto e relBusinessId é o campo correto. Também confirmou que listByStage filtra por relBusinessId, publicityType e estado válido, ordena por publicityId decrescente, e que orçamento/finalização não têm applyNo único e caem no detalhe genérico.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...scannedFiles=18; skippedFiles=0; skipReasons={}; matchedObserved=6; matchedTotal=6.]
[Notice: Match starts at D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:55; context follows.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:52 |     /**
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:53 |      * 按业务主键 + 公示类型查询公示（C 端三阶段公示用，B-5 / D-10）
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:54 |      * <p>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:55 |      * 不能用 {@link #listPublicity}：那个只认 relBusinessCode，而维修资金三阶段公示的
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:56 |      * relBusinessCode 在 2021 年后已不再等于维修项目编号（实测 2021 年后 type=1 按 code 只命中 13 条，
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:57 |      * 按 id 命中 2,432 条），必须按 relBusinessId 关联。
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:58 |      * <p>
[Notice: Match starts at D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:56; context follows.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:53 |      * 按业务主键 + 公示类型查询公示（C 端三阶段公示用，B-5 / D-10）
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:54 |      * <p>
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:55 |      * 不能用 {@link #listPublicity}：那个只认 relBusinessCode，而维修资金三阶段公示的
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:56 |      * relBusinessCode 在 2021 年后已不再等于维修项目编号（实测 2021 年后 type=1 按 code 只命中 13 条，
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java:57 |      * 按 id 命中 2,432 条），必须按 relBusinessId 关联。
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\Pu

[...]

utonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityMaintenanceCallBackServiceImpl.java:73 |         // 概算公示挂在单个维修申请上，relBusinessCode 即申请编号，与详情页 selectMaintenanceApplyDetail 的 applyNo 入参一一对应。
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityMaintenanceCallBackServiceImpl.java:74 |         // 预算/决算公示挂在维修项目上（一个项目可能对应多个申请，无唯一申请编号），不深链，退化为通用公告详情。
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityMaintenanceCallBackServiceImpl.java:75 |         String stage = getMaintenanceStage(publicityInfo.getPublicityType());
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityMaintenanceCallBackServiceImpl.java:76 |         String applyNo = publicityInfo.getRelBusinessCode();
[Notice: Match starts at D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityServiceImpl.java:174; context follows.]
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityServiceImpl.java:171 |         publicityDecisionRel.setDeptId(publicity.getDeptId());
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityServiceImpl.java:172 |         publicityDecisionRel.setRelBusinessId(publicity.getRelBusinessId());
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityServiceImpl.java:173 |         publicityDecisionRel.setRelBusinessType(publicityDecisionTypeEnum.getType());
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityServiceImpl.java:174 |         publicityDecisionRel.setRelBusinessCode(publicity.getRelBusinessCode());
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityServiceImpl.java:175 |         publicityDecisionRel.setPublicityDecisionRelId(publicity.getPublicityId());
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityServiceImpl.java:176 |         publicityDecisionRel.setPublicityDecisionRelCode(publicity.getPublicityCode());
D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\service\impl\PublicityServiceImpl.java:177 |         publicityDecisionRel.setTheState(DataConstants.TheState.VALID);
[Notice: 6 items displayed; complete=true; TruncatedBy: none; nextOffset=6; omitted=0; total=6; failed=0.]

(Omitted 3935 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-cbce107ac090\4c17def76063-ops_grep.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Critical finding: `relBusinessCode` is **not** reliably the project ID for 2021+ records; `relBusinessId` is. Let me confirm the exact field.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\园区V2H5; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\publicity\api\PublicityApiImpl.java (Lines 50-94 of 113) ===
[Notice: revision=0f528cc51725d723394bff5262c4c2b004380410b6a337d91e6be47354cc1103; bytes=5296.]
50 |     }
51 |
52 |     /**
53 |      * 按业务主键 + 公示类型查询公示（C 端三阶段公示用，B-5 / D-10）
54 |      * <p>
55 |      * 不能用 {@link #listPublicity}：那个只认 relBusinessCode，而维修资金三阶段公示的
56 |      * relBusinessCode 在 2021 年后已不再等于维修项目编号（实测 2021 年后 type=1 按 code 只命中 13 条，
57 |      * 按 id 命中 2,432 条），必须按 relBusinessId 关联。
58 |      * <p>
59 |      * 同一主键可能存在重复公示（实测 3,290 个项目各挂 2 条，且附件只挂在后插入那条上），
60 |      * 因此按 PUBLICITY_ID 倒序返回，调用方取第一条。
61 |      */
62 |     @Override
63 |     public JsonResult<List<PublicityVo>> listByStage(PublicityVo publicityVo) {
64 |         if (publicityVo == null || publicityVo.getRelBusinessId() == null
65 |                 || StringUtils.isBlank(publicityVo.getPublicityType())) {
66 |             return JsonResult.success(java.util.Collections.emptyList());
67 |         }
68 |         List<Publicity> list = publicityService.list(new LambdaQueryWrapper<Publicity>()
69 |                 .eq(Publicity::getRelBusinessId, publicityVo.getRelBusinessId())
70 |                 .eq(Publicity::getPublicityType, publicityVo.getPublicityType())
71 |                 .eq(Publicity::getTheState, DataConstants.TheState.VALID)
72 |                 .orderByDesc(Publicity::getPublicityId));
73 |         return JsonResult.success(BeanUtil.copyToList(list, PublicityVo.class));
74 |     }
75 |
76 |
77 |     @Override
78 |     public JsonResult<String> getConclusion(String publicityType, Long relBusinessId) {
79 |         Publicity publicity = new Publicity();
80 |         publicity.setPublicityType(publicityType);
81 |         publicity.setRelBusinessId(relBusinessId);
82 |         List<Publicity> list = publicityService.list(publicity);
83 |
84 |         for(Publicity item : list){
85 |             if(StringUtils.isNotBlank(item.getBizState())
86 |                     && !PublicityState.CANCEL.equals(item.getPublicityState())
87 |                     && StringUtils.isNotBlank(item.getPublicityConclusion())){
88 |                 return JsonResult.success("",item.getPublicityConclusion());
89 |             }
90 |         }
91 |         return JsonResult.success();
92 |     }
93 |
94 |     @Override
[Notice: 45 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=95; omitted=19; matched=113; failed=0.]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\园区V2H5; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=891; skippedFiles=2; skipReasons={"pattern":2}; matchedObserved=8; matchedTotal=8.]
[Notice: Match starts at D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:102; context follows.]
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:99 |             MaintenanceApply apply = iterator.next();
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:100 |             DecisionVo query = new DecisionVo();
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:101 |             query.setRelBusinessType(businessType);
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:102 |             query.setRelBusinessCode(apply.getMaintenanceApplyNo());
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:103 |             JsonResult<List<DecisionVo>> result = remoteDecisionService.listByParams(query);
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:104 |             if (result.isSuccess() && CollUtil.isNotEmpty(result.getData())) {
[Notice: Match starts at D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:126; context follows.]
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:123 |                 applyList = this.mergeCheck(decisionSaveDto.getApplyIds());
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:124 |                 addRange(decisionSaveDto);
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:125 |                 // 关联业务编码拼接
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\decision\service\DecisionService.java:126 |                 decisionSaveDto.setRelBusinessCode(applyList.stream().map(MaintenanceApply::getMaintenanceApplyNo).collect(Collectors.joining(StrUtil.COMMA)));
D:\repository\estate-manage\zhi2-maintenance\zhi

[...]

ublicityDetail")
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:150 |     public JsonResult<PublicityVo> selectPublicityDetail(@ApiParam(value = "维修申请编号", required = true) @RequestParam String applyNo) {
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:151 |         PublicityVo publicityVo = new PublicityVo();
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:152 |         publicityVo.setRelBusinessCode(applyNo);
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:153 |         JsonResult<List<PublicityVo>> jsonResult = remotePublicityService.listPublicity(publicityVo);
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:154 |         if(ObjectUtil.isNotEmpty(jsonResult.getData())){
[Notice: Match starts at D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:188; context follows.]
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:185 |     @GetMapping(value = "/owner/selectDecisionDetail")
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:186 |     public JsonResult<DecisionVo> selectDecisionDetail(@ApiParam(value = "维修申请编号", required = true) @RequestParam String applyNo) {
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:187 |         DecisionVo decisionVo = new DecisionVo();
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:188 |         decisionVo.setRelBusinessCode(applyNo);
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:189 |         JsonResult<List<DecisionVo>> jsonResult = remoteDecisionService.listByParams(decisionVo);
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java:190 |         if(ObjectUtil.isNotEmpty(jsonResult.getData())){
[Notice: 8 items displayed; complete=true; TruncatedBy: none; nextOffset=8; omitted=0; total=8; failed=0.]

(Omitted 7568 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-cbce107ac090\00f5896aa431-ops_grep.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The review exposed a real data bug: for 2021+ records, `relBusinessCode` is **not** the project ID — `relBusinessId` is. I'll correct the plan and include the zhi2-property read backend in delivery.

<!-- MEMORY_FIELDS
{
  "event_name": "Identificação do vínculo correto da publicidade",
  "goal": "Corrigir vínculo de dados",
  "summary": "Em 2026-12-08, a análise de PublicityApiImpl, PublicityMaintenanceCallBackServiceImpl, PublicityServiceImpl, DecisionService e MiniAppController confirmou que, para registros após 2021, relBusinessCode não é confiavelmente o ID do projeto e relBusinessId é o campo correto. Também confirmou que listByStage filtra por relBusinessId, publicityType e estado válido, ordena por publicityId decrescente, e que orçamento/finalização não têm applyNo único e caem no detalhe genérico.",
  "ranges": "2-33,34-53,54-88",
  "source_extraction_id": "eda5fd6812734ec5a5fa9cfc8e74be9f",
  "version": 1,
  "memory_type": "events"
}
-->