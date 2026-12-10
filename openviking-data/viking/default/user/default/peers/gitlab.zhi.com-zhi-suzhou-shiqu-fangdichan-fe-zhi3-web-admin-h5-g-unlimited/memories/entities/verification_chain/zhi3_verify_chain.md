# zhi3 Verification Chain
Local and real-browser verification chain for the zhi3 personnel-change UI; this chain was previously referenced as `zhi3_local_verify_chain`.

## Local Verification
- hop3 verification used local port 8098 with a static service, new build artifacts, and API proxy 9002; no 9002 upload was needed.
- Real-browser verification stalled because clicking login on 8098 redirected to 8101 and 8098 had no token because of stale login; it required re-login with a county account.
- On 2026-11-24, hop7 concluded that HTTP 400 was a backend defect (NPE; see the `fangdichan_backend` entity).
- The frontend thin-shell fix was correct, but the page rendered 0 fields because of the 400 and could not pass the verification gate; the hard constraint forbade an empty ZenTao write-back.
- hop5 tested two valid dev-DB ids, one 9002 id, and five account/data combinations; all returned 400, so changing data did not help.

## Outstanding Actions
- Outstanding chain actions were real-device screenshots into the session and user confirmation, commit/push, ZenTao write-back with embedded image, and artifact cleanup.
- Handoff docs: `HANDOFF-CHAIN-zentao6891-personnel-change-ui-hop2-20261124-1009.md` had 9 sections and chain_id/hop=2/maxHops=10; `HANDOFF-CHAIN-zentao6891-personnel-change-ui-hop7-20261124-1312.md` had 9 sections, with section 4 unfinished items and section 6 startup template.
- hop7 cost 1.01M and triggered P0 hard handoff.
- hop8 schedule `schedule-fb1dd7dd…` was triggered on 2026-11-24 13:13 in a new session and had pending dev-DB credentials, residual java PID `27748`, and `estate-manange-v3` worktree cleanup.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "verification_chain",
  "name": "zhi3_verify_chain",
  "source_extraction_id": "731bf389ddac4df88fb4e5d6f9351370",
  "version": 1,
  "memory_type": "entities"
}
-->