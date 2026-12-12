---
decision_id: -C--4b36ef21-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 4b36ef21c63eca3e863621bb4db2e69e539ee05b
created: 2026-11-06
dedup_key: bug_fix:f5257d58394c301b
memory_type: bug_fix
---

# fix(防汛检查): 普通卡片内大文本域补 12px 上下间距



汛中/汛后卡片中的 .ref-textarea 紧贴相邻区块（如备注与现场照片贴边）。
新增 .ui-ref8443 .card > .ref-textarea{margin:12px 0} 统一上下间距，
textarea-wrap 内的救援页文本域不受影响。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->