# Summary
On 2026-12-04, a fresh cache-free browser session confirmed cardValue=1, isMaintainDecision=true, and labelDisabled=false for the Wuxi Huishan maintenance-fund vote form; the earlier cardValue=0 came from stale cached detail32.js because nginx sets 'expires 7d' on JS. The start time was fillable and the end time unlocked after filling it. A clean screenshot was taken and the user confirmed verification passed.
# 2026-12-04 (Friday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: **复验结论：修复完整生效。** 用全新浏览器会话（无缓存）重新加载 add 页，eval 确认 `cardValue=1`、`isMaintainDecision=true`、`labelDisabled=false`（此前 hop1 看到的 `cardValue=0` 是浏览器缓存了旧 `detail32.js`，nginx 对该 JS 设了 `expires 7d`）。填入表决开始时间后结束时间正常解锁。

最新验证证据（源码 detail.vue:670 改动后重新取证）：

![验证证据](<C:/Users/Administrator/AppData/Local/Temp/zentao-3127/vote-date-final-20261204-141647.png>)

由于上次你确认后源码又改了 detail.vue:670（cardValue 内联判断），按前端验证门需要你对新证据再确认一次。
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: User confirmed: "验证通过，提交推送并回写禅道". Now proceeding to git commit/push. Let me load the submodule-commit skill.

<!-- MEMORY_FIELDS
{
  "event_name": "card_value_verified",
  "goal": "Verify cardValue fix in browser",
  "summary": "On 2026-12-04, a fresh cache-free browser session confirmed cardValue=1, isMaintainDecision=true, and labelDisabled=false for the Wuxi Huishan maintenance-fund vote form; the earlier cardValue=0 came from stale cached detail32.js because nginx sets 'expires 7d' on JS. The start time was fillable and the end time unlocked after filling it. A clean screenshot was taken and the user confirmed verification passed.",
  "ranges": "84-86",
  "source_extraction_id": "7185d9ac6c354ee7bc671182773f8102",
  "version": 1,
  "memory_type": "events"
}
-->