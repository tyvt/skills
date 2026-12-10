# C端租赁一件事H5（story1546）
story1546 C 端租赁前后端同步任务的前端新仓与 12 页 H5；后端分支 feature/story1546-cend，链路 chain_id=story1546-fe-be-dev 现 hop=20。

## 目标与决策
- 原始目标：同步开始前后端开发；验收=后端 7 项编译通过、前端 12 页经验证门截图 100% 还原设计稿、3.1–3.11 接口联调。
- 四项确认（不可推翻）：scope=前后端同步；后端分支 feature/story1546-cend 基于 dev HEAD 3fa8caf0a1ef；applicantType 先查库；SSO 先 mock 后补。
- 5 项定稿：产权核验可暂存 / C 端接口单独实现 / 房源回填用外部产权接口 / 新增 applicantType / 苏服办仅个人（_9 单位页不实现）。已否决：单位承租/出租、统一社会信用代码、房屋归属发起人校验、企业档案分支、管理端接口改动。
- 2026-12-09 返工：用户判前端验证门不通过（「UI和设计稿差异太大」），要求全 12 页按设计稿代码 100% 还原并截图对比相似度；骨架方案已否决。

## 路径与契约
- 后端 worktree：D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend（不在主 worktree 改 Java）；前端新仓：D:/repository/苏州市区租赁一件事H5（git init 未提交，前端操作用绝对路径）。
- index.html 156 行（title=苏州市区租赁一件事）；G1 已完成勿重注：head 第 6 行后注入设计稿 1/code.html:5-148 共 144 行 tailwind CDN（含 forms/container-queries）+共享 config+Google Fonts+inline material-icons CSS，对齐 body 基础类，有守卫；App.vue 约 20 行，G2 已完成勿重做：清空自写 scss，仅留 .app-root{display:block} 与 <view class="app-root"><slot/></view>。
- 设计稿根 C:\Users\Administrator\Downloads\C端租赁\C端租赁；文本 temp/story1546-design-text.txt；17 份 code.html config 一致 cfghash=4c5fbc517543。
- 前端契约 src/api/leaseContract.js（9 方法+lessee/lessor/coOwner 对应 3.1–3.11）、src/stores/{identity,draft,attachment}.js（identity state=applicantType/token/userId/userName）。
- 技术栈：uni-app 3.0.0-5030920261208002(vue3)、vite 5.2.8、vue 3.4.21、pinia 2.0.36、uni-ui 1.5.12、sass 1.109.0、Node v22.23.2。部署面板 suzhou-lease-h5/local port 8202 已注册（nginx -t OK+reload、HTTP 200，hop5）。

## 路由与移植状态
- 12 路由↔设计稿：index←_1、selectIdentity←_11、propertyVerify←1/_2、stepHouseInfo←2、stepLeaser←3、stepTenantry←4、stepAnnex←5、detailLeaser←_3、detailTenantry←_4/_5、certificate←_7、addPersonInfo←_8、repeatRecord←_10；_6=提交成功弹窗、_12=暂存确认弹窗（内联）、_9 单位页不实现。
- 2026-12-09 核验 12 路由/12 vue 一一对应（修正文档 17 页/13 vue 口径）。
- hop9 build:h5 EXIT=0（job bash-b1fe735508a34455）为改后基线；hop11 状态核对：12 页原为语义骨架、showSave ref 原仅 propertyVerify.vue 有；hop12 P1 propertyVerify.vue 移植落盘（template 23–132 行按设计稿整段移植、script 保留、作后续 11 页样板）；P2–P12 未完成，从第 2 页起，移植后须重跑 build。
- 移植方法：逐页替换 template 保留 <script setup>、设计稿 config/script 不取、Tailwind 类原样、body :150 起、_7≈402KB 禁整读用 offset/limit；三处 Vue 化=单根 `<view>`、onclick→`@click` showSave、`<a href>`→navigateTo/redirectTo，modal 用 v-if 勿留 hidden，form v-model 按原 script 字段。
- 2026-12-09 P2（stepHouseInfo，设计稿2）准备中：改用可复用 transform 脚本按每页 config 系统批量移植（不再逐页手读 11 页）；设计稿各页 body 已抽到 temp/story1546-design-body/{N}.html（去 data-* 噪声，仍含内联 <script> 须再剥，只取可视 markup）；已盘点各页 input/onclick/link 以精确接 v-model 与导航。

## 验证与技术坑
- 验证门（P0）：逐页 build:h5（EXIT=0）→ agent-browser 逐页 8202 截图落 $env:TEMP → read_image 自检 → 拼图 present+同条正文正斜杠绝对路径内嵌 → ask_user_question 确认 100% 还原；确认前禁提交/推送/回写，确认即默认提交推送+回写禅道附图（禅道任务免二次问），最后清产物。
- 联调（注入 VITE_BASE_API，3.1–3.11 实测）属验证门后未完成；增量计划 approved+human_confirmed（approved_sha256=465a6a91f167144571274f3b97d460b40461d7463e295d165457e181fec9c40b v1），代码落地前先 todo_write。
- 后端编译必 JDK21+清 target：export JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0，rm -rf zhi3-presale/target 再 mvn -pl zhi3-presale compile（默认 JDK8 必失败）。
- uni-push overrides=8001 勿降主版本；uni.scss 禁 import；easycom 已在 pages.json；agent-browser 原生 exe D:/nvm/nodejs/node_modules/agent-browser/bin/agent-browser-win32-x64.exe 多命令同 shell 串行。
- 达梦 USER_COL_COMMENTS 无 DATA_TYPE（查列用 USER_TAB_COLUMNS）；master.xml 新增脚本自加 changeSet+columnExists 守卫；_review.json 与 RegulatorProjectBuildMapper.xml 前序产物勿动；PYTHONIOENCODING=utf-8；ops_grep glob 是数组。
- 2026-12-09 移动视口对比完成：12 页布局均还原设计稿、默认栏生效、main 无错位；用户两次判验证门不通过（「仍不通过，需返工」），唯一真实缺陷为 stepHouseInfo/stepLeaser 的 v-model 字面量外露（模板移植缺陷，非视口问题）；根因=stepHouseInfo.vue:91/95（form.coOwners[0].name、form.coOwners[0].idNo）、stepLeaser.vue:75/81/104/130/134（form.signDate、form.startDate、form.rent、form.area、form.remark）共 7 处 v-model 写在 <input ...> 闭合标签后成文本节点，须移入标签内作属性。
- 2026-12-09 会话成本 191k 超 150k 阈值，按链路规则交接 hop20；下跳直接修 7 处并重验，勿重复诊断。
- Em 2026-12-10, o plano de incremento foi revisado (verdict=pass, score 96, plan_sha256 97d5648dfb9414a103c8956d0cd1e1c075d469a3400bc9b9e55c3cab918dbf91, v1, modelo workbuddy/hy4flash-free), confirmado pelo usuário ("确认实施") e marcado como aprovado; a correção de linha única foi aplicada em stepHouseInfo.vue e o build de verificação passou. O plano de verificação deve explicitar e2e e ui_screenshot e incluir regressão da alternância sim→não→sim quanto a valor e editabilidade do campo.

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "C端租赁一件事H5",
  "source_extraction_id": "a58cdcc23ce944f0a26713e60db22a59",
  "version": 11,
  "memory_type": "entities"
}
-->