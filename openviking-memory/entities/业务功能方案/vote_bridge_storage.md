# 业主决策表决中转页桥接
2026-12-02 用户选择并确认门户拉 URL 后写 storage 再 redirect 的方案，用于 SFB H5 进入业主决策表决页。

## 方案与代码
- `openOwnerDecisionVoteH5` 仍先拉接口并 `withVoteParams` → 写 `sessionStorage` → `uni.redirectTo` → 新页 `src/pages/face/ownerDecisionVote.vue`；门户页不再直接 `navigateToExternalUrl`。
- 桥接页打开方式（2026-12-02 调整后）：优先 `resolveWebViewUrl` → `redirectTo` 内嵌 `webView`，失败再 `navigateToExternalUrl` 整页打开，不再在 H5 里只靠 `location.replace` 卡住；此前版本是 `onLoad` 中 H5 `location.replace`、非 H5 走 `webView` + `resolveWebViewUrl`。
- `src/utils/portal.js` 新增 `setPending`/`take`/`clear` 与 `redirectToOwnerDecisionVoteBridge`；新增 `ownerDecisionVote.vue`；`src/pages.json` 注册 `ownerDecisionVote`；`src/hooks/usePortal.js` 改走 bridge。
- `portal.js` + `sfbFaceSession.js`：选房成功后 `markOwnerDecisionLingXiBound()` 持久化，`hasOwnerDecisionLingXiBinding()` 回跳后仍可通过，避免「请先完成灵犀选屋绑定」导致永远进不了表决或反复进桥接页。
- 计划文档 `D:\plan\无锡市区小程序嵌入H5\owner-decision-vote-bridge-storage-20261202.md` 已 approved + 人工确认，方案对齐 BDC。

## 卡住现象与诊断（2026-12-02）
- 用户反馈业主决策卡在「正在跳转业主决策表决…」；截图未出现「未获取到表决链接」toast，说明 sessionStorage 里链接多半有，问题在 `window.location.replace` 在微信/苏服办容器里常未真正外跳，页面一直停在 loading 文案。
- 桥接页有表决链接却未外跳；排查聚焦 `hasOwnerDecisionLingXiBinding`、`runLingXiSelectMyHouse`，以及选房回跳是否同步 `houseBoundViaAuth`/`houseId`、桥接页在非 H5 下如何打开。
- 曾误用 `require`，已改为顶层 `import`（Vite ESM）。

## 验证与待办
- 早前 `npm run build` 与 `node tests/verify-portal-h5-nav.mjs` 通过；苏服办实机 / agent-browser 未执行，因为无部署登记。
- 2026-12-02 本会话未跑 `npm run build`（AGENTS build-gate），提交前建议跑一次；改动在子模块工作区，尚未 commit/push。
- 请用户重新部署含本次改动的包后验证：业主决策 → 人脸 → 选房 → 回门户 → 应进 `webView` 表决 H5，不应长时间停在「正在跳转…」；若仍卡住需补充是纯 H5 浏览器还是微信小程序里的苏服办 H5、是否出现 toast「请先完成灵犀选屋绑定」。
- 用户确认部署验证通过后，再提交并推送父子仓。


<!-- MEMORY_FIELDS
{
  "category": "业务功能方案",
  "name": "vote_bridge_storage",
  "source_extraction_id": "3b708779f00948d584f7417f6f1bce43",
  "version": 2,
  "memory_type": "entities"
}
-->