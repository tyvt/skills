# wx全局覆盖修复
uni-app 主包向 `window.wx` 写入空对象会覆盖 JSSDK，导致 `wx.miniProgram` 失效；可用 `restoreWeixinWx` 守卫与兜底恢复修复。

## 问题根因
- uni-app 启动或主包会向 `window.wx` 写入 `{}`，覆盖 jweixin / 苏服办 JSSDK 注入的真实 `wx`，导致 `wx.miniProgram.navigateTo` 丢失。
- 微信 web-view 内 H5 因此出现 `wx.miniProgram.navigateTo` 不存在、`wx` 被写成 `{}`；相关报错涉及人脸识别流程，后续 PDF 下载也依赖 `downloadFile` 桥接。
- `wx.miniProgram` 只在微信小程序 web-view 内有效；普通浏览器或苏服办 APP 原生容器无此 API，属环境限制。

## 修复方案
- `index.html` 在苏服办 JSSDK 之后、应用主包之前安装内联守卫：监听 `window.jWeixin`，用 `Object.defineProperty` 拦截对 `window.wx` 的空对象写入并保留真实 JSSDK，轮询等待 jweixin 异步加载。
- `src/utils/restoreWeixinWx.js` 提供 `installWeixinWxGuard` + `restoreWeixinWx`；`src/main.ts` 或 `src/main.js` 在应用启动最先装守卫并调用 `restoreWeixinWx()` 兜底。
- 2026-12-02 昆山市民 C 端按惠山项目做法复用该方案：`src/utils/wxJssdk.js` 在点下载前再次 `restoreWeixinWx()`。

## 验证与来源
- 验证方式：重新部署 `dist` 后，在微信 web-view / vConsole 进入合同页等几秒执行 `typeof wx.miniProgram.navigateTo`，应为 `function`；若为 `{}` 或 `undefined`，回传 `wx`、`wx.miniProgram`、`typeof wx?.miniProgram?.navigateTo`。
- 核查时间 `2026-11-27T21:53:22+08:00` 与 `2026-11-27T10:18:33+08:00`，结论 valid：惠山二期 H5 与无锡市区项目含 `restoreWeixinWx.js` 与 `main.ts` 二次恢复，属实；会话 718e1271 中用户曾怀疑框架覆盖 `wx`，最终采用 `index.html` 守卫 + `restoreWeixinWx.js` 两层防护。
- 验证证据：`extracted source=cursor project=无锡市区小程序嵌入H5`；所属项目无锡市区小程序嵌入H5；来源会话 `718e1271-a4de-433f-9316-5f9d2f58fafe`。

## 涉及文件与代码基线
- 无锡市区相关文件：`index.html`、`src/utils/restoreWeixinWx.js`、`src/main.ts`；另一记录给出路径 `zhi2-mobile-admin-h5-c-unlimited/index.html`、`src/utils/restoreWeixinWx.js`、`src/main.ts`。
- 昆山市民 C 端相关文件：`index.html`、`src/utils/restoreWeixinWx.js`、`src/main.js`、`src/utils/wxJssdk.js`。
- 代码基线：一条记录为 `none`，另一条为 `6c9a164`；2026-12-02 昆山市民 C 端根因修复为提交 `49f5a36`、tag `202612020841`。


<!-- MEMORY_FIELDS
{
  "category": "无锡市区小程序嵌入H5技术",
  "name": "wx_override_guard_fix",
  "source_extraction_id": "b1aa989a84394db082085a88a770881d",
  "version": 2,
  "memory_type": "entities"
}
-->