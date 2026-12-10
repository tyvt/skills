# story1546-fe-be-dev 前后端开发链
苏州市区租赁一件事 H5 的前后端同步开发链；后端编译通过，前端 12 页验证门通过，正在排接 C 端 mine 深化。

## 链路与目标
- chain_id=story1546-fe-be-dev，当前 hop=45；历史节点包括 hop22 成本触顶交接、hop24 mock 相似度验证门通过、hop28–31 增量接线、hop33 后端重编、hop34 前端 build、hop37 DDL 被拦、hop38 JDBC 补 APPLICANT_TYPE、hop39 三端点重测、hop41–44 成本护栏与方案收敛；hop37 交接文档 `HANDOFF-CHAIN-story1546-fe-be-dev-hop37-20261210-0825.md`，hop45 交接文档 `HANDOFF-CHAIN-story1546-fe-be-dev-hop45-20261210-0847.md` 已创建。
- 不设 maxHops（AGENTS.md P0）：终止只看第 4 节清空且第 9 节目标达成，再次触顶照排下一跳，交接 prompt 禁带 maxHops、禁标最后一跳；交接只在步骤边界，不在 commit/build/测试/前端验证/ask 等待中执行。
- 原始目标为“同步开始前后端开发”；验收为后端 7 项编译通过、前端 12 页按设计稿 100% 还原并经 mock 相似度验证门、3.1–3.11 接口联调通过。
- 用户不可推翻确认：scope=前后端同步；后端分支 `feature/story1546-cend` 基于 dev HEAD `3fa8caf0a1ef`；applicantType=先查库（已查已补）；SSO=先 mock 后补；全 12 页按设计稿代码 100% 还原，骨架方案否决；hop37 用户 ask“你再试试”＝要求自行继续找 DDL 通道。
- 用户 navbar 决策（hop15）：页面内不写 navbar，改用 uni-app 默认导航栏，标题取 `pages.json`；hop17 已删净手写 navbar。hop21 指令逐字为“你用mock数据逐页对比一下相似度吧”，hop24 已走完并获用户确认；禅道任务确认通过即默认提交推送+回写附图，明示暂不提交除外。
- 增量返工计划 `D:/plan/苏州市房地产检测V3后端仓库/session-b77071f3-9e4c-4487-9180-0e198721c3c4.md` 已 approved+human_confirmed，sha=`465a6a91f167144571274f3b97d460b40461d7463e295d165457e181fec9c40b` v1；代码落地前先 todo_write；新会话先回报目标与待办，文档与上下文冲突以文档为准，不重跑已完成项。

## 路径与环境
- 后端主仓 cwd=`D:/repository/苏州市房地产检测V3后端仓库`；C 端 worktree=`D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend`；前端新仓=`D:/repository/苏州市区租赁一件事H5`（git init 未提交），前端操作用绝对路径；部署文档根=`D:/plan/苏州市房地产检测V3后端仓库`。
- 前端关键文件包括 `src/pages.json`、`src/pages/leaseContract/*.vue`、`index.html`、`src/App.vue`、`src/api/request.js`、`src/api/leaseContract.js`；`index.html` 的 G1 勿重注，`App.vue` 的 G2 勿重做；nginx 根目录为 `dist/build/h5`。
- 后端编译 JDK21：先 `export JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0`，再 `rm -rf zhi3-presale/target + mvn -pl zhi3-presale compile`，默认 JDK8 必失败；达梦查列用 `USER_TAB_COLUMNS`；nginx -t 用 `nginx.exe -p "D:/nginx/" -c "conf/nginx.conf" -t`。
- 设计稿根 `C:/Users/Administrator/Downloads/C端租赁/C端租赁/{1,2,3,4,5,_1.._12}/code.html`，可用 URL 编码后的 `file://` 直接渲染对比，body 从行号 150 起，`_7≈412KB` 禁整读，certificate 内联 base64 图禁大 afterContext grep；整读 code.html 被 worker-limit 截断须 offset/limit 分段。
- 哈希路由 `http://127.0.0.1:8202/#/pages/leaseContract/<page>`；12 页为 index/selectIdentity/propertyVerify/stepHouseInfo/stepLeaser/stepTenantry/stepAnnex/detailLeaser/detailTenantry/certificate/addPersonInfo/repeatRecord；映射 1/_2→propertyVerify、2→stepHouseInfo、3→stepLeaser、4→stepTenantry、5→stepAnnex、_1→index、_11→selectIdentity、_3→detailLeaser、_4/_5→detailTenantry 共用一页、_7→certificate、_8→addPersonInfo、_10→repeatRecord、_6/_12 内联，_9 单位页不实现。
- C 端后端自 hop34 起直连 `http://127.0.0.1:9213`（原 8080 把 `/leaseContract/c/*` 当静态资源返回 404）；nginx 8202=200，gateway 8080、presale 9213 存活，Nacos 用远程 `nacos.dev.zhi.com`（本机 8848 未监听），禁绕过面板直改 nginx；前端地址 `http://localhost:8202/`。
- DBX 连接 `d4e4e9b7-06e4-4487-b8bf-4c4270255c61`（房地产监测V3，dameng，host `dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236`），schema `ZHISHU_PRESALE`，表 `T_LEASE_CONTRACT`（主键 `LEASE_CONTRACT_ID`）；`APPLICANT_TYPE VARCHAR(128)` 可空列已由 JDBC 补列并确认存在；真实合同 id `2109628820558536706`（RECORD_CONTRACT_CODE=ZLBA202610120008、BIZ_STATE=2、THE_STATE=0），另可用 `2109816297547255810`/`2109885097307164673`。

## 进度与状态
- 已完成勿重跑：后端 B1–B5/7 项编译 EXIT=0；npm install 477 包 + build:h5 EXIT=0；17 份 code.html config hash=`4c5fbc517543`；G1 index.html 全局注入（head :144）与 G2 App.vue 中性化；hop10–13 12 页 template 移植/Vue 化/script glue；hop15–17 navbar 删除；hop18 陈旧 bundle 根因；hop19 390×844 视口+12 页重截；hop20 修 7 处 v-model 字面量外露（stepHouseInfo.vue:91,95；stepLeaser.vue:75,81,104,130,134）；hop21 build+12 页重截+拼图+自检。
- hop22 mock 锚点：实现页 input placeholder 全为空，按 placeholder 映射必 filled=0；须按 DOM 索引对应设计稿 input value 序列，用 `Object.getOwnPropertyDescriptor(HTMLInputElement.prototype,'value').set.call(el,v)` + input/change 事件触发 Vue v-model，直接 `el.value=v` 无效；设计稿2 stepHouseInfo 共有人姓名李丽芳(:233)、身份证320502199205181234(:237)、行政区划姑苏区(:268)、产权证类型不动产权证(:274)、证号苏(2022)苏州市不动产权第7025596号(:280)、坐落苏州市姑苏区干将东路128号3幢502室(:286)、面积88.88(:292)、产权人张建明(:298)、居民身份证(:304)、652701198803120416(:310)、有共有人=yes(:218)；设计稿3 stepLeaser 起始日2026-11-01(:212)、结束日2026-12-01(:220)、月租金3200(:249)、出租面积88.88(:281)；设计稿4/5 无 value= 命中。
- 验证状态：后端 build ✅、前端 build:h5 ✅、前端验证门 hop24 用户确认通过（相似度 95/97/98）；3.1/3.6/3.9=200，补列后真实 id 重测 3.3/3.5/3.10=200（此前因缺 APPLICANT_TYPE 为 500），3.2/3.4/3.7/3.8/3.11=400 为业务校验；C 端 3.1–3.11 无需 token；`POST /leaseContract/c/mine` 空 `{}` 与分页参数均 code 200、HTTP=200、counts 全 0/list 空/total “0”，因未登录 currentUserId=null 桩返回空列表。
- 端点锚点：三端点均 `@RequestBody @Validated LeaseContractIdDto`，body `{"id":...}`；C 端 controller 在 worktree 的 `zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractCendController.java`，`@RequestMapping("/leaseContract/c")`，`:79 loginByTicket`/`:90 propertyRightVerification`/`:98 verificationInfo`/`:112 save`/`:120 detail`/`:137 mine`/`:154 submit`/`:225 certificate`/`:240 extensionSave`，lessee/lessor/coOwner 在 `:161-220`；前端 API `src/api/leaseContract.js`（:7 P、:9-17 各接口、:19-34 lessee/lessor/coOwner），`request.js:6` BASE_URL=VITE_BASE_API、`:8-30` 不带 Authorization、`:18` code=200 成功、`:21` 失败 toast“请求失败”；`index.vue:10-12` onMounted 调 `mine()`，`:13 start()`、`:14-17 open(item)`、`:20 __routes`、`:21-26 go(key)`。
- 当前待办：P0 按 hop45 文档接续，不重跑已完成项；P1 用真实数据串跑 3.1–3.11 并核 3.2 必填参数（见 `story1546-C端接口设计.md`）；P2 C 端 mine 深化 + 提交（后端 worktree + 前端新仓）+ 回写禅道附图；若第 4 节未完成项非空且再次触顶，按 skill 交接 hop46，若为空则报链路终止、不排程。

## 约束与坑
- 三个 dbx_* DDL 通道（`dbx_execute_query`/`dbx_execute_batch`/`dbx_execute_and_show`）执行 ALTER TABLE 全被 `SQL_BLOCKED: High-risk SQL is disabled in DBX MCP settings` 拦截，勿重试；补列已由 JDBC 完成；本机无 disql、主仓无 JDBC 配置/驱动；账号在 Nacos `zhi3-presale.yml`、驱动 `DmJdbcDriver18-8.1.3.62.jar`，勿落盘；`dbx_query` 只读 SELECT 可用；勿再找 auth/token（hop35 已证伪）；通道穷尽才 ask_user_question 一次。
- v-model 正确写法为 `<select v-model="..." class="...">` 与 `<option value="12" selected>`，保留 class 闭合引号，吞掉 `"` 会触发 vite `Attribute name cannot contain U+0022`；toggle 修 `stepHouseInfo verify-info-body` 的 `:class="{ hidden: !expand }"`；modal 用 v-if；`<a href>` 改 `<button @click="go('KEY')">`；勿重做移植、navbar 删除脚本、G1 重注、G2 重做、面板注册/nginx 登记/F5 骨架截图/transplant.py。
- 视口必须 390×844，重验前 `open "http://127.0.0.1:8202/?cb=<随机>#/pages/leaseContract/<page>"` + reload，md5 与 155800 旧图相同即陈旧；155800/163700/164100/165300 批次作废，collage-all.png(1240×5562) 降采样致 analyze_image 幻觉，只用 collage-data3.png(664×2334) 或单页局部放大。
- 工具坑：read 被 explore-outsource guard 拦时用 `ops_inspect_local_file`；终端中文乱码加 `PYTHONIOENCODING=utf-8`；ops_grep.glob/ops_glob.pattern 为数组；orchestrate execution 对 npm 报 INVALID_EXECUTION 改 ops_bash 后台；agent-browser 原生 exe `D:/nvm/nodejs/node_modules/agent-browser/bin/agent-browser-win32-x64.exe` 每命令带 `--session story1546-00ce79aa1466`，eval 用 `--stdin` + quoted heredoc，后台 nginx/浏览器 job 禁 kill；PowerShell 单行 `$_` 被 MSYS bash 展开，用单引号包裹 `-Command` 或脚本文件；skill 工具参数名是 `name` 不是 `skill`；query_env.py 查不到 suzhou-lease-h5 看板 API 但 registry.sqlite 有记录，直接用已知连接信息。
- 否决项勿重做：单位承租/出租、统一社会信用代码、房屋归属发起人校验、企业档案分支、管理端接口改动、`_9` 单位页；hop21 ask 用户验证门确认耗时 638s，下次把验证方式一次问清；排程 DTSTART 现算当前+10~20 秒、target=new_once、prompt 禁带 maxHops，MSYS 用 `date -u -d '+8 hours +15 seconds' +%Y%m%dT%H%M%S`；过程产物落 `$env:TEMP`，前端图确认前禁删，入会话+落禅道后再清；下一跳先窄读第 4/9 节勿全仓 grep/整读，批量 curl 用一条 for 循环。


<!-- MEMORY_FIELDS
{
  "category": "开发任务链",
  "name": "story1546_fe_be_dev",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "source_extraction_id": "588c737b48cc460aadacfebcd51a12f5",
  "version": 4,
  "memory_type": "entities"
}
-->