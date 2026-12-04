# 小程序 H5 附件下载修复
鹿路通微信小程序内嵌 H5（zhi-suzhou-kunshan-wuguan-fe-zhi1-mobile-shimin-h5-zhishu-c）的附件下载在手机端失败、PC 端正常，经多轮修复定位为小程序环境误判导致走错下载分支。

## 问题与根因
- 访问入口 `https://kwt.ksjzaq.com/#/`；手机点击下载无反应（Android 空白标签页、iOS 跳转被拦截），PC 端小程序正常。
- 根因：`isInMiniProgram()` 曾依赖 `window.wx.miniProgram.getEnv` 异步回调，手机端不回调/注入晚导致误判为 false，落入 `downloadFileViaBrowser` 的 blob `<a download>` 分支；后续发现 `getEnv` 返回 `miniprogram:false` 时也会误判。
- 移动端微信 web-view 内 blob + `<a download>` 经常只拉数据不落盘，会出现「有请求、没下载」。
- 文件端点需 Bearer token，普通 `window.open(url)` 会 401，不能直接打开。

## 修复过程
- 2026-11-11 提交 `0d3ceba`（tag `202611111650`）：`src/utils/wxJssdk.js` 桥接下载改绝对地址（`window.location.origin` + path，因 `resolveServerAssetUrl` 在 H5 返回相对路径）；`src/utils/index.js` 非小程序 PDF 改走应用内 `filePreview` 鉴权预览页。该版把下载降级为预览，未满足直接下载诉求。
- 2026-12-01 提交 `d275817`（tag `202612011650`）：`isInMiniProgram()` 增加同步 UA 兜底（小程序 UA 含 `miniProgram`）并给 `getEnv` 加 1 秒超时；`download:true` 去掉预览降级、统一走下载。
- 2026-12-01 第三轮提交 `c4b9ffa`（tag `202612011737`，仅改 `src/utils/index.js`）：两处 catch 原把真实错误吞成固定文案「文件下载失败」导致无法定位；改为透传真实错误，浏览器路径显示 `文件下载失败(HTTP <状态码>)`，小程序桥接路径显示 `文件下载失败(<小程序 errMsg>)`。此版为诊断代码，尚未真正修复下载逻辑。
- 2026-12-01 提交 `6cac146`（tag `202612011813`，已 push）：`src/utils/wxJssdk.js` 中 `isInMiniProgram()` 等待 `wx.miniProgram.navigateTo` 就绪（最多约 2s 轮询），否则回退浏览器下载；`downloadFileViaMiniProgram()` 增加「桥接未就绪」防御，避免 `navigateTo` 崩溃。
- 2026-12-01 第四轮提交 `3966639`（tag `202612011827`）：`src/utils/wxJssdk.js` 中 `navigateTo` 存在即视为小程序，去掉对 `getEnv false` 的信任，桥接等待延长到约 5s；`src/utils/index.js` 中 UA 含 `miniprogram` 时禁止再走 blob 下载，桥接传相对路径（`toBridgeFileUrl`）。

## 验证与状态
- 多轮修复均 `npm run build` 通过（exit 0；warnings 为预存在）。
- 小程序真机桥接行为无法在普通浏览器自动化复现，需真机确认。
- 2026-12-01 用户反馈 `https://kwt.ksjzaq.com/#/` 点击仍不能下载，触发第二轮修复。
- 2026-12-01 确认线上 bundle 为 `index.a1e82a08.2026-12-01_17-17.js`（17:17 构建，晚于 16:50 提交）且含修复逻辑（`miniprogram`、`downloadFile&data`、`getEnv`），「文件下载失败」是新代码真实行为而非旧部署；所有设备均弹 H5 `msgError` toast，桥接 navigateTo 失败与浏览器 fetch 失败都会走此处。
- 2026-12-01 用户反馈 tag `202612011813` 部署后电脑端可下载，手机上有接口调用但实际未下载；vConsole 显示 fetch 200、Body 为 Blob，确认手机端误走 `downloadFileViaBrowser`。
- 当前状态（2026-12-01）：用户部署 tag `202612011852`（commit `cb0c352`）后确认入口确为鹿路通微信小程序、已等待仍不能下载，质疑反复修改未一次修好；最新判断为手机 30s 仍无 `navigateTo` 更可能是注入/占位或初始化顺序问题，不应继续加长等待（该版已改为监听 WeixinJSBridgeReady + getEnv 后轮询最长 30s、支持父帧 wx、下载路径去掉 initWxJssdk）。
- 验证预期：正常应出现 `navigateTo` → `/pages/action/index?action=downloadFile&...` 而非 fetch + Blob，不会静默假下载；仍失败需反馈 toast 括号内文案或 vConsole Network 首条关键请求类型。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "miniprogram_h5_download",
  "source_extraction_id": "2751dc428d784cad8d5da4303082d1e1",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-kunshan-wuguan-fe-zhi1-mobile-shimin-h5-zhishu-c-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->