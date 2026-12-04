# 禅道缺陷 7216 防台防汛填报回跳项目tab
禅道 bug 7216 要求防台防汛跳转 H5 的入口携带 returnUrl，使填报完成后回跳手持端当前项目 tab 而非 H5 列表页；2026-12-03 完成双端代码修复与构建验证，实机验证、提交推送与禅道回写待下一跳。

## 问题与根因
- 链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7216`；门户工作台防台防汛「汛前检查/汛中巡检/汛后检查」跳到独立检查 H5，提交后跳错工作台。
- 手持端（`unlimited.b.h5.shimin`，本仓 `zhi2-mobile-shimin-h5-b-unlimited`）两处入口 `src/pages/workbench/index.vue:237` 与 `src/pages/home/index.vue:446` 的 `openH5()` 均拼 `from=handheld&token` 但未带 `returnUrl`。
- C端（`unlimited.c.h5.query`，`zhi2-mobile-query-h5-c`）`src/pages/inspection/index.vue:377` 的 `closeAfterSubmit()` 提交后仅 `navigateBack` 或 `redirectTo('/pages/workbench/index')`，全 src grep 未读 `returnUrl`（0 处）。
- 仅入口加 `returnUrl` 不生效，必须双端都改；与禅道 7120 的 returnUrl+可信域名白名单机制相关但为不同缺陷。

## 决策与计划
- 用户确认：本仓与 C端都改，回跳目标为手持端工作台 tab。
- 计划审核 PASS 84/100、0 P0；采纳 P1：白名单用 `new URL` 解析并限定手持端工作台路径、e2e 覆盖两处入口、环境受阻须用户明确豁免才可提交。
- C端已有 `peekUrlParam` helper（可读 hash query）可复用。

## 改动与验证
- 手持端 `src/pages/workbench/index.vue:237`、`src/pages/home/index.vue:446`：`openH5` 增加 `returnUrl`（工作台 tab 地址，encodeURIComponent）。
- C端 `src/utils/request.ts:147` 导出 `peekUrlReturnUrl()`（`new URL` 解析 + http(s) + 域名白名单防开放重定向）；`src/pages/inspection/index.vue:376` 提交后据此整页回跳。
- C端 `stripUrlParam` 仅移除 token/ticket，保留 `returnUrl`，参数可存活。
- 两仓基线及改后 `npm run build` 均 exit 0，`node --check` OK；4 处改动已落盘核对。

## 交接
- 2026-12-03 P0 硬交接：agent-browser 实机验证两处入口 + 带时间戳截图 + 会话内嵌 + 用户确认；确认后提交推送两仓 + 回写禅道7216（附图）+ 过程产物清零。
- 交接文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-bug7216-returnUrl-hop1-20261203-1718.md`；下一跳 17:19:06、target=new_once、会话列表首位已核实；chain_id=`bug7216-returnUrl`，hop=1/10。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7216",
  "source_extraction_id": "6112d2340e64431087f4cdca158df19e",
  "version": 1,
  "memory_type": "entities"
}
-->