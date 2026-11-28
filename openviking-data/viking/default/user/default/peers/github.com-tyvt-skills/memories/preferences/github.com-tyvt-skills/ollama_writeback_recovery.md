- When apply fails with OllamaException - Server disconnected, keep the verdicts already written to result.json; restore the Ollama/1933 embedding service with the openviking-autostart skill and rerun only the apply step.
- Do not rerun select or re-verify memories when resuming a pending apply; the completed verdicts remain valid in result.json.
- Stop any hanging background apply job (job_kill) and confirm no residue before restoring the service.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "ollama_writeback_recovery",
  "source_extraction_id": "2e185498dbae441cac0baa26f09957cb",
  "version": 1,
  "memory_type": "preferences"
}
-->