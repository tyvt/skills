# Portal Ticket Return Gate
The handheld login flow persists the portal return URL only after a successful ticket exchange.

## Code Behavior
- In `login/index.vue:263-269`, `savePortalReturnUrl()` is called only after `portalTokenByTicket(urlTicket)` succeeds and returns a valid token string.
- A fake ticket returns HTTP 400, so it does not write `portal-return-url`.
- The chain forbids mock-token bypass; a legal token must come from a real login.

## Verified Path
- Branch A opens a new tab from the t1 portal tab with `window.open` and a `ticket`, making the portal the referrer.
- The ticket-exchange chain then writes `portal-return-url`, which must be confirmed with eval before logout verification.
- Branch B was already verified in hop22 and was explicitly not to be rerun in hop23.

## Source Context
- This pattern was recovered in hop23 from the bug7120 handoff, hop13 real ticket-exchange notes, hop22 handoff, and targeted code reads.
- It applies to ZenTao 7120 in the `zhi2-mobile-shimin-h5-b-unlimited` handheld client.
- At the time of review, t2/t4 used `user=mock-token-z7120` and lacked a legal login state.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "technical_pattern",
  "name": "portal_ticket_return",
  "source_extraction_id": "3c033e58f37c4f68ab07f816ce50104e",
  "version": 1,
  "memory_type": "entities"
}
-->