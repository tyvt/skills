# 记录 禅道 HTTP Resolution

---
audit_status: valid
last_checked: 2026-12-10T15:12:52+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# Zentao HTTP Resolution
Zentao bug resolution from active to resolved with a solution requires HTTP form submission; DBX bypasses must also write `zt_action` in the same transaction.

## Validation
- Audit status valid, last checked 2026-11-29T03:27:35+08:00; the skill directory contains the HTTP form writeback fields `resolvedBuild` and `resolution`.
- Status and solution changes are action-driven: `zt_action` carries the status change and comment, while direct `zt_bug` UPDATE only changes the result and leaves no history.
- Session 10c9e5a2 (baseline 8cd518d) user request 3 was validated; the solution comment was written to `zt_action` id=81682.
- Source files: `C:/Users/Administrator/.dsh/skills/zentao-analyzer/zentao_resolve.py` and the `SKILL.md` section "六、回写禅道".
- Source session: `10c9e5a2-a290-4d2f-903a-f6b3dabeb01a`; code baseline `8cd518d`.

## Server Rules
- Return the form `<input name="uid">` exactly, taken from `<form id="zin_bug_resolve_{id}_form">`; without it, submit only re-renders the page.
- `resolvedBuild` is required even without a red star; pass `trunk`, otherwise submit returns `{"result":"fail","message":{"resolvedBuild":["『解决版本』不能为空。"]}}`.
- `resolution` accepts only enum values: fixed, bydesign, duplicate, external, notrepro, postponed, willnotfix, productized; Chinese `已解决` fails.
- Collect uid, resolvedBuild, and resolution before submission, and use enum values for `resolution`.
- After submit, verify both `zt_bug` status and `zt_action` history; closure requires both.

## Writeback Practice
- DBX bypass must INSERT `zt_action` and write comment/files in the same transaction, not merely UPDATE `zt_bug`.
- Status boundary is active → resolved → closed; closing is a separate step.
- Solution comments use three parts: root cause (mechanism), fix (file/interface/field), and commit ID.
- `assignedTo` follows "who reported it verifies it" by returning to the reporter; state this choice in reports.
- Parse zui-create component JSON with regex extraction → `html.unescape` → `json.loads` → select `items` by `name`.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zentao_http_resolve",
  "source_extraction_id": "88f5fe14d48d4261aedbdc26cbddfb4f",
  "version": 3,
  "memory_type": "entities"
}
-->