---
decision_id: -G-1d3a5cfa-deploy_env
source_repo: 惠山二期G
commit_sha: 1d3a5cfa3d6543341b02226bf3d981fc5a7f5479
created: 2026-06-23
dedup_key: deploy_env:a43222158658275c
memory_type: deploy_env
---

# chore: 更新 zhi2-web-admin 子模块，恢复 v2.6.1 合并丢失代码



将 zhi2-web-admin 子模块从 3932824 更新至 8cb6e61c1。

子模块变更说明：
develop/v2.6.1 向 develop/v2.6.2 合并时，因冲突解决整体保留 v2.6.2 侧，
导致 v2.6.1 大量业务代码丢失。本次子模块提交以合并点 4e4cbee 为基准，
恢复约 1191 个文件的丢失内容（198 个整文件 + 993 个内容被覆盖），涵盖：

- benefit：mapOverview、dataSandbox、housePart、parkingSpace 等公共收益模块
- autonomy：业主自治变更备案、userAuth、多议题表决等
- maintenance：wxjjBO、wxjjSY 维修资金模块
- dataProperty：recordProcess、procedure 数据资产模块
- evaluation：companyReport、surveyRelease 考评与满意度调查
- property：knowledgeBase、workOrder 知识库与工单
- survey：问卷模板与 APP 反馈
- 及其他 system、publicQuery、company 等模块

保留 v2.6.2 独有改动：task300 物管会备案页面删除字段。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->