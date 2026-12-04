# 需求1596 业委会选举委员数三端改造交接链
禅道需求1596（业委会选举委员数三端改造）在 develop/v2.6.2 分支上的交接链，chain_id=`需求1596-业委会选举委员数三端改造`，无 maxHops、未完成项非空则继续交接（文档/P0 覆盖 skill 默认 maxHops=10，与 profile/AGENTS.md 无冲突以文档为准）；2026-12-02 已交接至 hop15。G/C 事实调查、禅道读取、截图解析、三仓置分支均系继承；早期第5节写 hop=2、第9节/提醒写 hop3，故从 hop3 起算。

## 目标与验收门
- 目标：三端验收通过；后端校验/备案只读已完成且不得重跑（已批准计划 v2：`3fd8ff245f31.md`，v2 sha `6e993ae…6913d`，sha 匹配，human_confirmed=true，故代码改动已获授权）。
- G 端：`apply/detail.vue` 拆分 `minOptionNum`/`mixOptionNum`，新增必填/正整数/min≤max 校验、备案只读及两列展示；`vote/detail.vue` 增加同两字段并按 `decisionWay==0` 兼容后端。
- C 端：`elect/StepChoose.vue`/`StepChooseGroup.vue` 用 min/max 区间、低于下限与高于上限灰显及提示；`decision/optional/StepChoose.vue` 统一提示。
- P0 实机验证项：必填/min>max/≤0/备案只读/C 端区间提示 + 截图证据链与用户确认 + git diff 范围复核 + 三仓提交推送 + 禅道附图回写 + 面板账号回写。真机截图必须给用户看并经用户确认后，才可提交、推送、禅道回写；用户 2026-12-02 明确"暂不提交"。

## 分支与仓库
- 后端 `zhi2-autonomy` 在 develop/v2.6.2；hop2 留下两个预期脏文件；编译通过且 diff 复核仅两文件（措辞 + `checkOptionNum` 统一校验 + 五处替换 + 备案只读）。
- G 端 `zhi2-web-admin`（无锡惠山 V2）在 develop/v2.6.2-xishan，C 端无锡惠山业主决策 H5 在 main-feature-v2；三仓均已置分支；前端仓为 `D:/repository/` 下的兄弟目录（非 estate-manage，早前路径猜测有误）。
- 构建命令：G `npm run build`（prebuild 生成 sprite），C `npm run build`（uni build）；改前并行基线两端均 OOM（G esbuild `cannot allocate memory`，C Node `out of memory: Zone`），系内存压力非代码；计划要求串行限堆 `NODE_OPTIONS=--max-old-space-size=4096`；基线 job G `bash-f41baa97e925401e`、C `bash-254985fbbee74991` 完成无残留。

## 技术事实与代码锚点
- hop4 仅本地读/grep（带 offset-limit 检查），未改代码、未达可验证态；hop5 落地代码改动。
- `isFormDisabled` 来自 `form.js:23-25`，仅检查 `mode=='view'`；备案只读为 `form.bizState=='2'`，须本地新增（三处证据一致）。
- 无现成正整数规则（`CandidateConfigDialog.vue:109-115` 仅检查 `<1`），故校验须内联。
- `apply/detail.vue` 锚点：form 38-42、data 129-151（已含两字段）、rules 214-218、contentInfo 展示 361-372（早前记为 362-363）、getForm 516-521（无需改）。
- C 端 min/max 来源：顶层 `data.minOptionNum/mixOptionNum` 来自 `DecisionView.java:137/144`，分组 `item.minOptionNum/mixOptionNum` 来自 `DecisionOptionGroup.java:71/78`；可选页用 `data.optionGroupList[0]`；`decisionWay==0` 用 `|| optionNum` 回退保持行为；改前已查 ZsButton disabled 支持、CandidateList 选择模型、groupChecked 定义/导入。
- G 端 `apply/detail.vue` 必填校验用 `required: this.form.decisionWay == 1`；hop15 用户拍板「仅非分组必填」，确认现状已符合口径（分组放行、非分组必填），无需改动代码。

## 代码改动（hop5-6）
- hop5 完成 G `apply/detail.vue`（表单拆分、正整数/min≤max 校验、列展示拆分、备案只读禁用），`diff --check` 通过（52+/5-，无错）。
- hop6 接手五待办：G `vote/detail.vue` 数据/展示拆分、C 区间限制与提示统一、前端验证门（串行限堆构建→agent-browser→`$env:TEMP` 截图→自检→内联展示→用户确认）、三仓 diff 复核限计划范围、后端单测走查结论且无新生产导出。
- G `vote/detail.vue`（`zhi2-web-admin`）新增 `mixOptionNum` 与 `选举事项` 前两个 `contentInfo` 字段，标注 `最少/最多选举委员数`（+23 行）；其 contentInfo 原无委员数展示、`minOptionNum` 原仅 data、有两处 `label: '选举事项'`（contentInfo 在 491 行），查 `totalOptionNum` 后用唯一 `decisionStartTime` 锚点。
- C `elect/StepChoose.vue`/`StepChooseGroup.vue` 改上限展示为 min/max、加 `:disabled` 越界灰显、加 `至少还需选N名/最多可选N名` 提示、`validate` 改区间判断；`decision/optional/StepChoose.vue` 仅对齐两条 toast；三 C 文件共 +75/-23；改动已验证落地，父仓 G diff 为空（文件在 `zhi2-web-admin` 子模块内），故直接查 G/C 子模块 diff，`git diff --check` 均通过，改动均在计划范围。

## 构建验证（hop7-9）
- hop7：G 默认 `npm run build`（`vite-build.mjs` 用 `spawnSync --max-old-space-size=8192`，job `bash-f3e4dedec0a24158`）→ `BUILD_EXIT=-2147483645`、`Fatal process out of memory: Zone`；`NODE_HEAP_SIZE=3072` → `BUILD_EXIT=134`、`Zone Allocation failed`。根因：本机可用物理内存约 4GB（总 32GB，chrome/java 占满），8192MB 堆 reserve 失败致 V8 Zone OOM，非代码问题；未 kill 用户进程；C 端未启动。
- hop7 后端单测走查：`zhi2-autonomy` 无 `src/test`/`*Test.java`（glob 0 命中），与文档「无现成单测」一致，仅补结论、不新建导出；两构建 job 已结束、无 ask 等待、未进入前端可验证态，成本触顶 152k 交接 hop8。
- hop8 待办：先解决 G 端构建内存（关闭占内存进程释放 ≥8GB / 用户决定是否跳过本地构建），再串行跑 G→C 构建、过实机验证门出图经用户确认，最后提交推送三仓 + 禅道回写。
- hop9：内存已就绪（14.1GB 空闲）、OOM 卡点解除，未重跑内存排查/停进程（4 个苏住房 jar 已停、达梦 agent.jar 保留）；G/C 严格串行重跑均 `BUILD_EXIT=0`——G 在 `D:/repository/无锡锡山V2/zhi2-web-admin` 执行 `npm run build`（`vite-build.mjs build --logLevel error`，堆自动解析 8192MB 上限、14.1GB 空闲故无 4GB cap，version.json 生成，gitHash=`69565e4b2`），C 用 `NODE_OPTIONS=--max-old-space-size=4096 npm run build` → DONE、仅历史无害 warning。

## 部署与实机验证（hop9-12）
- hop9 验证门卡点：G 无锡锡山V2 与 C 业主决策H5 均未注册部署面板（面板 127.0.0.1:18098）、无 nginx 站点、无可访问实机地址；改动只在本地新 dist，公司环境是旧代码；实机验证须先按面板规则本地部署新 dist，登录地址/账密面板查不到、无法从代码推断、需用户提供；会话成本 155k 触顶，继续做注册面板/clarify 账密/截图/禅道回写必然大幅超预算。
- hop10（2026-12-02，约 11:56+08:00）：面板已注册 `xishan-v2-g` → `http://localhost:8193/`（dist `D:/repository/无锡锡山V2/dist`，gateway 取 `.env` test 代理域名）与 `xishan-owner-h5` → `http://localhost:8194/`（dist `D:/repository/无锡锡山业主决策H5/dist`）；nginx 生成片段并监听，两端首页 curl 均 200；agent-browser 中 G 打开登录页（用户登录/验证码）、C 打开 `/#/pages/common/login`；G 构建产物在父仓 `无锡锡山V2/dist`（非 `zhi2-web-admin/dist`）。卡点：面板两项目未配置登录账号、隐私库无锡山专用凭据，按 clarify-first 不硬猜账号，已请用户提供；两后台 job 已 completed、无遗留进程。
- hop11/hop12（2026-12-02，读 `...hop11-20261202-1353.md`）：用户指定 G 走 test 网关并要验 C 端；三端构建已标记完成，本轮不改代码、不重跑 build。用 `captcha-login` 脚本 HTTP 登录 G（成功），浏览器只做详情页验证，用 `?token=` 注入登录态直达选举详情页截图验证 min/max 字段。Test 网关有菜单；本地 `8193` 代理下 `listRouters` 仍为空，正从 test 拉取路由并注入 `sessionStorage`。

## 本次会话进展（hop12 → hop13，2026-12-02）
- G 端详情页截图 `req1596-g-election-detail-20261202-141635.png`（1256x581 PNG、75KB，已自检+present+内嵌）显示「最少 - / 最多 1」；用户判定不通过：最少委员数为空是 bug，新增/编辑要校验必填（hop15 已拍板仅非分组必填，此图系存量数据 view 态、G 无需改动）。
- C 端原注册网关 `...wuguan.xishan.wuxi...` 全路径 404；临时改 `.env.test` 的 `...suzhufang.shiqu.suzhou...` 网关并 `sync.ps1`（PowerShell 7 处理 UTF-8）SYNC_OK；`18360916552`（.env）可登录但「业主选举」列表暂无数据，文档账号 `13251776788` 在 suzhou 网关密码错误。C 端用灵犀 SDK OAuth 自动登录（桌面浏览器无法完成），有 `/pages/login/index` 手机/密码登录；需 V0（V1 API）/V2（安全 API）两个 token 存 localStorage key `user`；`justLogin` 密码 MD5。
- 用户新指示：① G 端最少委员数必填校验；② C 端改用 `13251776788`/`asd123ASD@`，网关 `http://unlimited.g.h5.admin.web.v2.product.unlimited.unlimited.test.zhi.com/`（用户已验证该手机号可登录此环境）；③ 本地后端服务须注册到对应 Nacos；④ 暂不提交。
- 文档冲突：hop11 第22行"用户选择 C 端本链先跳过" vs hop12 第27行"C 端验证为 P0 用户要求"，已提交用户裁决。
- 交接文档 `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-hop13-20261202-1435.md`；hop13 排程 new_once、DTSTART `20261202T143657`、任务列表首位。本轮只写交接文档（非生产代码），未跑 build、未提交/推送/禅道回写（G/C 构建此前已通过）；整个交接链至今未提交/推送/禅道回写。

## 交接文档与排程历史
- 统一命名 `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-<hopN-日期-时间>.md`。
- hop4 `hop4-20261202-1124`（9节，hop=4，157k>150k、第4节全开后交接，`schedule-f69fdea7…`，DTSTART 11:25:33，+15s，COUNT=1，new_once，pinned）；hop5 `hop5-20261202-1127`（156k，`schedule-b70da469…`，11:28:32 写档、11:31:55 投递）；hop6 写 hop7 档 `hop7-20261202-1138`（158k 超预算，`schedule-3e675eed…`，11:39:31）；hop7 写 hop8 档 `hop8-20261202-1142`（9节，含验证状态与失败原因，152k 触顶，`schedule-c3e44e9c…`，11:42:59；均 new_once）。
- hop9 写 hop10 档 `HANDOFF-CHAIN-...hop10-20261202-1156.md`（写明卡点+具体处理路径+勿重跑清单），hop10 排程 new_once、11:56:12 投递（14 秒后）；本跳两后台 job 已 completed、无遗留进程。

## hop13 执行与 hop14 交接（2026-12-02）
- hop13 成本 156k+ 触顶按 P0 止损：本跳仅取证、未改代码、未提交/推送/禅道回写；三端构建/G-C 代码/路由等已完成项均未重跑；临时探针已清、无遗留后台任务。
- Nacos 事实：bootstrap.yml 注册地址 `192.168.1.110:18848`、namespace `zscloud`、凭据 `nacos/Nacos_qSMhGU8iktWi2TZx`；`110:18848/zscloud` 的 `zhi2-autonomy` 仅远端实例 `192.168.1.110:9606`(up=True)、本地无 autonomy 进程；`192.168.1.12:8848` 凭据不通。凭据槽 `nacos-taicang-dev` 属另一套 taicang dev、标注只读(for Zentao 2334)，非注册用。
- 本地进程：苏住房 `common-gateway`(pid 30940，连 110:18848)、`service-expand`(pid 18000，discovery=false)；两 Nacos 均 http 200 可达。
- 用户已授权「起本地 autonomy 注册进公共 Nacos」（影响共享环境）；hop13 因触顶未执行、带入交接，执行前须确认本地实例含 1596 改动。
- `decisionWay` 语义查实：字典 `t_mf_decision_way`（COMMON_FRAMEWORK / ZHISHU_SYSTEM_WUXI 的 `sys_dict_data`）中 `decisionWay==0=分组`、`==1=非分组`。分组场景委员数由候选人配置表承载、输入框禁用(`detail.vue:40`)、不校验；非分组才手填 min/max 且 `required: decisionWay==1`(`rules:220`)。这是 G 校验矛盾根：分组场景永不校验；hop15 用户拍板「仅非分组必填」，不覆盖分组、无需解禁输入框，待办关闭。
- hop14 待办：① 拍板 G 必填口径是否覆盖分组；② 起本地 autonomy 注册进公共 Nacos；③ C 端 `product.unlimited` 网关 + `13251776788` 验区间 UI；④ 提交/推送/禅道仍禁止；⑤ 面板 query_env 核对。
- 冲突以交接文档为准：`product.unlimited` 网关优先于 hop12 改的 suzhou 网关；`13251776788` 在 suzhou 网关密码错误是已知坑、勿再试。
- 交接文档 `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-hop14-20261202-1441.md`；hop14 排程 new_once、14:42:22 投递(target=new)。

## hop15 执行与交接（2026-12-02）
- G 口径用户拍板「仅非分组必填」：`apply/detail.vue:220/238` required=`decisionWay==1`、`:225/:243` 分组放行，现状已符合、G 代码无需改动；截图「最少 - / 最多 1」系 1596 前存量数据（非分组、待提交、创建于 2026-04-21）view 态不触发校验的预期表现，待办关闭。
- jar 版本坑：现成 jar 构建于 11/16，早于源码 1596 改动（12/02 11:19，`zhi2-autonomy` 子模块脏），按文档第 27 条不能直接注册（否则 C 验证命中旧代码）；改动集中 `OwnerCommitteeElection.java`(12行)+`OwnerCommitteeElectionServiceImpl.java`(80行)，Maven 入口根 `pom.xml`，Java 8+Maven 可用。
- 重新构建：watchdog 脚本缺失，改用 run_in_background+日志落 `.task-state`；job `bash-0dd5a24f6ad4411e` 完成 exit=0/BUILD SUCCESS，新 jar 含 1596 改动，构建待办已完成。
- todo_write 工具连续两次参数异常，改用正文管理待办（同形态失败即改道）。
- 交接文档 `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-hop15-20261202-1446.md`；hop15 排程 new_once、14:46:30（schedule `919f32cc…`），成本 156k 触顶按 P0 止损；后台构建 job 保留未 kill。
- hop15 剩余待办：① 起本地 autonomy 注册进公共 Nacos（本机 192.168.1.129:9606 → 192.168.1.110:18848/zscloud，含共享环境影响需回报）；② C 端 `product.unlimited` 网关 upsert + `13251776788` 验区间 UI（前端验证门，须在①后）；③ 面板 query_env 核对。提交/推送/禅道维持「暂不处理」；已完成项（G/C build、三端代码、路由注入）不重跑。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "req1596_committee_count",
  "source_extraction_id": "f19773dac4b8458f895bd19e1e9b7f5b",
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "version": 11,
  "memory_type": "entities"
}
-->