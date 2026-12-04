# 业主决策表决外跳
SFB H5 的业主决策表决外跳链路曾出现接口有 URL 但页面不跳转的问题，排查聚焦 `resolveWebViewUrl`、URL 差异与 H5 跳转方式。

## 代码链路与环境
- `src/utils/portal.js` 含 `navigateToExternalUrl`、`resolveWebViewUrl`；`withVoteParams` 拼装 `topicvoteid` 与 `backUrl`（base64 再 `encodeURIComponent`）；`src/hooks/usePortal.js` 含 `getOwnerDecisionToken`、`getOwnerDecisionVoteUrl`；`src/pages/home/index.vue` 挂载业主决策调试弹窗。
- `resolveWebViewUrl` 拦危险协议、只要 https、域名须在白名单 `VITE_WEBVIEW_ALLOW_HOSTS`；2026-12-01 前两条外跳链路不一致：不动产人脸（`bdc.vue:86`）用本地 `TARGET_BASE_URL` + 短 query、无 `withVoteParams`，H5 不 resolve 直接 `location.replace(webUrl)`；业主决策（`openOwnerDecisionVoteH5`→`navigateToExternalUrl`，`portal.js:416-421`）用后端整条 URL、必经 resolve（https + 白名单 + `new URL` 序列化），失败静默返回 false（无 toast）导致调试弹窗常驻并触发 `notifyOpenFail`（`usePortal.js:346-349`）。
- H5 跑在第三方 HTML iframe 内（小程序内同样包一层）；源码 iframe 仅 `webViewUrl.js:108` 有「通知父页退出」postMessage、无跳外链通道；`App.vue:77-98` 确认 iframe 子页身份（`window.self === window.top` 时 return）。
- 待确认诊断字段：`inIframe`（self===top）、replace 前 `resolveOk`/`resolveMessage`、`urlLen`/query 键数、`hrefBefore`/`hrefAfter1s`；此前另提过 self/top、UA、跳转方式、1s/3s href，待客户截图。

## 现象与证伪
- 2026-12-01 现象：接口 200、有 url、但不进表决页；`tokenRes`/`urlRes` 均 code 200、URL 有效，域名 `wxzj.wxwgzx.com` 在 `.env.production` 的 `VITE_WEBVIEW_ALLOW_HOSTS` 白名单内，但页面不跳转、弹窗常驻且无报错。
- 已证伪：「iframe 导致 location.replace 失效」「iOS WKWebView bfcache 僵尸态（受影响用户 iOS 27.2）」「复用 tryRecoverByReload」均被用户真机实测逐条证伪；关键反证是 `bdc.vue:86` 跳不动产人脸同样用 `window.location.replace(外链)` 却能正常跳，说明同环境 replace 有效。
- URL 差异：不动产人脸 URL 本地拼装（`TARGET_BASE_URL` + 6 参数、结构稳定、长度可控）；表决页 URL 后端原样返回（约 420 字符、多段 Base64 编码 `token`/`certificateNum`/`ownerName`/`ownerPhone`/`ownerPropertyID`/`houseId`、含 `&&version=v1` 双 &）；实测双 `&&` 无害（`new URL()`/`URLSearchParams` 正常解析 7 键、空键 0，主流 WebView 容错，非跳转失败原因）。
- 现状判断：仅极少数客户出现、同事正常、客户无法配合测试，无法复现故未定性；序列化经 node 验证不破坏 base64，不宜当根因，更应盯 resolve 偶发 `ok:false` 却被当成「有 url」（弹窗展示的是接口数据而非 replace 已执行）。

## 方案决策
- H5 去掉 resolve 的判断：从能否跳出看非必须（不动产已证明 H5 可不加），从统一外跳封装看会强制走一遍；属安全策略 + 排障策略选择，根因未定性不宜当唯一答案。
- 若 resolve 失败但接口仍有完整 url（弹窗可见）而 replace 不执行，多数客户正常时同一 host 应大多过白名单，单靠去掉 resolve 不足以解释「极少数、安卓/iOS 都有」。
- 2026-12-01 三个方向均需先出计划 + 用户确认再改代码：①仅决策 H5 直接 `replace(withVoteParams(url))`、不走 `navigateToExternalUrl`，小程序/App 仍走 webView + resolve；②保留 resolve 改可观测性，失败时弹窗/toast 打出 `result.message`（当前静默 false）；③放宽而非全删、决策 host 已在白名单时不变，只对已知表决域名做最小 https 校验。
- 用户决定直接移除（采纳 B「决策 H5 跳过 resolve」更彻底做法），理由：该项目只有 H5、不涉及非 H5 端；计划文档已审核并经确认实施。

## 变更验证与待办
- 2026-11-30 回退把 H5 跳转从 `navigation.show` 加 8 秒超时改回 `window.location.replace(result.url)`；调试弹窗无 `import.meta.env.DEV` 守卫但按用户要求保留。子模块提交 `606626e` 推送 `origin/dev_wuxi-sfb` 且远端 SHA 一致；父仓 `main-sfb` 提交 `c58fd72`（`chore(sfb): 更新业主决策跳转回退子模块指针`），gitlink `7acd013`→`606626e`，已推送且远端 SHA 一致、工作区干净。重打附注 tag `202611301544`，注释「回退业主决策H5跳转为整页跳转，修复容器传参异常（子模块 606626e）」，tag 对象 SHA `0cf46c74` 两端一致；旧 tag `202611301400`（→`6f64990`）、`202611301419`（→`baf3adc`）按用户「重打」指令保留未删，删除远程 tag 不可逆。
- 2026-12-01 10:00 会话时代码未改、HEAD 仍为 `606626e`、无新改动。2026-12-01 子模块提交 `7a9f178`（`fix(portal): 选房每次强制人脸并关闭业主决策调试弹窗`）推送 `origin/dev_wuxi-sfb`，HEAD 由 `606626e` 推进至 `7a9f178`、关闭了业主决策调试弹窗；`tests/unit/owner-decision-post-action.test.mjs` 被子模块 `.gitignore` 忽略、未打进本次 commit（后续入库需 `-f` 或调整 ignore 规则）；本次未执行 `npm run build` 与苏服办实机验收。
- 2026-12-01 落地 H5 外跳移除 `resolveWebViewUrl`：`navigateToExternalUrl` 的 `/* #ifdef H5 */` 分支仅 `location.replace(u)`，`resolveWebViewUrl` 留在 `/* #ifndef H5 */`（条件编译，不影响纯 H5 包）；新增 `tests/verify-portal-h5-nav.mjs` 静态契约检查，`node` 检查与 `npm run build` 通过；无 SFB 部署登记、未做 agent-browser 截图。2026-12-01 11:55 会话时该改动已提交为 `ef9763e`；线上验证「是不是 resolve 害的不跳」需上 tag `202612011823` 后的包，验证「旧包下 url 会不会被 resolve 拦」仍需用户提供完整 url。
- 2026-12-01 11:55 复测：本会话和 `D:\plan` 交接文档均未找到当时贴的完整表决 URL（只有 `wxzj.wxwgzx.com`、420 字、双 `&&` 等描述），故按生产白名单 + 同形态样例跑 resolveWebViewUrl（与 `webViewUrl.js` + `.env.production` 一致）：白名单 `VITE_WEBVIEW_ALLOW_HOSTS = wxzj.wxwgzx.com`；`https://wxzj.wxwgzx.com/h5vote/example?a=1&&b=2` → ok: true（`new URL` 后 href 不变、含 `&&`）；`https://wygl.wxwgzx.com/szh5/sfb/` → ok: false（「该链接不在允许访问的域名范围内」）；`https://vote.wxwgzx.com/foo` → ok: false（不在白名单）。结论：表决链若接口返回 `wxzj.wxwgzx.com` 的 https 绝对地址，当前生产配置不应因 resolve 拦下；`&&`、长度 420 在样例里不会单独导致失败。易误判：门户页可能是 `wygl.wxwgzx.com`、与表决外跳 host 往往不同，拿门户链跑 resolve 会失败但不能代表表决 url。复测缺口：没有约 420 字符真实生产 url（无法断言历史包下这条 url 的 resolve true/false，如偶发 host 变种、非 wxzj 子域）；没有 SFB 部署登记/登录态（不能在生产点「业主决策」拉现场 url）；已请用户补 `data.url` 整段（可打码 token 段、保留域名与 query 结构），以便本机同脚本打出 ok/message/href 长度。


<!-- MEMORY_FIELDS
{
  "category": "业务功能方案",
  "name": "owner_vote_jump",
  "source_extraction_id": "b1aa989a84394db082085a88a770881d",
  "version": 1,
  "memory_type": "entities"
}
-->