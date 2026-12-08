- For finding/exploration tasks, dispatch a dsh-explore read-only subagent first when the root is unknown, the task crosses modules, or the batch is ≥3 items (P0-2 rule).
- Main control should only receive conclusions of ≤30 lines and use offset/limit local reads.
- Direct precise read/pwsh by main control is exempt when genuinely needed.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "exploration_workflow",
  "source_extraction_id": "ce388bcb5819496b9b1cfbf196cca51d",
  "version": 1,
  "memory_type": "preferences"
}
-->