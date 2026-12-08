# Summary
On 2026-12-08, localhost:8152 was confirmed to serve a stale/different build with an element-ui loader (index-sH1s42eK.js) while the fresh dist used index-CoRQoyR9.js; checking which nginx site owned port 8152 and reloading it to serve the current dist was proposed as the next step.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Let me do one quick check — the local site seems to be serving a different/stale build (element-ui loader), which may be a fixable blocker.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
=== local served ===
src="./assets/js/vue.min.js"
src="./assets/js/element-ui.js"
src="./assets/js/debounce.js"
src="./assets/js/dayjs.min.js"
src="./assets/js/crypto-js.min.js"
src="./assets/js/sign.js"
src="./assets/index-sH1s42eK.js"
assets/vendor-editor-HppmZ4VW.js
=== dist/index.html ===
src="./assets/index-CoRQoyR9.js"
=== dist mtime ===
-rwxrwxrwx 1 Administrators None     1095 08:34:32 dist/index.html

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Confirmed: localhost:8152 is serving a **stale/different build** (element-ui, `index-sH1s42eK.js`) while the fresh dist is `index-CoRQoyR9.js`. Let me check which nginx site owns port 8152 and reload it to serve the current dist.

<!-- MEMORY_FIELDS
{
  "event_name": "stale_nginx_build",
  "goal": "Diagnose stale served build",
  "summary": "On 2026-12-08, localhost:8152 was confirmed to serve a stale/different build with an element-ui loader (index-sH1s42eK.js) while the fresh dist used index-CoRQoyR9.js; checking which nginx site owned port 8152 and reloading it to serve the current dist was proposed as the next step.",
  "ranges": "111-116",
  "source_extraction_id": "b238477b5a094919b9949dff7869c35f",
  "version": 1,
  "memory_type": "events"
}
-->