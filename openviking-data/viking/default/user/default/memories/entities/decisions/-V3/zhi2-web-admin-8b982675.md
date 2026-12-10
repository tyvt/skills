---
decision_id: -V3/zhi2-web-admin-8b982675
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 8b9826757cbc14822b08a5aae004850bc89913d1
created: 2026-11-02
dedup_key: 2fb1bb141b62cbc8
---

# fix(surveyChange): 备案侧详情待提交状态显示提交按钮(禅道6034)



开发企业/超管在楼幢管理-测绘成果变更查看待提交(bizState=0)单据时缺少提交按钮。
showSubmitButton 原仅限申请侧(isApplyPage)显示，但详情组件被申请侧/备案侧共用，
从备案侧菜单进入时不出提交按钮。改为申请侧与备案侧均显示，审批(审核)侧仍不显示。
新增 isSurveyChangeReviewRoute 用于识别审批侧路由。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->