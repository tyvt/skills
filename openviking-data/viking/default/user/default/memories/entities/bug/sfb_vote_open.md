---
audit_status: valid
last_checked: 2026-12-02T00:42:00+08:00
verdict_note: 2026-12-02 明确 H5 非空 url 会打开成功返回 true，但不校验 replace 是否真正换页；在嵌套 iframe/顶层不可导航或异步无用户激活场景可能被容器忽略，结合 BDC 已证伪 replace 本身失效，这成为更贴合极少数不跳的解释。
---
# 业主决策确认后无反应与打开失败
苏服办 C 端业主决策确认后表决页打不开、加载关闭无反应或仅一闪而过 toast 的排查、修复与 11-30 回退后复发。

## 问题与反馈
- 少数业主点确认后加载结束无反应、不跳转，多数正常；录屏中加载已关、地址未变、页面完全没离开、无任何提示。
- 线上地址 `https://wygl.wxwgzx.com:8989/szh5/sfb/`；2026-11-27 按线上包核对脚本为 `usePortal.ee8685ea.js`，不再以本地 dist 判断；该包已有 300ms 后失败提示（一闪而过 toast，容器内不易看见），并非旧包。
- 2026-12-01 用户日志：两接口均 `code:200`、url 完整、`error=""`、无 JS 报错——问题不在接口/参数，卡在"拿到 url 后没跳走"。

## 排查结论与证伪
- 用户不认可早前「苏服办拦外链」「表决页跳回首页致页面刷新」两条结论；助手复核确认不成立（表决链接域名相同仅参数不同、录屏里什么反应都没有、真机跳转不可能看不出来）。
- 唯一吻合路径：投票地址已拿到、`window.location.replace` 被调用且未报错，代码当成跳转成功不再提示，但执行后页面仍停在原地；失败用户参数现有代码未保留，尚不能断定 `replace` 为何没带走页面。
- 2026-12-02 补充：H5 `navigateToExternalUrl` 对非空 url 直接 `Promise.resolve(true)`，无 try/catch 包住 `window.location.replace`；因此有接口 url 时几乎不会返回 false，`opened === true` 只表示「已发起 replace」而非「页面已真正换页」。
- 域名拦截或外链打不开会弹「业主决策页面无法打开」、接口失败会弹「业主决策页面打开失败」、跳走再跳回真机可见页面切换，录屏中均无此表现；链接域名相同只能排除按域名拦截。
- 2026-12-01 测试同事证伪两假设：数据库删绑定关系后直接点未复现（排除"首次选房返回路径"）；安卓也偶发（排除 iOS/bfcache，助手撤回 iOS 27.2 推断）。
- 最可能方向（未坐实）：11-30 回退把 11-27 已修复老问题带回；"偶发、安卓也有"可由容器版本/机型对 `location.replace` 支持差异解释。
- 2026-12-02 收窄：`withVoteParams`（usePortal.js 320-324）只同步拼字符串，一般非空 detail.url 不会被拼成空串，极端 `encodeBase64Utf8` 才可能抛错并进 catch；`navigateToExternalUrl`（portal.js 412-432）H5 分支 url 为空才 resolve false，非空即 resolve true，`replace` 在 sandbox/跨域 iframe 可能 SecurityError 后 reject 进 catch，但当前没有静默吞错。
- 与「接口成功、有 url、却不跳」关系（2026-12-02）：`fetchOwnerDecisionVoteUrlDetail()` 成功且 url 非空 → `withVoteParams(detail.url)` 一般仍非空 → `navigateToExternalUrl(finalUrl)` 因非空返回 true；故 false 多见于最终串为空或非 H5 resolve/路由失败，和已证伪的「resolve 拦 420 字 url」不吻合。更隐蔽的是 `opened === true` 但 `replace` 在嵌套 iframe/顶层不可导航环境没真正换页，浏览器可能不抛错或抛错未区分，表现就是有 url、逻辑认为跳了、用户仍停门户。

## 修复与回退历史
- 用户明确要求给修复方案、强调没有任何提示且不存在一闪而过提示；苏服办打开外部页正式接口是 `lightAppJssdk.navigation.show`，原用 `window.location.replace`（调用不报错即当成功、部分手机页面不动且无提示），11-27 已改为容器接口打开表决页；普通浏览器无苏服办接口仍走原整页跳转。
- 打不开时用必须点确定的对话框「业主决策页面无法打开，请稍后重试」，点「知道了」关闭且不自动消失，不依赖会消失的 toast；模板原把点击写成函数调用、处理写成页面一显示就执行致一渲染就关弹窗，已改成点「知道了」时才判断关闭。
- 2026-11-30 上午回退 `navigation.show`；当前 HEAD `606626e` 的 H5 跳转为 `window.location.replace` + `return true`（usePortal.js）。

## 验证与当前状态
- 2026-11-27 提交推送子模块 dev_wuxi-sfb `2b9f75f`（fix(portal): 业主决策确认后加载关闭仍提示打开失败）与父仓 main-sfb `1188318`（gitlink 对齐 `2b9f75f`），`ls-remote` 与本地 HEAD 一致；语法检查与构建均通过，此为 300ms toast 版本。
- 本地 nginx 无该项目站点，临时站点不能替代苏服办容器，改用页面脚本调用改过的打开逻辑核对失败提示（模拟接口不回调）；`uni.showModal` 在该 H5 运行时被调用却不渲染，改用页面内确认弹窗组件。
- 页面脚本一度弹出旧确认框，因仍加载构建前缓存的旧入口脚本，强制重载清会话缓存后新包才加载；2026-11-27 本地验证失败弹窗可见、点「知道了」关闭且不再进入表决，已清理临时文件和本地服务。
- 待真机数据（本地无 SFB 部署环境）：跳转时 `window.location.href` 是否变化、页面是否在 iframe/webview（`window.self === window.top`）、`navigator.userAgent` 与容器版本；代码未再动（HEAD 仍 `606626e`），先恢复 `navigation.show` 还是先采真机日志待用户决定。
- 2026-12-02 新增验证点：表决不跳时看地址栏是否一直为门户 H5 origin + hash、从没变成 `wxzj.wxwgzx.com`；对比手动点进业主决策 vs 灵犀回来自动进（自动路径更易复现）；看 bdc 是否曾卡在「正在跳转不动产授权…」（外站 replace 也没生效）。
- 2026-12-02 BDC 对比结论：BDC 和业主决策外跳在 H5 最终都用 `window.location.replace`，不是两种浏览器 API；BDC 先在门户内 `uni.navigateTo` 到 `/pages/face/bdc`（usePortal.js 约 247 行），再在该页 `onLoad` 几乎同步 `window.location.replace(webUrl)`（bdc.vue 约 85-86 行）；业主决策是接口返回后的异步 replace。差异主要在应用内中转页、调用时机、无用户激活的异步外跳、域名策略（BDC `servers.workplat.com`，表决 `wxzj.wxwgzx.com`）与容器对首页/子页离站策略可能不同。

<!-- MEMORY_FIELDS
{
  "category": "bug",
  "name": "sfb_vote_open",
  "source_extraction_id": "5e5ddbda027f42ba9fe0eab251060b3e",
  "version": 3,
  "memory_type": "entities"
}
-->