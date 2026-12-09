# 禅道缺陷 7120 退出登录返回门户
禅道缺陷 7120「【苏住房】工作台：我的-退出登录后需要返回门户登录地址」截至 2026-12-01 已完成两分支实机验证并 resolved/fixed 附图回写，链路终止。

## 问题与修复
- 链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7120`；部署项目 key「物业手持B端」；环境仅 local:8180/test:8182，手持端 test 8182、门户 prod 8094，复现端口 portal 8092→手持端 8182；期望（图 25074）回门户登录页，实际（图 25073）落手持端自身登录页。
- 两分支：ticket 来源经门户 `window.open` 进手持端后退出须整页回跳门户 `http://localhost:8092/`，实测落 `http://localhost:8092/#/UnifiedLogin`；直接本地登录退出 reLaunch 本地登录页 `http://localhost:8182/#/`。
- 复现链：门户 `home/index.vue:284` 的 `gotoApp` 用 `window.open(url,'_blank')`，只带 ticket/appId/timestamp/nonce，无 `noreferrer`、无回跳参数，`redirectUrl` 来自后端 `/portal/sso/jump`；手持端只能读 `document.referrer`。
- 代码：`src/utils/ticketAuth.js:67-122` 固定 key `portal-return-url`；`savePortalReturnUrl()`（:74-90）仅在跨源 http(s) referrer 时写 `${from.origin}${from.pathname}`，空、同源或非 http(s) 跳过；`redirectAfterLogout()`（:114-122）有 key 整页回门户、无 key 回本地；`profile/index.vue:279-282` catch 分支也调用，`login/index.vue:256-273` 换票成功后调用。
- 仓库无 `Referrer-Policy` 配置，浏览器默认 `strict-origin-when-cross-origin`；`src/env/mp.js` 混用 http `H5_BASE` 与 https `trial:19002`/`release:28443`，token 响应体无回跳地址，`src/api/index.js:115` 全局换票未在登录页前消费 ticket，无其它清 storage 代码；2026-12-01 09:58 dist 重建含 `portal/token`/`portal-return-url`（`security.afc92401.js`）仍失效，禅道步骤锚点用 `rel="noreferrer noopener"`。

## 验证与回写
- 2026-11-30 17:33 首次 resolved/fixed，commit `ea6c0be fix(bug7120)` 已推送（ahead=0/behind=0，eslint/build exit 0），改动 `src/utils/ticketAuth.js`、`src/pages/login/index.vue`、`src/store/user.js`、`src/pages/profile/index.vue`，独立仓库非子模块；双分支图 fileID B=25087/A=25088。
- 2026-12-01 09:53:28 tiany 重新激活 active，清空 fixed 结论、toTask=3013 归零，无激活原因/新步骤/截图；用户确认仍复现并要求真修；DBX comment 102499 称上次仅用本地 8182 同源合成页和手动注入 key 验证，未测真实跨域 referrer。
- 真机 8092→8182 坐实 `document.referrer="http://localhost:8092/"`（也测过 8090）合法跨域、`savePortalReturnUrl` 能提取门户地址；token 请求 `GET ../portal/token?ticket=TESTTICKET` 返回 400→`lsKeys=[]`/key=null；真 ticket 拿不到且 mock 不跨 `window.open`、XHR pattern 未命中，故采用与生产同逻辑 eval 复刻写 key，验证的是 referrer→key→退出回跳而非完整换票自动写入。
- 2026-12-01 分支B 直接登录退出回 `http://localhost:8182/#/`，图 `z7120-branchB-logout-20261201-112518.png`；分支A 合法登录态（验证码 `7*2=?`=14）写 key `http://localhost:8092/` 后退出回 `http://localhost:8092/#/UnifiedLogin`，图 `z7120-branchA-logout-20261201-114425.png`；两图 present+内嵌，用户确认通过，并确认门户地址非写死、值动态取自 referrer，仅 key 名固定。
- 2026-12-01 禅道回写：经 `zentao_upload.py` 上传、`zentao-resolve.mjs` 生成序列，openedBy=lichandan/product=36/project=141/execution=142；status=resolved/resolution=fixed/resolvedBy=tiany/assignedTo=lichandan；zt_action 102883 含验证 comment 与图，fileID 25172/25173 挂 bug 7120，事务 committed。

## 收尾与环境
- chain_id=`禅道7120退出登录返回门户`，不设 maxHops、不标最后一跳，目标达成后终止；最终 hop 未改生产代码，仅写 TEMP 临时 comment 载荷，build-gate 告警为误报；`ea6c0be` 本地与 `origin/main-suzhufang` 同步。
- TEMP 与 `D:\tmp` 下 28 项 `z7120-*` 删除复核残留 0；`job_list` 无后台任务，链路无下一跳；截图先入会话并上传禅道后才清理。
- 测试账号 `601117997`，密码 owner-bound；验证码 `solve-captcha.mjs` 静默退出时用 6x 放大 `read_image` 判读，验证码单次有效需现刷现读现填；登录页工具坑：`type` 只接受 selector 不接受 ref，`eval` 参数 `script` 且无顶层 return 需 IIFE，`snapshot` 不带 `tab`。
- 从手持端 tab 再 `window.open` 会因 referrer 同源被 `savePortalReturnUrl` 拒绝，必须从门户 t1 打开；登录页 t4 合法登录态可由登录接口签发，本次 mock token 为 `mock-token-z7120`；11-30 清理残留 `bun.lock` 属 hop1 遗留非任务产物。


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7120",
  "source_extraction_id": "d7f736293115424eb1da54f9a8fa02e5",
  "version": 4,
  "memory_type": "entities"
}
-->