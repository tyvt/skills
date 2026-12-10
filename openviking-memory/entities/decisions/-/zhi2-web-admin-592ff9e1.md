---
decision_id: -/zhi2-web-admin-592ff9e1
source_repo: 门户/zhi2-web-admin
commit_sha: 592ff9e17618966a9ba2cba9721b937f85e70ab7
created: 2026-11-02
dedup_key: 7f533af89ac6e871
---

# perf(weak-network): 首屏骨架屏 + 关键资源 preload + Vue 补 defer



弱网实测（400kbps / RTT 300ms）发现三个问题，逐个修掉：

1. 首屏只有一个紫色转圈，入口 JS 要下十几秒，这段时间用户看不到任何
   与目标页面相关的信息。改为纯内联 CSS 画的布局骨架屏（门户/后台通用），
   尺寸取自 portal.scss 实测值（header 66px、panel 圆角 10px、表头 49px、
   数据行 48px），减少骨架到真实内容的布局跳动。零额外请求，
   Vue 挂载时整块被替换。同时删掉 3.4KB 不再使用的 loader CSS。
   实测五类页面路由（门户两个、后台首页、登录页、根路径）
   骨架屏均在 410~433ms 出现并铺满视口。

2. element-ui.js 是 178KB(gzip) 的 external 依赖，index-*.js 里的业务代码
   import 'element-ui' 指向全局 ELEMENT，必须等它执行完主包才能跑。
   原来它排在 crypto-js 等小文件后面，弱网下 11.3s 才下完。
   加 preload 后下载起点从 397ms 提前到 368ms，与 CSS 同时起跑。
   vue.min.js 一并 preload，href 与实际 script src 完全一致，实测无重复下载。

3. 同一批外部脚本里唯独 Vue 运行时漏了 defer，被当成同步阻塞脚本，
   浏览器解析到它就得停下来下载执行完才能继续解析 HTML，
   弱网下白白多一整个串行 RTT。补上后生产产物不再有阻塞脚本。

排查过程中确认 crypto-js / sign.js 无法移出首屏：sign.js 是全局 XHR/fetch
拦截器，给 /api/v2.0/* 加 HMAC 签名，必须在首个请求发出前装好；
crypto-js 被它依赖。故本次不动。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->