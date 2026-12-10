# 禅道 Bug 7245: C-end Election List Shows Raw Enum Value
Zentao bug 7245 was a front-end display defect in the Wuxi Xishan property-management C-end owner H5 (xishan-owner-h5): the election list business type showed raw enum "2" instead of the label "业委会选举表决"; as of 2026-12-03 the root cause was fixed, verified, committed, pushed, written back to Zentao, and the chain terminated.

## Defect and Reproduction
- Bug link: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7245.
- Symptom: the C-end owners committee election list business type showed raw "2"; the detail page correctly displayed "业委会选举表决" via `getDictLabel(..., getDict('decision_business_type'))`.
- OpenViking matched a similar historical issue "一般表决列表业务类型空白：字典过滤"; the root-cause pattern was close.
- Before changes the worktree was clean on branch `main-feature-v2`.

## Root Cause and Fix
- Root cause: `pages_ownerV2/elect/index.vue:39` wrongly imported the old component `pages_owner/decision/components/DecisionList.vue`, whose line 20 directly interpolated `{{ item.decisionBusinessType }}` and whose dictionary loading at lines 69-71 was commented out; the V2 component in the same directory already used `getDictLabel` (line 20) and loaded the dictionary (line 69).
- Fix: changed the line 39 import to the V2 component (diff confirmed a safe drop-in); `git diff` was a single line.
- Plan review scored 82/100 and was user-confirmed before implementation; `npm run build` passed (exit 0, only pre-existing warnings).

## Verification
- Relevant behavior: `isSuZhuFang` is hardcoded `true` so the label always renders; `getDict` calls `GET /system/dictData/listByType/{type}`, the list calls `POST /autonomy/AppDecision/listDecisionView`, and the built-in API base URL was `http://192.168.1.100/api`.
- The page requires Lingxi (WeCom) SSO login with no account available in the panel; earlier attempts hit agent-browser CLI hangs in Windows/MSYS and auto-login lacked OAuth parameters. This session injected a mock login state plus mock list/dictionary APIs via an init script (enum `decisionBusinessType='2'` and dictionary `2→业委会选举表决`).
- Verification passed on 2026-12-03: the card rendered "业委会选举表决" instead of raw "2", with the myState label, date range, and participate button normal; screenshot `C:/Users/Administrator/AppData/Local/Temp/zt7245-verify-20261203-174600.png` was embedded in the session and user-confirmed.
- Limitation: this was component-rendering verification with a mock login state; the real-account SSO end-to-end flow still needs a follow-up test if required.

## Delivery and Cleanup
- Commit `7f20400` was pushed to `main-feature-v2`.
- Zentao writeback in a new transaction: product=22, project=204, execution=205, openedBy=zszhangguojian; `zt_bug` was set to status=resolved / resolution=fixed / resolvedBy=tiany / assignedTo=zszhangguojian.
- `zt_action` id=104715 embedded the verification image; attachment fileID=25658.
- Cleanup: temporary screenshots/scripts/logs deleted, two background jobs killed, workspace `git status` clean; chain terminated.
- Prior handoff: `D:\plan\无锡锡山业主决策H5\HANDOFF-CHAIN-禅道7245业务类型显示枚举值-hop1-20261203-1737.md` (chain_id=禅道7245业务类型显示枚举值, hop1/10); its next-hop schedule was `schedule-5bf02341-28ab-481a-99ae-c520bbebbde1` (session 2026-12-03 17:38:05) planning a mock `selectAppDecisionList` bypass.


<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7245",
  "source_extraction_id": "5bde5d8b83544cf6a30053797b0f7c3f",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7245",
  "source_extraction_id": "5bde5d8b83544cf6a30053797b0f7c3f",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->