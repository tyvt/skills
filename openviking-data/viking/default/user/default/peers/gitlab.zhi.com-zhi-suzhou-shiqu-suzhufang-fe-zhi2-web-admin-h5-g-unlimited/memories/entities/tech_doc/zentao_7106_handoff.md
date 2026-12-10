
# ZenTao 7106 Handoff
This document records the handoff chain rules, schedules, cost caps, verification gate, and closeout tasks for ZenTao bug 7106.

## Chain Rules and Acceptance
- chain_id is `禅道7106小区公告返回404`; it began at hop=3 with `maxHops=10`, reached hop6→hop7 on 2026-11-30, and at hop7 section 4 was still non-empty, so the chain continued rather than terminated.
- The handoff matched the new-session context (no conflicting old memory) and the document was authoritative; section 5 and reminders said `maxHops=10`/`hop>=10` termination, but AGENTS.md (P0, 2026-11-23) requires no maxHops, no maxHops in schedule prompts, and no voluntary termination while work is unfinished.
- Acceptance requires frontend verification-gate user confirmation, commit/push in both repositories excluding `bun.lock` and `bootstrap.yml`, ZenTao 7106 writeback with a screenshot, and zero artifacts; no commit or writeback is allowed without user confirmation.
- Completed work that must not be rerun: the three code changes, frontend baseline/post-change builds, backend Maven failure diagnosis, ZenTao root-cause check, and captcha-login diagnosis chain.

## Schedule and Cost Handoffs
- hop4 handoff scheduled the next session for 2026-11-30 15:58:21 +08:00 (target=new_once, active and at the top of the list).
- hop6 hit the 151k > 150k cost cap, wrote `D:/plan/苏住房G/HANDOFF-CHAIN-禅道7106小区公告返回404-hop7-20261130-1644.md`, and scheduled hop7 (`schedule-d2bff87a...`, DTSTART `2026-11-30T16:45:49+08:00`, target=new_once, hop7/10).
- hop7 also hit 151k > 150k, wrote the 9-section `HANDOFF-CHAIN-禅道7106小区公告返回404-hop8-20261130-1647.md` with verification status and failure reason, and scheduled hop8 (`schedule-9867...`, DTSTART `16:48:32`, current+15s, target=new_once) with a prompt that omitted maxHops.

## Pending Closeout
- Section 4 pending work: re-export the current captcha image, recognize it, log in for a token, open changed pages and take screenshots, self-check, present and embed images, ask_user_question confirmation, then commit/push both repositories, write back to ZenTao 7106 with screenshots, and clear artifacts.
- hop6 made no code changes or new build, stopped the background browser job, and had previously cleaned temporary artifacts; login reached only the captcha layer with no token or screenshot.
- hop7 stayed in handoff rather than a verifiable state: no commit or writeback occurred, five hop7 temp captcha helper artifacts were deleted, and pre-existing `cap-*` files from hop5/other tasks were left untouched.




<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "tech_doc",
  "name": "zentao_7106_handoff",
  "source_extraction_id": "bb75622157f7464cac61842439aac6d5",
  "version": 1,
  "memory_type": "entities"
}
-->