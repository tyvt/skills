- For UI changes, require real-browser verification with agent-browser, a full-page verification screenshot embedded in the present step, and explicit ask_user_question confirmation before committing or pushing.
- Do not commit UI changes without that confirmation.
- When no task tracker link exists, explicit confirmation is authorization to commit and push without a second question.
- Verify hover effects directly; source-code presence or native `title` attributes are not sufficient evidence.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "user",
  "topic": "ui_change_workflow",
  "source_extraction_id": "620985e91c96493da70874475b933199",
  "version": 1,
  "memory_type": "preferences"
}
-->