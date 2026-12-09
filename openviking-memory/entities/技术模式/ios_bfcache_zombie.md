# iOS WKWebView bfcache 僵尸态导致跳转与 SDK 失效
苏服办容器内 iOS WKWebView 从 bfcache 恢复或从第三方页返回时，原生 JS 桥被拆除但 lightAppJssdk 对象残留形成「僵尸态」，导致外链跳转静默失败或 SDK 加载超时。

## 触发条件与现象
- 受影响用户为 iOS 27.2；仅走过人脸识别/第三方页返回、触发 bfcache 恢复态的小部分 iOS 用户中招，Android 与普通 iOS 直接跳转正常。
- 现象：tokenRes/urlRes 均 code 200、token 有值、URL 完整（https + `wxzj.wxwgzx.com` 命中白名单）、console 无报错，但页面停在原地、弹窗常驻、跳转静默失败。
- 已排除：token/传参（与基线逐字一致）、URL 有效性（白名单/协议拦截）、JS 报错。
- 两个 API 都失效：`navigation.show` 在僵尸态下挂起不回调 → 超时 false；`location.replace` 在恢复态 WKWebView 里导航静默不生效；病根在页面状态而非跳转方式。

## 代码证据
- `sfbFaceAuth.js:207-209` 注释记载：iOS WKWebView 从 bfcache 恢复（pageshow.persisted=true）或从第三方页返回时，`lightAppJssdk` 可能残留但原生 JS 桥已拆除（僵尸态）。
- `face.vue:218-229` 有 `handleBfcachePageShow` 监听与 `tryRecoverByReload` 恢复逻辑。
- 2026-11-04 已确认同类故障：苏服办 App 内 iPhone 第一户人脸通过、第二户报 SDK 加载超时，根因为 bfcache 僵尸态，方案为整页 reload 重建 SDK（sessionStorage 60s 闸门）。

## 定位与修复方向
- 业主决策链路：登录 → 确认弹窗 → 灵犀选屋（人脸页）→ 拉投票 url → 跳转；从人脸页/第三方页返回时极易进入 bfcache 恢复态。
- 低成本验证：出问题前若做过人脸识别/从表决页返回，跳转前手动刷新页面再点业主决策即正常 → 确诊。
- 修复方向：复用 11-04 已有 `tryRecoverByReload`，在业主决策跳转前检测 bfcache 恢复态并整页 reload 重建 SDK，而非在 `location.replace`/`navigation.show` 间切换。
- 2026-12-01 状态：代码未改动（HEAD 仍为 `606626e`），作废计划已删；等用户确认方向后再动手。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "ios_bfcache_zombie",
  "source_extraction_id": "a8a521a51a874e59ba5a1c146324c8e9",
  "version": 1,
  "memory_type": "entities"
}
-->