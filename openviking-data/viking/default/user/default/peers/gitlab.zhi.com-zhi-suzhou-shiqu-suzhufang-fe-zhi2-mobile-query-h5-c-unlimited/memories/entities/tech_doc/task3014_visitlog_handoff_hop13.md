# HANDOFF-CHAIN-task3014-visitlog-hop13-20261202-1512（实体记录）


# HANDOFF-CHAIN-task3014-visitlog-hop13-20261202-1512
Records the post-hop12 handoff state of the `task3014-visitlog` chain to hop13 after hop12 hit its cost ceiling, written on 2026-12-02.

## Location and Chain
- Path: `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop13-20261202-1512.md`.
- chain_id=`task3014-visitlog`; this is hop12→hop13; hop12 hit the cost ceiling (155k) with Section 4 items still open, so the chain continues with no maxHops and no termination.
- Schedule `schedule-e966228d-6058-45cf-9fc1-192966d30cf9`, DTSTART=2026-12-02T15:14:02+08:00, target=new_once, prompt without maxHops; DSH Web session-list visual ordering could not be verified with available tools and was skipped.
- Original goal: register the service to the gateway → local deployment proxy to the gateway address → agent-browser pure-frontend 验证 (no direct API bypass); Zendao #3014 / story #1558: verify G-side UV 1→2, C-side only tracks without display.

## Decisive Breakthrough This Hop (Do Not Repeat)
- The blocking 404 root cause is resolved: the common-framework auth service was successfully started and registered to the gateway's yulin Nacos (`192.168.1.129:9211`, healthy:true, PID 24056, 9211 LISTENING).
- The gateway no longer adds "Unable to find instance" errors (latest still 15:01:51; no new errors after the service started at 15:11:51); an empty-body userLogin probe returned 200; the MyBatis/logback errors in the log were confirmed non-fatal and the app is scheduling normally.
- yulin Nacos (192.168.1.110:18848, namespace yulin) holds 22 configs including common-framework.yml pointing to DM auth DB 112.46.76.238:15236/COMMON_FRAMEWORK, separate from the visitLog DB; the service was launched with yulin credentials and registration IP 192.168.1.129, leaving gateway/service-expand untouched; service-expand was running with discovery disabled (doc/runtime discrepancy left undisturbed).
- Already excluded: captcha recognition, nginx rewrite (`/api/v2.0/(.*)`→`/v2.0/$1`), and gateway route registration; the userLogin 404 root cause was common-framework not running (503→404); a wrong captcha is intercepted by the filter with a 200 business error, while a correct captcha routes to `lb://common-framework` and produced 404 when no instance existed; the two-Nacos difference is gateway on yulin vs auth service defaulting to dev.

## State and Next Steps
- No source changes, no build (build-gate not applicable), no 提交 or writeback (validation gate not passed) this hop; the auth service process is intentionally left running for the next hop's browser 验证.
- hop13 TODO: G login (enlarge captcha for manual reading → type e149 → click e143) → agent-browser pure-frontend UV 1→2 验证 (C-side tracks only) → validation gate screenshots/self-check/present/user confirmation → three-branch 提交 and Zendao #3014 writeback with screenshots → process artifact cleanup.
- Completed items in Sections 3/4 (404 root cause, two-Nacos difference, session/login page reachable, gateway/nginx visitLog 200, captcha recognition excluded, auth service started and registered) are not to be repeated; the handwritten handoff document is authoritative.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "tech_doc",
  "name": "task3014_visitlog_handoff_hop13",
  "source_extraction_id": "54fa97d815cf486981fc68e17b390aa3",
  "version": 1,
  "memory_type": "entities"
}
-->