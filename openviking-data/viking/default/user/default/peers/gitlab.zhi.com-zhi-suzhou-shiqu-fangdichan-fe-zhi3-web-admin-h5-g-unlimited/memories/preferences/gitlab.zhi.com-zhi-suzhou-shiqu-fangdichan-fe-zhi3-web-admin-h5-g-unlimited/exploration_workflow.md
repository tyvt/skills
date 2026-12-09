- Before the first exploration in a session, dispatch a dsh-explore read-only subagent; for unknown roots, cross-module searches, or batches of 3 or more, always dispatch it first.
- The main controller should receive only conclusions of at most 30 lines and use bounded offset/limit reads; precise user-referenced read or pwsh calls are exempt.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "user": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "topic": "exploration_workflow",
  "source_extraction_id": "7fa54b68711e4bc3b61a2d0c4be51952",
  "version": 1,
  "memory_type": "preferences"
}
-->