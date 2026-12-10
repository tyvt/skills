---
decision_id: -V3/zhi2-web-admin-9c29d339
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 9c29d3398aef73344b558cf6659ed5b53c24b805
created: 2026-11-09
dedup_key: 998b476fa9d92282
---

# fix(现售合同签订): 新增合同弹窗房屋用途列按字典回显，修正误用房屋性质字典(禅道#6383)



根因：contractMainInfo/components/chooseHouseDialog.vue 的房屋用途列（prop=purpose）
误标为「房屋性质」且用 cyzt_lpgl_buildingProperty(01-05) 字典翻译，而 purpose 实为
房屋用途编码(001/033)，对不上直接显示数字。
修复：表头改为「房屋用途」，字典改用 cyzt_lpgl_purpose，与同款预售弹窗(contractView)一致。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->