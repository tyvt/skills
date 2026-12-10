# 禅道 Bug 7035
ZenTao Bug 7035 in 苏住房防汛 C 端 (`zhi2-mobile-query-h5-c`) covered rescue submission returning through a fallback that lost property-area and warning-event parameters and generated a blank mid-inspection page over the original page; the 2026-11-27 full chain completed and terminated.

## Work Item and Symptoms
- The link `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7035` was confirmed active.
- Attachment `24684.jpg` showed the page after submission with the property area empty and `请输入小区名称搜索`; `24685.png` showed the correct page after another return with `嘉越时代花园`.
- After submission, the area was missing until another return restored it; the page stack was inferred as […, original inspection with area, new inspection without area].

## Root Cause
- `workbench/index.vue:66-70` entered mid-inspection with `complexId/complexName/eventId/eventName`; `inspection/index.vue:157-174` used them to lock the area with `areaLocked=true`.
- `inspection/index.vue:210-216` `openRescue()` passed only `complexId/complexName` and omitted `eventId/eventName`.
- `rescue/index.vue:96-99` preferred `navigateBack` after success; the fallback `uni.redirectTo('/pages/inspection/index?kind=mid')` passed only `kind`, dropped area/event parameters, and left `fromStageDialog=false` so the area was hidden.

## Fix and Verification
- Three fixes were made: `openRescue()` added `eventId/eventName` including encoding, `rescue onLoad` received them, and fallback `redirectTo` carried `complexId/complexName/eventId/eventName`; `eventId` and `stageSelection` were refs.
- The orchestrator review noted missing E2E coverage; a `page.route` mock API login-free mode referencing bug6769 was added, review passed, manual confirmation was obtained, code was changed, and H5 `npm run build` passed with exitCode=0; later hops changed only E2E locators/assertions, not production code or dist, and reused the earlier build baseline.
- E2E had three root causes: baseURL=8095 was Huishan C-end local (root `D:/repository/惠山二期H5/dist`, old build commit `2332361`, main JS `/js/index-e7dbaceb.js`) while flood C-end local was 8150 (root `D:/repository/苏住房防汛C端/dist`, new build `index-OtwsmdoP.js`), so `E2E_BASE_URL=8150` was used without changing config; uni-app H5 filtered native input `aria-label`/`placeholder`, so stable attributes were used (property area `input[maxlength="140"]`, contact `input[maxlength="30"]`, phone `input[type="number"]`, two textareas by nth); `redirectTo` double encoding decoded Chinese in `onLoad` and then encoded again through `encodeURIComponent` and uni-app routing (`complexName=%25E5%2598%2589...`), while functionality was correct and assertions used `decodeURIComponent(params.get(...) ?? '')`.
- E2E passed 3/3 with exitCode=0 in 2.8s using baseURL=8150.
- Real-device verification opened the parameterized inspection URL directly without login, refuting hop1's "8150 captcha blocked" judgment; a same-process Playwright open+eval+screenshot produced `C:/Users/Administrator/AppData/Local/Temp/bug7035-verify-20261127-091755.png`, showing `物业管理区域：嘉越时代花园` and `⚠️ 紧急求救`; `请求失败 HTTP 502` was an unmocked template API issue unrelated to area restoration; the user confirmed and authorized submit/push/writeback under the ZenTao no-second-question rule.

## Delivery and Cleanup
- Commit `0fbc7d6` was pushed to `origin/dev`, covering `inspection/index.vue:210-219`, `rescue/index.vue:26-35,100-112`, the E2E spec, and dedicated config; `ls-remote` matched.
- ZenTao 7035 had `status=resolved / resolution=fixed / resolvedBy=tiany`, action `100944` with screenshot attachment `24719` rechecked in storage; build was not rerun because the hop1 baseline had exitCode=0 and production code was unchanged in that session.
- Cleanup cleared the 0-byte abnormal untracked files `({src` and `x.src.includes('code')` from an 08:41 shell quoting accident, plus `.task-state/` and `test-results/`; `job_list` had no residual background tasks, no pending items remained, and the chain terminated without scheduling.
- Hop1 hard handoff was `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-禅道7035求援提交返回丢区域-hop1-20261127-0854.md`, scheduled for 2026-11-27 08:55:27 as hop1/10.
- Hop2 hard handoff was `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-禅道7035求援提交返回丢区域-hop2-20261127-0919.md` (9 sections, section 4 with 4 unfinished items); next hop `schedule-e0672784-1b62-4be8-a058-669574af7a2d` at 2026-11-27 09:20:20 new_once completed closing work.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7035",
  "source_extraction_id": "0986387b88864528bc28e564b91679e1",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->