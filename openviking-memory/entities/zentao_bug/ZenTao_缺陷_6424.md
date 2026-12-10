---
audit_status: valid
last_checked: 2026-11-27T01:11:13+08:00
verdict_note: AgencyPersonnelDetail 命中机构人员 detail.vue，禅道6424 回写记录与代码文件一致。
---
# ZenTao 缺陷 6424
ZenTao 缺陷 6424：AgencyPersonnelDetail.vue 的修复已于 2026-11-10 通过 DBX transactional write-back 解决。

## 描述
- 模块：机构人员详情页（zhi2-web-admin submodule 中的 AgencyPersonnelDetail.vue）。
- 修复前的 Bug 状态：status=active、assignedTo=tiany、openedBy=zhunan、product=7、project=200、execution=201。

## 解决方案
- DBX transactional UPDATE zt_bug set status=resolved/fixed、resolvedBy=tiany，并 INSERT zt_action resolved action；已于 2026-11-10 提交并验证持久化。
- 代码修复：只有 AgencyPersonnelDetail.vue 是真正的改动；public/version.json 是构建产物（已回滚）；env/.env 和 .tmp-bug6424/ 是预先存在的，未作改动。
- Git：submodule 和 parent 都在 develop/v3.0.0，落后 origin 5 个 commits；远端传入的 task#2311（agency management）和 bug#2380（project-filing cert）不涉及 AgencyPersonnelDetail.vue，因此没有冲突；用户选择 commit+push，已于 2026-11-10 开始 rebase onto remote。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_6424",
  "source_extraction_id": "4b9fe04f693a41e1bfcf74b1735f6de8",
  "version": 1,
  "memory_type": "entities"
}
-->