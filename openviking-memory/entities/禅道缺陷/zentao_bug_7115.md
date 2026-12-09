# 禅道缺陷 7115 多议题表决维护结果修复
惠山二期G zhi2-web-admin（前端子模块 zhi2-web-admin-h5）的禅道缺陷 7115 前端修复；截至 2026-12-01 hop28 已打通自治接口代理、验证码已截盘，实机验证与提交仍待续。

## 问题与根因
- 缺陷：禅道 7115「业主自治-多议题表决-表决完成，维护表决项的表决结果点击确定没有反应」；根因 `MaintainResultDialog.vue:256` 的 `this.$parent.getList` 抛 TypeError，中断成功提示与弹窗关闭；禅道备注“前端没有刷新”与修复一致。
- 目标：按前端验证门实机截图、用户确认后提交推送并回写禅道（附验证图）；不重跑已完成项，文档与上下文冲突时以文档为准。
- 已完成且不重跑：根因定位、计划审批（已审核并经人工确认）、hop1~25 两处代码改动、基线+改动后构建 exit 0；改动后日志 `fixed-build.log`（17:00:24 / `42346ca98` / develop/v2.6.2-huishan；亦记 `zt7115/fixed-build.log`），`fixed-build.log:13-19` 正常收尾（version.json 生成、无编译错误），以读最近构建日志替代重跑。
- 待验证流程：「表决完成记录→维护结果→确认」实机验证→截图内嵌→用户确认→提交推送→禅道回写（附验证图）→清理临时产物；第 4 节未清空前持续接续。
- 截至 2026-12-01 实机验证仍受阻：自治业务接口曾持续 502、无法走到「维护表决结果」按钮，无有效验证证据；回写禅道须附验证图，仍需用户提供可达自治后端网关。

## 接口探查
- 2026-11-30 用户提供公司 dev 网关 `unlimited.g.h5.admin.web.v2.product.huishan.wuxi.dev.zhi.com` 与账号；原“502 则不提交/不回写”分支被新指令覆盖转实机验证；项目 key 为中文 `惠山二期G`，部署面板未登记环境记录。
- 该网关是静态前端站点：`/v2.0/autonomy/*` 返回 SPA index.html（HTTP 200 实为 HTML），自治后端未挂此路由；真实后端为 `/api/v2.0/autonomy/*`，裸请求 401 JSON；带前端签名头仍返回 SPA HTML（`x-proxy-url: http:///v2.0/...`、host 空），无法直接验证。
- 汇竹华府续聘万科物业记录能显示 3 条表决项但基本信息为 `-`、无“维护表决结果”按钮。
- 2026-12-01 用户指出正确接口为 `.../api/v2.0/autonomy/decisionManage/page`；旧探针 `decision/page` 写错（致 hop23~hop27 持续 502/假200）；`decisionManage/page` 裸探返回 `{"code":401,"msg":"令牌不能为空"}`，带假 token 返回 500（真打后端逻辑），旧 `decision/page` 仍 502。
- dbx 有「惠山dev-自治模块(Dameng)」连接（达梦库，模式 `ZHISHU_AUTONOMY`、表 `T_DECISION_MANAGE`；`DECISION_STATE=4`=表决完成，`RESULT` 为 NULL=待维护）。

## 代理修复与浏览器环境
- 早期 localhost:9606 自治接口持续 502（`curl http://localhost:9606/v2.0/autonomy/decision/list` → HTTP=000、curl_exit=7，与 hop4~hop22 一致），本地无自治 jar；nginx autonomy 曾临时指向 9606（“e2e联调”残留）后还原、未留配置污染；hop23 曾先对齐新网关、再修正为走通用 `/api/` location，最终恢复原状。
- 502 根因（hop28）：`D:\nginx\conf\sites-enabled\惠山二期G.conf:27-30` 把自治模块单独代理到缺失 jar 的 `localhost:9606`，而通用 `/api/`（31-33 行）已指向可达网关。
- hop28 按用户“本地部署、自治接口代理到可达网关”：备份 conf 到 TEMP，把自治模块代理改到网关，`nginx -t` + reload 通过，自治接口 502 → 真实 JSON；该 conf 是本地联调配置非前端源码，build 门不适用；浏览器改走 localhost:8120（Edge 放行 localhost）。
- Edge 对该 dev 域名整域 `ERR_BLOCKED_BY_CLIENT`（curl 通、example.com 通、localhost 通、仅此域名被拦）；已排除路径、DNS、扩展、企业策略、profile、route 污染、HTTPS 升级，系统无 Chrome 可换引擎；属环境层拦截，无法自行绕过。
- 浏览器经验：`head -c` 截断 agent-browser 输出触发 SIGPIPE 致进程乱/命令卡死；kill“卡住”的 CLI 尾任务会连带杀掉浏览器 daemon 致状态归零，改用 batch 保持 daemon。验证码为 `img.login-code-img` 的 data:image/gif（148x56 算术型），已截图落盘（2892 bytes GIF转PNG）。

## 阻塞约束与交接
- 用户决策：受阻则如实记录，保持不提交/不推送/不回写，不用 mock 伪造验证、不进入验证门；按“502 持续则如实记录”，无修复后截图且用户未确认时依 P0 禁止提交/推送/回写。
- 禅道附件已缓存并分析，勿重下、勿整读大文件、勿全模块 grep；`Temp/zt7115/` 过程产物保留至截图入会话并落禅道后再清理。
- 不设 maxHops、不标记最后一跳；与 session-handoff 默认上限 10 冲突时以交接文档及 AGENTS P0 为准。
- hop28（2026-12-01 00:45-01:48）：成本触顶按 P0 硬交接，落 9 节文档 `D:/plan/惠山二期G/HANDOFF-CHAIN-禅道7115多议题表决维护结果修复-hop28-20261201-0947.md`，排 hop29（09:48:33，target=new）；仍未提交/未推送/未回写。
- 历史交接：hop26 未改项目代码、仅更新 `D:\plan` 交接文档；hop23（2026-11-30 09:37-09:49）探明 dev 网关自治路由坏、9606 无 jar、验证门受阻，未改源码/未重跑构建/未产出截图/无伪造验证，落 9 节文档排 hop24 并清理构建日志与验证码截图；hop18 复核仍 502、无后台任务、不提交/不回写、无 mock、未改源码/未重跑/未产出截图（build-gate 误报仅写 D:/plan 文档），落 `...hop18-20261130-1731.md` 排 hop19（17:31:36，置顶）；hop17 同样 502 无新增事实，落 `...hop17-20261130-1729.md`；hop6 `...hop6-20261130-1713.md`→hop7 `schedule-e2717422`（17:13:37，target=new；hop6 曾排 17:12:10 `schedule-2d5a917c`）；hop5 `...hop5-20261130-1711.md`。

<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7115",
  "source_extraction_id": "1603ee5dc7cf43389af2a27f811c4232",
  "source_extraction_ids": [
    "1f31a0977b2442b78476d052fd127151",
    "416c5b05df6b4a42bb812dfa1d09de31"
  ],
  "version": 6,
  "memory_type": "entities"
}
-->