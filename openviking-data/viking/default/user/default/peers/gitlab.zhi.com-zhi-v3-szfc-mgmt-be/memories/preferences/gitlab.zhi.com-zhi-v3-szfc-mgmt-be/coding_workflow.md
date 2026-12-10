
- 在任何代码或样式改动前，先调用 todo_write 列出文件和步骤的计划（多步改动标记为 in_progress/pending）；在计划存在前，编辑会被拒绝。
- 计划先于编辑的门禁在所有项目、任何 cwd 下、首次落地改动前生效。
- 门禁还要求在编辑前有构建基线：先运行前端构建并确认通过（EXIT=0），再落地改动。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "user": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "topic": "coding_workflow",
  "source_extraction_id": "515d7414b7cb42cf94b12f42492c368e",
  "version": 1,
  "memory_type": "preferences"
}
-->