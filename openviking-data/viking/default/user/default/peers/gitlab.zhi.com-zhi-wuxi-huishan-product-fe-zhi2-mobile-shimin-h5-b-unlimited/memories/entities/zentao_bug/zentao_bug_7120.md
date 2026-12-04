# 禅道缺陷 7120 退出停留我的页
ZenTao bug 7120（苏州住房手持端，【我的】页退出登录行为）2026-12-01 曾按双分支真机验证并附图修复，2026-12-03 再次激活，2026-12-04 先后以「退出停留我的页」和「点击登录按钮重做」两次变更诉求再激活，当前处于「点击登录按钮重做」P0 交接中（代码已落盘、未验证未提交）；2026-12-03 代码修复见 shimin_h5_b 仓库实体。

## 问题与修复
- 链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7120`；部署项目 key「物业手持B端」；环境仅 local:8180/test:8182，手持端 test 8182、门户 prod 8094，复现端口 portal 8092→手持端 8182；期望（图 25074）回门户登录页，实际（图 25073）落手持端自身登录页。
- 两分支：ticket 来源经门户 `window.open` 进手持端后退出须整页回跳门户 `http://localhost:8092/`，实测落 `http://localhost:8092/#/UnifiedLogin`；直接本地登录退出 reLaunch 本地登录页 `http://localhost:8182/#/`。
- 复现链：门户 `home/index.vue:284` 的 `gotoApp` 用 `window.open(url,'_blank')`，只带 ticket/appId/timestamp/nonce，无 `noreferrer`、无回跳参数，`redirectUrl` 来自后端 `/portal/sso/jump`；手持端只能读 `document.referrer`。
- 代码：`src/utils/ticketAuth.js:67-122` 固定 key `portal-return-url`；`savePortalReturnUrl()`（:74-90）仅在跨源 http(s) referrer 时写 `${from.origin}${from.pathname}`，空、同源或非 http(s) 跳过；`redirectAfterLogout()`（:114-122）有 key 整页回门户、无 key 回本地；`profile/index.vue:279-282` catch 分支也调用，`login/index.vue:256-273` 换票成功后调用。
- 仓库无 `Referrer-Policy` 配置，浏览器默认 `strict-origin-when-cross-origin`；`src/env/mp.js` 混用 http `H5_BASE` 与 https `trial:19002`/`release:28443`，token 响应体无回跳地址，`src/api/index.js:115` 全局换票未在登录页前消费 ticket，无其它清 storage 代码；2026-12-01 09:58 dist 重建含 `portal/token`/`portal-return-url`（`security.afc92401.js`）仍失效，禅道步骤锚点用 `rel="noreferrer noopener"`。
- 2026-12-03 deeper root cause: `savePortalReturnUrl()` is called only after successful ticket exchange (`login/index.vue:268`), so exchange failures or response-shape mismatches leave no portal URL and logout falls back to local login; the login flash comes from `pages.json` booting directly to `pages/login/index` with async ticket exchange in `onMounted`.
- 2026-12-03 verification: portal 8092 to shimin 8182 ticket entry showed no login flash and wrote `portal-return-url` (`key:"http://localhost:8092/"`, `loginCard:false`); second verification of logout returning to portal remains outstanding.
- 2026-12-03 P0 handoff at cost >1.00M: chain_id=门户退出回跳与免登闪现, hop1/10, next hop 11:05:19, 9-section doc `D:/plan/物业手持B端/HANDOFF-CHAIN-门户退出回跳与免登闪现-hop1-20261203-110800.md`.

## 验证与回写
- 2026-11-30 17:33 首次 resolved/fixed，commit `ea6c0be fix(bug7120)` 已推送（ahead=0/behind=0，eslint/build exit 0），改动 `src/utils/ticketAuth.js`、`src/pages/login/index.vue`、`src/store/user.js`、`src/pages/profile/index.vue`，独立仓库非子模块；双分支图 fileID B=25087/A=25088。
- 2026-12-01 09:53:28 tiany 重新激活 active，清空 fixed 结论、toTask=3013 归零，无激活原因/新步骤/截图；用户确认仍复现并要求真修；DBX comment 102499 称上次仅用本地 8182 同源合成页和手动注入 key 验证，未测真实跨域 referrer。
- 真机 8092→8182 坐实 `document.referrer="http://localhost:8092/"`（也测过 8090）合法跨域、`savePortalReturnUrl` 能提取门户地址；token 请求 `GET ../portal/token?ticket=TESTTICKET` 返回 400→`lsKeys=[]`/key=null；真 ticket 拿不到且 mock 不跨 `window.open`、XHR pattern 未命中，故采用与生产同逻辑 eval 复刻写 key，验证的是 referrer→key→退出回跳而非完整换票自动写入。
- 2026-12-01 分支B 直接登录退出回 `http://localhost:8182/#/`，图 `z7120-branchB-logout-20261201-112518.png`；分支A 合法登录态（验证码 `7*2=?`=14）写 key `http://localhost:8092/` 后退出回 `http://localhost:8092/#/UnifiedLogin`，图 `z7120-branchA-logout-20261201-114425.png`；两图 present+内嵌，用户确认通过，并确认门户地址非写死、值动态取自 referrer，仅 key 名固定。
- 2026-12-01 禅道回写：经 `zentao_upload.py` 上传、`zentao-resolve.mjs` 生成序列，openedBy=lichandan/product=36/project=141/execution=142；status=resolved/resolution=fixed/resolvedBy=tiany/assignedTo=lichandan；zt_action 102883 含验证 comment 与图，fileID 25172/25173 挂 bug 7120，事务 committed。

## 收尾与环境
- chain_id=`禅道7120退出登录返回门户`，不设 maxHops、不标最后一跳，目标达成后终止；最终 hop 未改生产代码，仅写 TEMP 临时 comment 载荷，build-gate 告警为误报；`ea6c0be` 本地与 `origin/main-suzhufang` 同步。
- TEMP 与 `D:\tmp` 下 28 项 `z7120-*` 删除复核残留 0；`job_list` 无后台任务，链路无下一跳；截图先入会话并上传禅道后才清理。
- 测试账号 `601117997`，密码 owner-bound；验证码 `solve-captcha.mjs` 静默退出时用 6x 放大 `read_image` 判读，验证码单次有效需现刷现读现填。
- 从手持端 tab 再 `window.open` 会因 referrer 同源被 `savePortalReturnUrl` 拒绝，必须从门户 t1 打开；登录页 t4 合法登录态可由登录接口签发，本次 mock token 为 `mock-token-z7120`；11-30 清理残留 `bun.lock` 属 hop1 遗留非任务产物。

## 2026-12-04 再激活之一：退出停留我的页（新诉求）
- 用户 2026-12-04 提出新诉求，禅道 7120 于 2026-12-04 16:27 以相同内容再次激活：点退出后停留在【我的】当前页、姓名旁状态更新为「未登录」、点击「未登录」发起重新登录跳门户登录页；此诉求**替代**此前「退出即跳门户」流程，用户已确认该解释。关联截图 fileID 25629。
- 计划经 plan_review PASS（86/100，0 P0），用户确认实施；改动 `src/pages/profile/index.vue:19/149/191/275/279/284-287/397` 与 `src/store/user.js:232`：退出不再跳走、停留页内显示可点击「未登录」；新增 `isLoggedOut` 状态并在 `loadProfile`（页面重新显示且有有效 token 时）重置；新增 `.user-name` 旁「未登录」CSS 样式。
- 改后 `npm run build` exit 0（基线构建曾因 watchdog 脚本路径不对未跑成）；实机 test 8182 验证 ①退出停留 + ②显示「未登录」已通过（URL 仍 `#/pages/profile/index`，a11y 快照显示姓名「李翠萍」旁出现「未登录」）。
- 未完成（已写入交接文档第 4 节）：③点击「未登录」跳转验证（直接登录分支回本地登录页 / 注入 portal key 验证门户分支）；出截图入会话 → 用户确认 → 提交推送 + 禅道回写附图 → 清理过程产物。（此待办已被下述「点击登录按钮重做」取代）
- 2026-12-04 P0 成本硬交接：chain_id=禅道7120退出停留我的页，hop1/10，交接文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-禅道7120退出停留我的页-hop1-20261204-1658.md`，下一跳 session-bccbef86… 已排定 16:59:15；local 后端 127.0.0.1:8080 疑似未启动（本地登录失败），test 8182→测试后端可用，验证码为算术题、首次失败后重试成功，dirty 文件为过程垃圾产物非代码改动。

## 2026-12-04 再激活之二：点击登录按钮重做（当前，P0 交接中）
- 用户反馈部署后仍停留页面、退出登录按钮仍在，再点回到手持端登录页；明确不能用完整 returnUrl，只能用 `http://unlimited.b.h5.admin.mobile.v2.fangdichan.shiqu.suzhou.dev.zhi.com/` + 登录页路由，因 sessionStorage 登录态清不掉，最好直接重定向登录页
- 用户答两问确认：①目标仍是门户登录页（保持原诉求），但用整页重定向 `window.location.href` 而非 `uni.reLaunch`；②UI 去掉姓名旁「未登录」字样，把退出登录按钮改成「点击登录」按钮
- 技术事实：token 存 `uni.setStorageSync`（H5 即 localStorage），sessionStorage 存 app/history/owner/vote 等 pinia 持久化态；P0 审核打回点：同源 `window.location.href` 重载不清 sessionStorage、旧登录态会恢复，须先清 pinia 持久化键并加验证断言
- 计划经 plan_review PASS（v2，sha e12b7d19，88/100、0 P0），用户确认实施 + 提交推送
- 代码 5 处改动已落盘（未验证未提交）：`src/pages/profile/index.vue` 4 处（删「未登录」/恢复 v-if、按钮改点击登录、handleRelogin 不再置 false 直接跳转、删 `.login-status` 样式）+ `src/utils/ticketAuth.js` 1 处（`redirectAfterLogout()` 跳转前清 sessionStorage 的 app/history/owner/vote，无 portalUrl 分支改整页重定向）
- 2026-12-04 P0 成本硬交接：chain_id=禅道7120点击登录按钮重做，hop=1/10（maxHops=10），9 节文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-禅道7120点击登录按钮重做-hop1-20261204-172759.md`（第 4 节列 5 项未完成），下一跳 `schedule-094d7aab-499e-4f31-9c0f-4d358d5486e2` new_once 17:28:35
- 未完成 5 项：lint/build、实机验证、提交推送、禅道回写附图、产物清零；其中禅道回写按此前约定留待部署测试通过后另定

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7120",
  "source_extraction_id": "f53146b68e6f43b0a6cbd0de4c19f54f",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 16,
  "memory_type": "entities"
}
-->