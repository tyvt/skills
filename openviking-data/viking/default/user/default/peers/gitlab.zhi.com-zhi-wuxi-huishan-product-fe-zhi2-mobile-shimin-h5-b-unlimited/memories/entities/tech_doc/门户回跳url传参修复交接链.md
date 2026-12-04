# 门户回跳URL传参修复交接链
记录 chain_id=门户回跳URL传参修复 截至 2026-12-03 第14跳交接后的目标、已完成修复、上线轮询与待办。

## 目标与已完成
- 原始目标：门户 H5 跳转手持端时带上 `returnUrl`，手持端 `localStorage['portal-return-url']` 非 null，退出整页回跳门户 dev，免登不闪登录页。
- 已完成且不重跑：门户 H5 `systems/index.vue:66-73` 修复已 commit+push `d28de6c`；手持端 `ticketAuth.js:67-140` 与 `login/index.vue:261` 修复已 commit+push `3edd58c`；plan 已 approved。
- 旧提交 `7f89f9575`（zhi2-web-admin）用户明示暂不动；交接文档与上下文无冲突，以文档为准。

## 上线轮询与现场
- 2026-12-03 13:35 轮询：手持端 test `build-commit=0de6b75`，期望 `3edd58c`；门户 dev 入口 bundle 仍 `index-BDYgmR6_.js`，无 `returnUrl`。
- 窄检查确认入口 bundle 名未变，两仓均未上线，与 hop13 结论一致；真实链路验证无法进入。
- 本跳未重跑已完成项，未改代码，未跑构建。

## 交接与待办
- hop14 交接载荷已落盘：`D:/plan/物业手持B端/HANDOFF-CHAIN-门户回跳URL传参修复-hop14-20261203-1336.md`（9 节，未完成 4 项，验证状态=未执行+失败原因，禁止重做清单齐备）。
- hop15 已排程 `2026-12-03 13:36:58`，`target=new`，active 列表首位；触发时新会话创建并置顶，会话列表 UI 排序本会话工具无法直接核验。
- prompt 仅含文档路径、第9节、chain 元信息与目标，无 maxHops、末跳字样；未完成项非空，按要求不设末跳、禁带 maxHops。
- 待办：①P0 等两仓测试服重建后用 agent-browser 验证真实链路并交两张时间戳截图；②P0 用户确认，不过则 revert；③P0 清理 `$env:TEMP` 产物并复核 git status；④P1 直接本地登录退出回归。
- 当前会话无后台 job 残留、无项目内过程产物；待两仓测试服重建后由 hop15 执行真实链路验证与收尾。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "tech_doc",
  "name": "门户回跳URL传参修复交接链",
  "source_extraction_id": "0ee21be663064973ac6c8cee033fb795",
  "version": 1,
  "memory_type": "entities"
}
-->