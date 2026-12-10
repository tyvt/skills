# zhi2-web-admin-9ac9d2cf（实体记录）

---
decision_id: -G/zhi2-web-admin-9ac9d2cf
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 9ac9d2cffdc823c5aa5c2da71daeda262a46e79d
created: 2026-09-23
dedup_key: 6231b55b54fc935d
---


# zhi2-web-admin-9ac9d2cf

技术记忆（zhi2-web-admin-9ac9d2cf）。

# feat(dept-region-cascader): add new component for department region selection



- Introduced `ZsDeptRegionCascader.vue` for selecting administrative regions based on department hierarchy.
- Integrated the new component into `SearchFormItem.vue` and updated relevant views to utilize `dept-region-cascader`.
- Refactored existing region selection logic to use `parentDeptId` instead of `region`, enhancing consistency across components.
- Improved data loading and normalization methods for better performance and user experience.


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->