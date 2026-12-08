# Orchestrator Gate
Orchestrator Gate is an environment gate that requires a plan before the first landed change in any project.

## Rule
- It blocks code or style changes when no todo_write plan has been listed.
- It applies project-wide and across working directories before the first landed change.

## Observed Behavior
- It reports the attempted write path and instructs calling todo_write with files or steps before retrying.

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