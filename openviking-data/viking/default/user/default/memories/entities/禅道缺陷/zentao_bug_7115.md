# 禅道缺陷 7115 多议题表决维护结果修复
惠山二期G zhi2-web-admin（前端子模块 zhi2-web-admin-h5）的禅道缺陷 7115 前端修复；截至 2026-11-30 hop23 实机验证仍受阻，已排 hop24。

## 问题与根因
- 缺陷：禅道 7115「业主自治-多议题表决-表决完成，维护表决项的表决结果点击确定没有反应」。
- 根因：`MaintainResultDialog.vue:256` 的 `this.$parent.getList` 抛 TypeError，中断成功提示与弹窗关闭；禅道备注确认“前端没有刷新”，与修复一致。
- 目标：按前端验证门实机截图、用户确认后提交推送并回写禅道（附验证图）；不重跑已完成项，文档与上下文冲突时以文档为准。
- 已完成且不重跑：根因定位、计划审批（已审核并经人工确认）、两处代码改动、基线+改动后构建 exit 0；改动后日志 `fixed-build.log`（17:00:24 / `42346ca98` / develop/v2.6.2-huishan），`fixed-build.log:13-19` 正常收尾（version.json 生成、无编译错误）；以读最近构建日志替代重跑。

## 阻塞与约束
- 后端自治接口 localhost:9606 持续 502：`curl http://localhost:9606/v2.0/autonomy/decision/list` → HTTP=000、curl_exit=7，与 hop4~hop22 一致；本地无自治 jar，无法重启 9606。
- 用户决策：502 持续则如实记录受阻，保持不提交/不推送/不回写禅道，不用 mock 伪造验证、不进入验证门；前端验证门未通过（无修复后截图、用户未确认）时依 P0 禁止提交/推送/回写。
- 禅道附件已缓存并分析，勿重下、勿整读大文件、勿全模块 grep；`Temp/zt7115/` 过程产物保留至截图入会话并落禅道后再清理。
- 不设 maxHops、不标记最后一跳；与 session-handoff 默认上限 10 冲突时以交接文档及 AGENTS P0 为准。

## 验证环境探查（hop23）
- 用户 2026-11-30 提供公司 dev 网关 `unlimited.g.h5.admin.web.v2.product.huishan.wuxi.dev.zhi.com` 与账号，原“502 则不提交/不回写”分支被用户新指令覆盖，转实机验证。
- 该网关是静态前端站点：`/v2.0/autonomy/*` 返回 SPA index.html（HTTP 200 却为 HTML），自治后端未挂此路由；真实后端路径为 `/api/v2.0/autonomy/*`（带 api 前缀），裸请求返回 401 JSON。
- 带前端签名头的自治请求仍被网关返回 SPA HTML（`x-proxy-url: http:///v2.0/...`、host 空），无法用于自治实机验证；汇竹华府续聘万科物业记录能显示 3 条表决项但基本信息为 `-`、无“维护表决结果”按钮。
- nginx 的 autonomy 曾被临时指向挂掉的 localhost:9606（“e2e联调”残留）；本跳先对齐新网关、再修正为走通用 `/api/` location，最终恢复原状，未留配置污染。
- dbx 有「惠山dev-自治模块(Dameng)」连接（达梦库，模式 `ZHISHU_AUTONOMY`、表 `T_DECISION_MANAGE`；`DECISION_STATE=4`=表决完成，`RESULT` 为 NULL=待维护）。

## 交接进度
- hop23（2026-11-30 09:37-09:49，本跳）：用户新指令转实机验证，探明 dev 网关自治路由坏、9606 jar 不存在，验证门仍受阻，保持不提交/不推送/不回写；未改源码/未重跑构建/未产出截图/无伪造验证；落 9 节交接文档、排 hop24 并确认位于会话列表顶部、清理构建日志与验证码截图。
- 交接历史：hop18 复核仍 502、无后台任务、不提交/不回写、无 mock、未改源码/未重跑/未产出截图（build-gate 误报仅写 D:/plan 文档），落 `...hop18-20261130-1731.md` 排 hop19（17:31:36，置顶）；hop17 同样 502、无新增事实，落 `...hop17-20261130-1729.md`；hop6 `...hop6-20261130-1713.md`→hop7 `schedule-e2717422`（17:13:37，target=new；hop6 曾排 17:12:10 `schedule-2d5a917c`）；hop5 `...hop5-20261130-1711.md`。
- 待自治后端可达后走通「表决完成记录→维护结果→确认」实机验证：截图内嵌→用户确认→提交推送→禅道回写（附验证图）→清理临时产物；第 4 节未清空前持续接续。

<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7115",
  "source_extraction_id": "68d2639564934ba4b0d54108894f4815",
  "source_extraction_ids": [
    "1f31a0977b2442b78476d052fd127151",
    "416c5b05df6b4a42bb812dfa1d09de31"
  ],
  "version": 4,
  "memory_type": "entities"
}
-->