# zhi2-web-admin 门户项目
无锡/苏州住房门户 H5 项目，本地路径为 `d:/repository/门户/zhi2-web-admin`，曾被视为手持端免登与退出回跳链路的上游，但 2026-12-03 确认不是本次 `unlimited.b` 门户 H5 部署。

## 物业掌通跳转
- “物业掌通”入口在 `home/index.vue:270-292` 的 `gotoApp`，用 `window.open(url.toString(), '_blank')` 打开手持端。
- URL 带 `ticket`/`appId`/`timestamp`/`nonce`，但不带门户回跳地址参数。
- 该 `window.open` 未显式设置 `noreferrer`；跨域默认 referrer policy 只传 origin，目标为 uni-app H5 时 history 路由二次导航会污染 referrer。

## 登录与回跳相关
- `UnifiedLogin.vue:536` 对其他 http(s) 外链用 `window.open(path, '_blank', 'noopener,noreferrer')`，非“物业掌通”入口。
- 2026-12-03 定位：因跳转无回跳参数，手持端只能靠 `document.referrer` 猜门户地址并在真实链路失效。
- 修复方向为门户显式传 `returnUrl` + 手持端白名单校验；用户此前授权双端改动，2026-12-03 最新确认此次在门户H5修复、旧提交暂不动。

## 处置状态
- 交接文档记录的改动位于 `src/views/home/index.vue:284`，commit `7f89f9575`，对应 `g.h5.admin.web...zhi.com` 部署。
- 该部署与用户给出的 `unlimited.b.h5.admin.mobile.v2...dev.zhishusz.com` 不是同一个部署；2026-12-03 确认此次在门户H5修复，旧提交暂不动。
- 真正跳转起点后确认在 `D:/repository/门户H5`，另记为门户H5实体。

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi2_web_admin",
  "source_extraction_id": "47dc0407e5434d61a85b7340d2da520a",
  "version": 2,
  "memory_type": "entities"
}
-->