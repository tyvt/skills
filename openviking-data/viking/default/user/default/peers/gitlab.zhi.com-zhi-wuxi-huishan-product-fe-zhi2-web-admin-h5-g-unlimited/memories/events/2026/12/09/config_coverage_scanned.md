# Summary
On 2026-12-09, a scan reported 432 total pages, 422 with listMixins, 253 using sharedTemplate, 201 own-def pages, and 120 own-def pages missing `configButton`; of those, 118 were template-covered and 2 inline pages remained.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\惠山二期G"; cwdSource="workingDirectory"]
{
 "total": 432,
 "listMixins": 422,
 "sharedTemplate": 253,
 "hasConfigButton": 83,
 "hasDisplayColumns": 101,
 "rendersColumns": 5,
 "hasOpButtons": 253,
 "listMixinsNoConfigButton": 339,
 "inlineNoConfigButton": 89,
 "inlineRendersColumns": 0,
 "noConfigButtonAndNoOpButtons": 169,
 "noModuleOrBusiness": 18,
 "sharedTemplateWithOwnConfigButton": 3
}
--- shared template pages with own configButton (dedup) ---
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\regulation\change\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\regulation\components\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\regulation\record\index.vue
--- inline pages without opButtons (first 15) ---
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\candidateCollect\components\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\change\industry\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\change\property\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\change\supervisory\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\election\components\apply\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\election\components\vote\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\general\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\multiply\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\option\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\ownerCommitteeWorker\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\preparatoryApply\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\preparatoryGroup\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\repair\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\report\decisionStatistics\index.vue
D:\repository\惠山二期G\zhi2-web-admin\src\views\autonomy\sort\index.vue

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: Let me verify precisely: find all pages with their own `operationButtons` definition and check each contains `configButton` — this is the real coverage metric (literal-text counts don't reflect inherited default).
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\惠山二期G"; cwdSource="workingDirectory"]
own-def pages: 201  missing configButton: 120
article\components\index.vue
article\problem\index.vue
article\video\index.vue
autonomy\publicity\index.vue
autonomy\record\components\index.vue
autonomy\userAuth\index.vue
benefit\projectStatistics\index.vue
benefit\pubHousePart\index.vue
benefit\pubProjectIncome\index.vue
benefit\pubRecBankFile\index.vue
benefit\pubRegulatoryAccount\index.vue
benefit\pubRegulatoryStopAgreement\index.vue
building\buildingChange\index.vue
building\houseChange\index.vue
building\landPlotChange\index.vue
building\plot\index.vue
building\projectChange\index.vue
building\unitChange\index.vue
cloudguardian\employee\index.vue
cloudguardian\plan\index.vue
company\companyManagement\components\index.vue
company\companyRegister\index.vue
company\notificationPublicity\index.vue
company\staffManagement\components\index.vue
company\userManagement\companyRecordAuth\index.vue
company\userManagement\operator\index.vue
company\userManagement\operatorAuth\index.vue
credit\changeRecord\index.vue
credit\companyDeclarationSummary\index.vue
credit\companyEvaluationDeclaration\index.vue
credit\companyVerify\index.vue
credit\extract\index.vue
evaluation\assessment\index.vue
evaluation\creditChangeDeclaration\index.vue
evaluation\creditDeclarationComponents\index.vue
evaluation\evaluation\checklist\index.vue
evaluation\evaluation\community\index.vue
evaluation\evaluation\quarter\index.vue
evaluation\evaluation\subdistrict\index.vue
evaluation\evaluationAppeal\index.vue

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: These 120 are likely shared-template pages covered by the ListTemplate.js injection. Let me confirm none are inline pages.
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\惠山二期G"; cwdSource="workingDirectory"]
tpl-covered(no own cb): 118  inline missing: 2
property\bill\components\index.vue
property\feeDeclare2\index.vue

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "config_coverage_scanned",
  "goal": "Measure config button coverage",
  "summary": "On 2026-12-09, a scan reported 432 total pages, 422 with listMixins, 253 using sharedTemplate, 201 own-def pages, and 120 own-def pages missing `configButton`; of those, 118 were template-covered and 2 inline pages remained.",
  "ranges": "17-45",
  "source_extraction_id": "bb8d2b1382354dc1953a513527d3fc57",
  "version": 1,
  "memory_type": "events"
}
-->