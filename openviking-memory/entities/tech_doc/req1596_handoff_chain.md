# 需求 1596 交接 Chain


# Requirement 1596 Handoff Chain
This handoff chain records committee-count three-end redesign build, registration, capture attempts, evidence, and next hops for Requirement 1596.

## Build And Registration
- On 2026-12-02, `autonomy-build.log:1001` reported BUILD SUCCESS and the new jar generated at 14:46 contained the 1596 changes.
- The first Nacos startup failed because JVM default `file.encoding=GBK` decoded UTF-8 config and threw `MalformedInputException`; JPush appKey/masterSecret were empty.
- Restarting with `-Dfile.encoding=UTF-8` started Tomcat 9606 and printed `register finished`.
- Section 4 item 1, Nacos registration, closed after user authorization in hop13; local backend `192.168.1.129:9606` had healthy=True.
- hop17 reported duplicate Nacos instances causing load-balancing impact, completing that section 4 reporting item.

## Gateway And Capture
- The 2026-12-02 156k>150k cost ceiling caused stop-loss handoff at the boundary after the C-side gateway switch and before real-device capture; that hop had no code changes, commit/push, or Zentao.
- `sync.ps1` must run with pwsh 7 because Windows PowerShell 5.1 lacks `ConvertFrom-Json -AsHashtable`; the 31-site serial health-check silence over 120 seconds at line 108 is normal rollback-check behavior and must not be killed.
- hop20 continued from hop19 on 2026-12-02; section 4 remained unfinished, so C-side real-device range UI capture and validation gate stayed priority, using logged-in session `req1596-c2` and planned `fetch` calls to `listDecisionView`.
- The 2026-12-02 155k cost ceiling led to another stop-loss: account `13251776788` had no OPTION/bt2 decision data, so validation could not pass because of data, not code; there were no code changes, commit/push, Zentao, screenshots, or screenshot artifacts to clean.

## Data And Source Evidence
- `http.ts` has `x-encrypt` response decryption, so actual request URLs and user fields were read from performance entries; `listDecisionView` is POST/Bearer and unencrypted.
- Four direct `fetch` filter combinations returned `total:0` for OPTION/bt2 owners-committee election data.
- The only data found was NORMAL/bt4 "test20260515" (id `2055125507187396608`); its elect/detail body length was 0 and its detail POST returned 1400.
- In hop21, the assistant read the 80-line handoff doc fully and avoided re-reading/re-fetching because it gave the exact next action; the cause was recorded as large-file full read amplified by injected instructions.
- hop21 inspected dbx connections and the zentao-analyzer dbx reference to find the test DB, table structure, account complexId, and optionGroupList min/max storage before any insert.

## Handoffs And Next Hops
- hop16 handoff: `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-hop16-20261202-1450.md`; hop17 was scheduled for 14:50:36.
- hop17 handoff: `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-hop17-20261202-1455.md`; hop18 was scheduled for 2026-12-02 14:56:37 (`schedule-ba257ef1…`) and was first in the automation task list.
- hop20 handoff: `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-hop20-20261202-1505.md`, nine sections, including section 4 clarification items and section 9 continuation; hop21 was scheduled as `schedule-4a4e0e0c-b921-448d-9c24-125430e58521` at 15:06:04, target=new.
- In hop21, the 159k cost ceiling triggered stop-loss after persisting the user's choice: section 4 item 1 was resolved by authorizing one test OPTION/bt2 decision in the test database, with no further data-source clarification; findings included DBX connection list, no decision table in `COMMON_FRAMEWORK` requiring reverse lookup of id `2055125507187396608`, and local backend datasource in Nacos profile=test.
- hop21 handoff was written to `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-hop21-20261202-1515.md`; build gate was not applied because it was a handoff document, not code, and the first write retry succeeded; hop22 was scheduled for 2026-12-02 15:16:15 (target=new, no upper limit), with unfinished data creation, C-side real-device range capture plus validation gate, and still-frozen commit/Zentao work.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "req1596_handoff_chain",
  "source_extraction_id": "9cc93078936c477d9ef9263ff7ca8dfa",
  "version": 3,
  "memory_type": "entities"
}
-->