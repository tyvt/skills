---
decision_id: -G/zhi2-web-admin-7f09295f-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 7f09295f67c264c146f79f480eb572c6d183e743
created: 2026-09-04
dedup_key: bug_fix:6fa5d57121039a97
memory_type: bug_fix
---

# fix(ImageUpload.vue): update default image path for non-image files



- Changed the default image path in the `getThumbnail` method from '/assets/images/file.png' to 'assets/images/file/3.png' to reflect the new asset structure.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->