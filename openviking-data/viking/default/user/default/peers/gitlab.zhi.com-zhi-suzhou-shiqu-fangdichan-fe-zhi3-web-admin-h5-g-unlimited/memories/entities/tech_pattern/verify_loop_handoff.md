# Agent Browser Call Limit And Forced Handoff
Frontend real-device verification depends on agent-browser; its session call quota and cost threshold can interrupt work and force handoff.

## Constraints
- agent-browser guard counts per session; after more than 12 accumulated calls in a session, verify-loop blocks progress and changing execution path cannot bypass it.
- Reaching the session cost threshold triggers forced handoff; stop per the 9-section handoff document and schedule a new session (for example 2026-11-24 09:20:10).

## Process Impact
- The frontend verification gate requires real-device verification to pass before submitting, pushing, or writing back to Zendao; without it, only hand off and do not draw conclusions.
- If a site requires captcha login and only property-filing business accounts are available (for example 8103 "昆山物业公共服务平台"), verification is blocked and screenshots move to the next hop.

## Response
- Plan browser call counts in advance so verification does not exhaust the quota.
- Handoff documents must state landed changes, build/ESLint results, unverified reasons, and next-hop todos.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "tech_pattern",
  "name": "verify_loop_handoff",
  "source_extraction_id": "d53ec662b8af461cbd2021ca570f1921",
  "version": 2,
  "memory_type": "entities"
}
-->