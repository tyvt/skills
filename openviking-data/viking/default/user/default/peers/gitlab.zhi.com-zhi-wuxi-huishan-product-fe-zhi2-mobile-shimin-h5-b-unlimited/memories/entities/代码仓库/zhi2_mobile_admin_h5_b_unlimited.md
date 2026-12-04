# 门户H5（zhi2-mobile-admin-h5-b-unlimited）
这是苏州住房/物业 B 端 unlimited 门户 H5 仓库，本地路径为 `D:\repository\门户H5`，远端为 `zhi2-mobile-admin-h5-b-unlimited`，2026-12-03 确认为“物业掌通”跳转的真正起点。

## 仓库属性
- 当前分支为 `main`；2026-12-03 最新提交为 `2b10f70 (bug7124)`，与 `returnUrl` 无关。
- `git status --short` 仅有预存未跟踪 `.plan/`、`.task-state/`、`.tmp-bug6714/`、`_review.json`，无 `returnUrl` 改动。
- 用户给出的部署地址为 `unlimited.b.h5.admin.mobile.v2...dev.zhishusz.com`，与 `zhi2-web-admin` 的 `g.h5.admin.web...zhi.com` 不同。

## 跳转链路
- `src/pages/systems/index.vue:66-73` 的 `openRedirect()` 从门户 H5 点击子系统（物业掌通）后执行 `window.location.href = url`。
- `url` 来自 `src/utils/portalAuth.ts:139-145` 的 `jumpToPortalApp()` 调后端 `/sso/jump` 返回的 `redirectUrl`。
- 2026-12-03 确认前端此前没有在该地址上拼 `returnUrl`，全 `src` grep `returnUrl|searchParams` 为 0。

## 修复与提交
- 2026-12-03 用户确认在门户H5实现、旧提交暂不动、提交并推送；助手按计划审核与基线构建后实施。
- 改动在 `openRedirect()` 中用 `new URL(url)` 后 `searchParams.set('returnUrl', location.origin + location.pathname + location.search)` 再赋值，URL 解析失败时回退原链接直跳。
- `typecheck` 与 `build` 均 exit 0；commit `d28de6c` 已推送到 `main`（`2b10f70..d28de6c`）。
- 旧 `zhi2-web-admin` 提交 `7f89f9575` 暂不动，因属于另一部署。

## 部署验证
- 2026-12-03 门户 dev 首页 bundle `/assets/index-BDYgmR6_.js` 无 `returnUrl`，说明测试服未重建上线 `d28de6c`。
- 手持端 test 仍为 `build-commit=0de6b75`，两仓测试服均需外部 webhook 触发重建。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "代码仓库",
  "name": "zhi2_mobile_admin_h5_b_unlimited",
  "source_extraction_id": "47dc0407e5434d61a85b7340d2da520a",
  "version": 1,
  "memory_type": "entities"
}
-->