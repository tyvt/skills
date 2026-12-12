---
decision_id: -G/zhi2-web-admin-8cb6e61c-deploy_env
source_repo: 榆林G/zhi2-web-admin
commit_sha: 8cb6e61c1c28c9dfc9d9a826e8df0cd6c9f9af27
created: 2026-06-23
dedup_key: deploy_env:fd52be12333af69f
memory_type: deploy_env
---

# fix: 恢复 develop/v2.6.1 合并到 develop/v2.6.2 时丢失的全部业务代码



背景：
develop/v2.6.1 向 develop/v2.6.2 共经历 4 次合并（a8cd647、e008ccb、28e88f8、3d40f369），
冲突解决时整体保留了 v2.6.2 侧，导致 v2.6.1 大量新增文件被丢弃、已存在文件的 v2.6.1 改动被覆盖。

恢复基准：
以最后一次合并时 v2.6.1 提交 4e4cbee 为基准，从该提交 checkout 还原丢失内容。

恢复范围（约 1191 个文件）：
- 整文件丢失：198 个（合并结果中未包含的 v2.6.1 新增文件）
- 内容被覆盖：993 个（合并时错误保留 v2.6.2 版本的文件）

主要恢复模块：
- benefit：mapOverview、dataSandbox、housePart、parkingSpace、alert、
  assetsLeaseContractFiling、pubHouseDetailChange 等公共收益相关页面及 API
- autonomy：discuss/regulation/work 变更与备案、userAuth、RevokeDialog 等
- maintenance：wxjjBO、wxjjSY、completion 相关组件
- dataProperty：recordProcess、procedure、scrappedRecord
- evaluation：companyReport 组件、surveyRelease 统计与发布
- property：knowledgeBase、workOrder（此前已部分恢复，本次纳入完整恢复）
- survey：template、appFeedback 满意度调查
- 其他：publicQuery、company/relatedUnitRecord、system 弹窗组件、utils/mixins 等

保留的 v2.6.2 独有改动：
- task300 物管会备案：autonomy/record/components/detail.vue、directDetail.vue 删除字段

清理：
移除合并点中不存在的 v2.6.2 残留（scripts 工具脚本、中文命名 statisticsMap 图片、
contractSubTable.vue.vue 等错误文件），使代码库与 4e4cbee 对齐（除上述 task300 外）。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->