# 禅道缺陷 7283 维修方案对外发布链接未登录登录框
禅道缺陷 7283「维修方案征集详情·对外发布链接未登录时应弹出『维修方案制作登录』弹框」于 2026-12-04 完成修复、实机验证、提交推送与禅道回写 resolved/fixed。

## 问题与根因
- 验收目标：未登录打开对外发布链接应弹「维修方案制作登录」弹框，此前不弹。
- 测试链接 `http://localhost:8167/#/solicitation?id=eea1d40a7a1532a23faa0f237389d38a`（端口 8167）；禅道 product=17/project=259/execution=260。
- 根因：`request.js` 的 `noReject` 与 `getDetail` 的 401 分支处理缺失。
- 已完成不重跑：禅道取证与根因确认、计划 v3 PASS 且人工确认、lint 单文件通过、登录成功刷新已确认存在。

## 修复与构建
- 改动 `zhi2-web-admin/src/views/solicitation/index.vue:153-161`：`getDetail().then` 增加显式三分支（!res 返回 / code=401|4001 弹「维修方案制作登录」/ 非 200 不赋值），保留 `.catch` 兜底。
- 构建 `npm test` 通过；dist 产物在父仓根 `/d/repository/苏住房G/dist/`，非子模块内；commit 后重 build，dist build-time `18:20:55`、commit-id `72ca65acd` 与 HEAD 对齐（commit 前初次构建 build-time 18:14:02、HEAD 为 089b59e61）。
- 子模块仅此一处改动，ahead=0 behind=0，无需 pull。

## 验证与证据
- agent-browser 未登录打开链接，snapshot 显示「维修方案制作登录」弹框（联系电话/验证码/登录按钮），验收口径达成，用户确认通过。
- 截图 `C:/Users/Administrator/AppData/Local/Temp/zentao-7283/login-dialog-20261204-181954.png`（1256×581）内嵌会话，禅道 comment 附图 fileID 25893；格式自检五项通过（`<>` 包裹、无反斜杠、`.png` 后缀、时间戳、/Temp/ 路径）。
- 附带「异常提示 / Request failed with status code 502」来自 test 环境其他并发请求，与本次 planBid 401 修复无关，不影响验收。

## 提交回写与清理
- 子模块提交 `72ca65acd`、父仓 gitlink `a3aef98`，均推送 `origin/develop/v2.6.2-suzhufang-maintain`，远端 SHA 对齐。
- 禅道回写：status=resolved、resolution=fixed、resolvedBy=tiany、assignedTo=zszhangguojian；UPDATE zt_bug + INSERT zt_action + 挂图同事务各影响 1 行，复核后 commit 并离事务复验，回写前确认 bug 为 active、无评论。
- 交接：遵循文档 maxHops=10、hop=1 计数（与工作区 P0「不设跳数上限」规则冲突已标注，按文档优先）；第 4 节 6 项待办全部清零，链路终止不排下一跳。
- 清理：截图/临时 html/日志删除，浏览器 session 关闭，残留 job 终止，两仓工作区干净；待定项无。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7283",
  "source_extraction_id": "c3d416a0d52346ef84d82fdf8f814108",
  "version": 1,
  "memory_type": "entities"
}
-->