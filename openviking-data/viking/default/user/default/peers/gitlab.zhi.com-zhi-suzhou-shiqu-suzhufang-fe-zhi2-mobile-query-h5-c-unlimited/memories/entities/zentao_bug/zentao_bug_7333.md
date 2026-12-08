# 禅道 Bug 7333
苏住房防汛C端「汛中巡检/汛后检查工单详情内容缺失（抢险处置/险情处置/整改复盘字段）」缺陷；2026-12-08 hop1 已完成根因定位、代码改动、构建与单测，浏览器实机验证因加载屏卡住未通过，待续 hop 继续验证→确认→提交回写→清理。

## 工单与证据
- 禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7333；标题「【苏住房】管理APP：防台防汛-检查记录-汛中巡检和汛后检查的工单详情内容缺失」。
- 元数据：product=79/project=141/execution=142/module=1540，status=active，type=codeerror，assignedTo=tiany，openedBy=lichandan；zt_action 无 comment。
- 附件 4 张下载到 D:\禅道附件\bug\7333\（file26122~26125_image.png）：26122=G端汛中有「抢险处置情况/险情处置结果」；26123=C端汛中缺；26124=C端汛后缺；26125=G端汛后有「整改与复盘」。
- DBX 苏住房测试表须带 schema 前缀 SERVICE_EXPAND.T_FLOOD_INSPECTION；样本 mid 2129884780061360129（RESCUE_MATERIAL=物业人员汛中、UNSOLVED_FLAG=1、CASUALTY_FLAG=0、LOSS_FLAG=0）、post 2128388920446107650（RECTIFY_MEASURE=1、RECTIFY_DEADLINE=2026-12-03、RECTIFY_STATE=整改中、RECTIFY_USER=安安）。

## 根因与改动
- 根因：src/stores/flood.ts 的 inspectionRowToRecord 丢弃表头字段；src/pages/detail/index.vue 无 mid/post 区块。G端只读参照 D:\repository\苏住房G\zhi2-web-admin\src\views\flood\inspection\detail.vue（标签:407-416、规则:152-265、rectifyStateText:513-528、yesNoText:809-812），详情接口同为 /inspection/{id}。
- src/stores/flood.ts：新增 HEADER_KEYS 白名单(:76-82)、InspectionRow 补 14 个可选字段(:97-105)、inspectionRowToRecord 将 mid/post 表头字段写入 rec.values 且仅过滤 null/undefined/空串保留 0(:158-185)、EXTRA_SAVE_KEYS 指向 HEADER_KEYS。
- src/pages/detail/index.vue：新增 dash()/yesNo()/rectifyStateText()(:68-87)；检查类模板在检查项后新增 mid「抢险处置情况/险情处置结果」（含 flag 条件行）与 post「整改与复盘」区块(:约245-280)。
- tests/flood-remote.test.ts 末尾新增 bug7333 用例（0 保留/null·空串过滤/photos 不覆盖/post 字段）；计划 D:\plan\苏住房防汛C端\fcb56e1e3253.md 经 3 轮 plan_review PASS（version=3，approved_sha256=24d24bae6f4208cb5af2d5ba44fad210a97c0eff677f0f034959c1aa662ec5a5），status:approved/human_confirmed:true，用户已确认实施，勿改计划正文或重新送审。

## 验证状态
- 基线构建（改动前）exit 0；改动后 npm run build:h5 exit 0（日志 .task-state-bug7333-build.log）。
- 单测 PASS：bun run --cwd tools/testing test -- flood-remote → 13 passed；npx vitest 报 ERR_PACKAGE_PATH_NOT_EXPORTED，禁用。
- 浏览器实机验证 FAIL：agent-browser 截图 mid-20261208-084259.png / post-20261208-084259.png（均 1256×581、15KB）仅显示「正在加载系统资源，请耐心等待」，详情数据未渲染；疑似未登录/token 缺失导致接口 401 或 loading 未结束。
- 禅道回写未执行（被 P0 前端验证门阻塞）。

## 约束与交接
- chain_id=禅道7333汛中汛后详情字段缺失，hop=1，maxHops=10；工作区 D:\repository\苏住房防汛C端 为硬约束。完成判定=新区块浏览器实测显示+用户确认+代码提交推送+禅道 resolved 且 comment 附图+产物清零。
- P0 前端验证门：无有效截图+用户未确认前禁止提交/推送/回写；禅道任务免二次问，验证门确认即授权提交推送+回写。部署面板防汛C端 test env=8152，dist_root=D:/repository/苏住房防汛C端/dist，backend_gateway 指向 test 网关。
- 老禅道库禁止写，回写走新禅道「新禅道」连接；G端仓库只读不改。待办：解决加载屏→重截 mid/post（http://localhost:8152/#/pages/detail/index?id=2129884780061360129&kind=mid 与 ...2128388920446107650&kind=post）→自检后 present+行内嵌 markdown 图（正斜杠绝对路径、尖括号、带时间戳、位于 /Temp/）+ask_user_question 确认→提交推送+回写禅道7333（DBX 事务 zt_bug UPDATE + zt_action INSERT、resolved/fixed、assignedTo 回 lichandan、comment 附图）→清理 D:\repository\苏住房防汛C端\.tmp-bug7333-repro.sh/.tmp-bug7333-verify.sh/.task-state-bug7333-baseline.log/.task-state-bug7333-build.log 与 C:\Users\Administrator\AppData\Local\Temp\zentao-7333\（确认回写前勿删截图）→job_list 收尾。
- 坑：agent-browser open 的 URL 含 & 被 Windows shell 拆断，改用 eval "location.hash='...'+String.fromCharCode(38)+'kind=mid'"；首次打开卡微软隐私弹窗/MSN；首次复现 session bug7333-4382d7d38d88 已 job_kill 勿复用；git status 多子模块禁止裸跑，提交前 git status --short <子模块>。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7333",
  "source_extraction_id": "3f731d506857493792158a877f495a98",
  "version": 1,
  "memory_type": "entities"
}
-->