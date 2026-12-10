# 业主决策表决外跳
SFB H5 的业主决策表决外跳曾出现接口有URL但页面不跳转，排查聚焦resolveWebViewUrl、URL差异与H5跳转方式。

## 代码链路与环境
- `src/utils/portal.js`含navigateToExternalUrl、resolveWebViewUrl；withVoteParams拼topicvoteid与backUrl（base64再encodeURIComponent）；`src/hooks/usePortal.js`含getOwnerDecisionToken/getOwnerDecisionVoteUrl；`src/pages/home/index.vue`挂业主决策调试弹窗。
- resolveWebViewUrl拦危险协议、仅https、域名须在白名单`VITE_WEBVIEW_ALLOW_HOSTS`。
- 2026-12-01前两条外跳链路不一致：不动产人脸（`bdc.vue:86`）用本地`TARGET_BASE_URL`+短query、无withVoteParams、H5不resolve直接`location.replace(webUrl)`；业主决策（`openOwnerDecisionVoteH5`→`navigateToExternalUrl`，`portal.js:416-421`）用后端整条URL、必经resolve（https+白名单+`new URL`序列化），失败静默false无toast，弹窗常驻并触发`notifyOpenFail`（`usePortal.js:346-349`）。
- H5跑在第三方HTML iframe内（小程序同样包一层）；源码iframe仅`webViewUrl.js:108`有“通知父页退出”postMessage、无跳外链通道；`App.vue:77-98`确认iframe子页身份（`window.self === window.top`时return）。
- 待确认诊断字段：`inIframe`(self===top)、replace前`resolveOk`/`resolveMessage`、`urlLen`/query键数、`hrefBefore`/`hrefAfter1s`；此前还提过self/top、UA、跳转方式、1s/3s href，待客户截图。

## 现象与证伪
- 2026-12-01：接口200、有url但不进表决页；`tokenRes`/`urlRes`均code200、URL有效，域名`wxzj.wxwgzx.com`在`.env.production`白名单，但页面不跳转、弹窗常驻且无报错。
- 已证伪：“iframe导致location.replace失效”“iOS WKWebView bfcache僵尸态（用户iOS 27.2）”“复用tryRecoverByReload”均被用户真机逐条证伪；关键反证是`bdc.vue:86`跳不动产人脸同样用`window.location.replace(外链)`却正常跳，说明同环境replace有效。
- URL差异：不动产人脸URL本地拼装（`TARGET_BASE_URL`+6参数、稳定、长度可控）；表决页URL后端原样返回（约420字符、多段Base64编码`token`/`certificateNum`/`ownerName`/`ownerPhone`/`ownerPropertyID`/`houseId`、含`&&version=v1`双&）；双`&&`经`new URL()`/`URLSearchParams`解析为7键、空键0，主流WebView容错，非失败原因。
- 现状判断：仅极少数客户出现、同事正常、客户无法配合测试、无法复现故未定性；node验证序列化不破坏base64，不宜当根因，更应盯resolve偶发`ok:false`却被当成“有url”（弹窗展示接口数据而非replace已执行）。

## 方案决策
- H5去掉resolve判断：能否跳出看非必须（不动产已证明H5可不加），从统一外跳封装看会强制走一遍；属安全策略+排障策略选择，根因未定性不宜当唯一答案。
- 若resolve失败但接口仍有完整url（弹窗可见）而replace不执行，多数客户正常时同一host应大多过白名单，单靠去掉resolve不足以解释“极少数、安卓/iOS都有”。
- 2026-12-01三个方向均需先出计划+用户确认再改代码：①仅决策H5直接`replace(withVoteParams(url))`、不走navigateToExternalUrl，小程序/App仍webView+resolve；②保留resolve改可观测性，失败时弹窗/toast打出`result.message`（当前静默false）；③放宽而非全删、决策host已在白名单时不变，只对已知表决域名做最小https校验。
- 用户决定直接移除（采纳B“决策H5跳过resolve”更彻底做法），理由：项目只有H5、不涉及非H5端；计划文档已审核并确认实施。

## 变更验证与待办
- 2026-11-30回退H5跳转从`navigation.show`加8秒超时改回`window.location.replace(result.url)`；调试弹窗无`import.meta.env.DEV`守卫但按用户要求保留；子模块提交`606626e`推`origin/dev_wuxi-sfb`远端SHA一致，父仓`main-sfb`提交`c58fd72`更新gitlink`7acd013`→`606626e`并推送、工作区干净。
- 重打附注tag`202611301544`，注释“回退业主决策H5跳转为整页跳转，修复容器传参异常（子模块 606626e）”，tag对象SHA`0cf46c74`两端一致；旧tag`202611301400`(→`6f64990`)、`202611301419`(→`baf3adc`)按用户“重打”保留未删，删除远程tag不可逆。
- 2026-12-01 10:00代码未改、HEAD仍`606626e`；当天子模块提交`7a9f178`（`fix(portal): 选房每次强制人脸并关闭业主决策调试弹窗`）推送`origin/dev_wuxi-sfb`，HEAD推进并关闭调试弹窗；`tests/unit/owner-decision-post-action.test.mjs`被子模块`.gitignore`忽略未入commit（后续需`-f`或改ignore）；本次未执行build与苏服办实机验收。
- 2026-12-01落地H5外跳移除resolveWebViewUrl：`navigateToExternalUrl`的`/* #ifdef H5 */`分支仅`location.replace(u)`，resolve留在`/* #ifndef H5 */`（条件编译不影响纯H5包）；新增`tests/verify-portal-h5-nav.mjs`静态契约，node检查与`npm run build`通过；无SFB部署登记、无agent-browser截图；11:55提交`ef9763e`，线上验证“resolve是否害的不跳”需tag`202612011823`后包，验证“旧包url是否被resolve拦”仍需用户完整url。
- 2026-12-01 11:55复测：会话与`D:\plan`文档均无当时完整表决URL（仅`wxzj.wxwgzx.com`、420字、双`&&`描述），按生产白名单同形态样例跑resolveWebViewUrl：白名单`wxzj.wxwgzx.com`；`https://wxzj.wxwgzx.com/h5vote/example?a=1&&b=2`→ok:true，`https://wygl.wxwgzx.com/szh5/sfb/`→ok:false（不在允许域名），`https://vote.wxwgzx.com/foo`→ok:false。结论：接口返回`wxzj.wxwgzx.com`的https绝对地址时当前生产配置不应被resolve拦，`&&`/420长样例不会单独失败；易误判门户页可能是`wygl.wxwgzx.com`与表决host不同；缺口：无真实~420字生产url、无SFB部署登记/登录态，已请用户补`data.url`整段（可打码token、保留域名与query结构）以本机复现ok/message/href长度。


<!-- MEMORY_FIELDS
{
  "category": "业务功能方案",
  "name": "owner_vote_jump",
  "source_extraction_id": "ee18edd1e494464ab733c70a8666fe63",
  "version": 2,
  "memory_type": "entities"
}
-->