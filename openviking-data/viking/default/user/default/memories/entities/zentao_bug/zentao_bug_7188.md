# 禅道缺陷 7188
禅道缺陷 7188：业委会选举申请新增页保存按钮在保存过程中未锁定、可被重复点击；根因在通用 form.js 的 submitForm。

## 问题与根因
- 链接：http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7188
- 现象：业委会选举申请新增页保存过程中按钮未锁定，可连点保存。
- 根因：通用 `form.js` 的 `submitForm` 仅在失败时调用 `changeSaveLoading`，保存全程未锁定按钮。

## 计划与实施
- 计划已落盘并通过 plan_review 审核，得分 84 分。
- 按流程代码改动须等用户确认，实施已获确认。
- 正在修改 `form.js` 并更新计划状态。

## 验证状态
- 验证门进行中：登录进入业委会选举申请新增页，连点保存取证。
- 尚未完成禅道回写。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7188",
  "source_extraction_id": "983375397f014a32b041109629fb9989",
  "version": 1,
  "memory_type": "entities"
}
-->