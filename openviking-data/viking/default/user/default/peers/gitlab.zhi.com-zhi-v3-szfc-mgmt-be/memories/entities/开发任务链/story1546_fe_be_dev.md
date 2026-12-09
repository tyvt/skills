# story1546-fe-be-dev
苏州市区租赁一件事 H5 的前后端同步开发链；后端编译已通过、前端 12 页须按设计稿 100% 还原并经 mock 相似度验证门，再完成 3.1–3.11 接口联调。

## 目标与用户决策
- chain_id=story1546-fe-be-dev，当前 hop=31（前序 hop22 因成本触顶交接；hop24 已走完 mock 相似度验证门并获用户确认；hop28–31 增量详见项目需求/开发链记忆与 hop31 交接文档），不设 maxHops（AGENTS.md P0 冲突裁决）：完成判定=后端编译通过+前端 12 页验证门通过（含 mock 相似度对比）+3.1–3.11 联调通，未完成项清空且目标达成才终止，再次触顶照排下一跳。
- 原始目标「同步开始前后端开发」；验收=后端 7 项编译通过+前端 12 页截图对比 100% 还原设计稿+3.1–3.11 接口联调。
- 用户不可推翻确认：scope=前后端同步；后端分支 feature/story1546-cend 基于 dev HEAD 3fa8caf0a1ef；applicantType=先查库；SSO=先 mock 后补；全 12 页按设计稿代码 100% 还原、截图对比相似度、逐页重做后重验，骨架方案已否决。
- 用户 navbar 决策（hop15）：页面内不写 navbar，改用 uni-app 默认导航栏，标题取 pages.json 值；hop17 已删净手写 navbar（残留 0）。
- hop21 用户新指令（逐字，覆盖验证门方式，当前 P0）：「你用mock数据逐页对比一下相似度吧」，不能再只交空占位截图；禅道任务确认通过即默认提交推送+回写附图，明示暂不提交除外。
- 增量返工计划 D:/plan/苏州市房地产检测V3后端仓库/session-b77071f3-9e4c-4487-9180-0e198721c3c4.md 已 approved+human_confirmed（sha=465a6a91f167144571274f3b97d460b40461d7463e295d165457e181fec9c40b v1，无需重审）；代码落地前先 todo_write（新会话须重建）。

## 进度与验证状态
- 已完成（勿重跑）：后端 B1–B5/7 项编译 EXIT=0（hop2）；npm install 477 包+build:h5 EXIT=0（hop16/17/20/21）；17 份 code.html config hash=4c5fbc517543；G1 index.html 全局注入（head :144）+G2 App.vue 中性化；hop10–13 12 页 template 移植+Vue 化+script glue；nginx 8202 HTTP=200（hop14 恢复、hop22 复核仍 200）；hop15/16/17 navbar 删除；hop18 陈旧 bundle 根因（?cb=+reload）；hop19 390×844 视口+12 页重截；hop20 修 7 处 v-model 字面量外露（stepHouseInfo.vue:91,95；stepLeaser.vue:75,81,104,130,134）；hop21 build+12 页重截+拼图+自检。
- hop22 已完成：环境核查（nginx 8202 HTTP=200；hop21 截图目录 $TEMP/story1546-verify/hop21-20261209-170707/ 12 页+双拼图完整；agent-browser 会话 story1546-00ce79aa1466 存活）；设计稿 mock 值提取；单页 stepHouseInfo 用 eval 原生 setter+input/change 注入成功（filled=2，total=10）；12 页 mock 态截图 $TEMP/story1546-verify/hop22-mock-20261209/（注入失败版，等同空占位态，勿当成品）。
- 设计稿 mock 值（从 C:/Users/Administrator/Downloads/C端租赁/C端租赁/{2,3}/code.html）：stepHouseInfo（设计稿2）共有人姓名李丽芳(:233)、身份证320502199205181234(:237)、行政区划姑苏区(:268)、产权证类型不动产权证(:274)、证号苏(2022)苏州市不动产权第7025596号(:280)、坐落苏州市姑苏区干将东路128号3幢502室(:286)、面积88.88(:292)、产权人张建明(:298)、居民身份证(:304)、652701198803120416(:310)、select 有共有人=yes(:218)；stepLeaser（设计稿3）起始日2026-11-01(:212)、结束日2026-12-01(:220)、月租金3200(:249)、出租面积88.88(:281)；设计稿4/5 无 value= 命中（纯展示/其他形态，勿据此判定为空）。
- 验证状态：后端 build✅、前端 build:h5✅、nginx 8202 HTTP=200；前端验证门已于 hop24 走完 mock 相似度对比并获用户确认通过；hop22 已验证按索引注入机制可行，但批量填充因 placeholder 为空失败（filled=0），mock 填充态截图未真正产出；接口实调仍受阻（hop31 发现 /leaseContract/c/* 经 8080 返回 404，P0 排查中）；VITE_BASE_API 已于 hop31 注入并 build:h5 固化，未提交；hop18 164100 图、hop19 移动图曾被判「不通过需返工」。

## 待办与路径
- P0 mock 数据逐页相似度对比（hop23 续）：按 DOM 索引（非 placeholder）提取设计稿 input value/selected 序列对应实现页 input 数组，用 eval 原生 setter+input/change 事件填入；覆盖 stepHouseInfo（10 项）、stepLeaser（4 项）优先，其余页用 grep 'value="' 取序列；390×844+?cb= 刷新后逐页截图落 $TEMP/story1546-verify/hop23-mock-<TS>/，与设计稿逐页对比相似度给结论/打分；拼图 present+正斜杠 TEMP 图内嵌+analyze_image 自检→ask_user_question 请用户确认验证门；确认前禁提交/推送/回写。脚本骨架 $TEMP/ab-mock-shot.sh（单页成功）、$TEMP/ab-mock-all.sh（批量失败版勿复用）。
- 其余待办：修 toggle 缺口（stepHouseInfo verify-info-body 保留 class="hidden ..."，toggleVerifyInfo()→expand=!expand 无 :class 绑定，改 :class="{ hidden: !expand }"）；补其余 v-model（仅 page2/3/8 已接，其余可编辑控件按原 script setup 的 form 字段补，勿改 script 结构，保留 class 闭合引号）；接口联调（注入 VITE_BASE_API，登录→核验→暂存→回填→提交→证明下载 3.1–3.11，index「请求失败」由此解）；C 端 mine/进度节点深化+提交（后端 worktree+前端新仓）+回写禅道附图。
- 工作区：后端 worktree D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend、前端新仓 D:/repository/苏州市区租赁一件事H5（git init 未提交）、cwd=后端主仓（前端用绝对路径）、部署根 D:/plan/苏州市房地产检测V3后端仓库；后端编译 JDK21 先 export JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0，再 rm -rf zhi3-presale/target + mvn -pl zhi3-presale compile（默认 JDK8 必失败）；达梦查列用 USER_TAB_COLUMNS；nginx -t 用 nginx.exe -p "D:/nginx/" -c "conf/nginx.conf" -t。
- 前端锚点：src/pages.json:9-20（12 页路由+标题）、:22-27（globalStyle）；src/pages/leaseContract/*.vue；index.html（G1 勿重注）；src/App.vue（G2 勿重做）；src/api/request.js（VITE_BASE_API）；nginx 根 dist/build/h5；部署 port 8202、frontend=http://localhost:8202/、backend=http://127.0.0.1:8080、禁绕过面板直改 nginx。
- 12 页路由：index/selectIdentity/propertyVerify/stepHouseInfo/stepLeaser/stepTenantry/stepAnnex/detailLeaser/detailTenantry/certificate/addPersonInfo/repeatRecord；hash 路由 http://127.0.0.1:8202/#/pages/leaseContract/<page>；设计稿根 C:/Users/Administrator/Downloads/C端租赁/C端租赁/{1,2,3,4,5,_1.._12}/code.html（meta viewport width=device-width、body 从 :150 起、_7≈412KB 禁整读、certificate.vue 内联 base64 图禁大 afterContext grep）；映射 1/_2→propertyVerify、2→stepHouseInfo、3→stepLeaser、4→stepTenantry、5→stepAnnex、_1→index、_11→selectIdentity、_3→detailLeaser、_4/_5→detailTenantry（共用一页勿新建）、_7→certificate、_8→addPersonInfo、_10→repeatRecord、_6/_12→内联（_9 单位页不实现）。
- 交接文档：hop22 D:/plan/苏州市房地产检测V3后端仓库/HANDOFF-CHAIN-story1546-fe-be-dev-hop22-20261209-1725.md（rev=68302262ccd8ac930d4d436c5568b0fa520c174e0ce04b7d58d636de14274933，14796 字节，86 行，成本 157k>150k+未命中 27k>10k+output 4k>3k 触发，处于步骤边界）；hop21 ...hop21-20261209-1719.md；hop19 ...hop19-20261209-1653.md（191k>150k+ask-wait 443s）；hop17 ...hop17-20261209-1634.md（rev=475b8957，12701 字节，82 行，153k）；hop14 ...hop14-20261209-1600.md；hop10 详见 tech_doc/story1546_handoff_hop10。9 节固定载荷、write 新建不覆盖同名；交接只在步骤边界，不在 commit/build/测试/前端验证/ask 等待中执行，未进可验证态须带验证状态与失败原因；新会话首步先读第 5 节 chain 元信息并回报目标与第 4 节未完成项。

## 已知坑与禁止重做
- hop22 关键：实现页 input 的 placeholder 全为空（设计稿有、移植后丢失），按 placeholder 映射必 filled=0（12 页全 0 已证实）；须按 DOM 索引对应设计稿 input value 序列，用 Object.getOwnPropertyDescriptor(HTMLInputElement.prototype,'value').set.call(el,v)+dispatchEvent(new Event('input',{bubbles:true}))+change 事件触发 Vue v-model，直接 el.value=v 无效；实现页 10 个 input 中仅前 2 个为空（共有人姓名/身份证，hop20 改 v-model 后 form 初始空），其余 8 个静态 value 与设计稿一致、顺序一一对应。
- 视口必须 390×844：`set viewport 390 844 --session <s>`（非 viewport 子命令），PC 视口截图作废；hash 路由 open 不重载 JS，重验前必须 open "http://127.0.0.1:8202/?cb=<随机>#/pages/leaseContract/<page>" --session <s> + reload，md5 与 155800 旧图相同即陈旧；155800/163700/164100/165300 批次均因失真、陈旧 bundle 或字面量外露作废。
- 改 v-model 保留 class 闭合引号（正确 class="..." v-model="form.xxx">），吞掉 " 触发 vite Attribute name cannot contain U+0022 build 失败；区分文本节点字面量与静态 value=；modal 用 v-if 勿留 hidden；<a href>→<button @click="go('KEY')">。
- 勿重跑移植（二次注入 glue 致 __ref 重复声明 build 失败，必要时用 $TEMP/story1546-fix.py）、勿重复执行 navbar 删除脚本（hop17 已删净）、勿重注 G1、勿重做 G2、勿重做面板注册+nginx 登记+F5 骨架截图+transplant.py。
- agent-browser 原生 exe D:/nvm/nodejs/node_modules/agent-browser/bin/agent-browser-win32-x64.exe，每命令带 --session story1546-00ce79aa1466，多命令同 shell 串行，eval 特殊字符用 eval --stdin+quoted heredoc；命令完成 attach 未退出的后台 job 是 nginx/浏览器会话，禁 job_kill；orchestrate execution 对 npm 报 INVALID_EXECUTION，改 ops_bash 后台跑 npm+job_output 收集。
- 否决项勿重做：单位承租/出租、统一社会信用代码、房屋归属发起人校验、企业档案分支、管理端接口改动、_9 单位页；query_env.py suzhou-lease-h5 看板 API 查不到但 registry.sqlite 有记录，直接用已知连接信息；整读 code.html 被 worker-limit 截断须 offset/limit 分段（body :150 起）。
- hop21 坑：ask 用户验证门确认耗时 638s（用户未选通过/不通过而提新要求），下次把「验证方式」作为待定项一次问清，仍以 mock 相似度对比指令为准；排程 DTSTART 取当前+10~20 秒现算现用（≤30 秒）、target=new_once、prompt 禁带 maxHops，MSYS bash TZ 不生效用 date -u -d '+8 hours +15 seconds'（hop22 现算值 20261209T172556）；终端乱码加 PYTHONIOENCODING=utf-8；ops_grep.glob/ops_glob.pattern 为数组；过程产物落 $env:TEMP，前端图确认前禁删，须入会话+落禅道后再清理。

<!-- MEMORY_FIELDS
{
  "category": "开发任务链",
  "name": "story1546_fe_be_dev",
  "source_extraction_id": "44cb8394108745388700c8495aa462e2",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 3,
  "memory_type": "entities"
}
-->