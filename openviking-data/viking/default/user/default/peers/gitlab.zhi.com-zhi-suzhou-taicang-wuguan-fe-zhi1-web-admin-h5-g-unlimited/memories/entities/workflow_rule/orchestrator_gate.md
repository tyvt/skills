# Orchestrator Gate（记录）


# Orchestrator Gate
Orchestrator Gate 是一个环境门禁，它要求在任何项目中首次落地改动前先有计划。

## 规则
- 当没有列出 todo_write 计划时，它会阻止代码或样式改动。
- 它在首次落地改动前对所有项目和所有工作目录生效。

## 观察到的行为
- 它会报告被尝试写入的路径，并提示在重试前调用 todo_write 列出文件或步骤。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "workflow_rule",
  "name": "orchestrator_gate",
  "source_extraction_id": "d83c0ece80de4d93a808042d67461f4d",
  "version": 1,
  "memory_type": "entities"
}
-->