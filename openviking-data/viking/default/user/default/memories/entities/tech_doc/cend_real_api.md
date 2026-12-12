# cend-real-api-all-pages 交接链
苏州市区租赁一件事H5 取消 Mock、全页对接 Story1546 真实接口的成本交接任务链，2026-12-11 到 hop7 已落地本地提交（537ae49）。

## 目标与判定
- 原始目标逐字：「取消Mock状态，所有页面都对接真实接口」「对照 Story1546 后端接口定义，补齐各页面真实数据对接方案」。
- 验收＝build:h5 通过 + agent-browser 证据 + 无硬编码 demo 文案 + 用户确认后才提交推送；本链非禅道单无回写。
- chain_id=cend-real-api-all-pages，hop=6/后续 hop7 已提交，maxHops=10；第4节未完成非空且 hop<10 则继续，hop≥10 或第4节空才终止；AGENTS.md 称无 maxHops，本次按「文档与上下文冲突以文档为准」遵循交接文档的 maxHops=10。
- 2026-12-11 计划审核 PASS：82/100、0 P0、审核模型 workbuddy/hy4flash-free；approved_sha256=68df9d2b099dfe99548c251683463aa2e6b3f7a04b46e526d82a8afdf48f7013，approved_version=1，verdict=pass；用户确认实施（confirm_plan=确认实施）并回填计划 frontmatter，正文未改故 sha256 不变。
- 2026-12-11 基线构建通过（uni build -p h5，编译器 5.38 vue3，DONE Build complete）；Windows 上 npm 是 .cmd，需按正确方式启动构建。

## 关键技术事实
- 网关 9213（非 8080）；注册表真实 key=suzhou-lease-h5（中文名是 alias）；gen_nginx_sites.ps1 须用 pwsh 7 跑，PS5.1 中文乱码崩语法。
- 后端字段 config 用 appendixConfigCode/appendixConfigId；busCode=zlhtba；必传 config code=zlhtba_djbasqs；token header=Authorization: [REDACTED] 从 identity store 取，勿再 clarify-first。
- 请求体：detail/verificationInfo/certificate body 用 {id}，submit 用 {id,busCode?,path?,submitTittle?}，list/CRUD 用 leaseContractId，buildLeaseSavePayload 用 applicantType。
- 上传返回 appendixId（非 id）；配置查询 listByBusCode 入参裸 JSON 字符串如 "zlhtba"，返回含 appendixConfigId；上传入参 busId/appendixConfigId/busCode 三个 @NotBlank，/upload 需登录，/uploadAnonymous 免登录需网关白名单。
- 附件页使用 hash 路由 `http://127.0.0.1:8202/#/pages/leaseContract/stepAnnex`；直接访问 `/pages/leaseContract/stepAnnex` 会回退到首页。

## 进度与验证
- P0 阻断已确认、模板改造进行中：stepAnnex.vue 模板 7 个文件项硬编码静态 DOM（159/179/199/223/233/255/265 行），choose()/removeFile() 无 @click 绑定，点击“继续上传”无 toast。
- 模板改造进度：removeFile 改为 splice 数组+同步 store；房产证(files[0])、身份证正面(files[1])、身份证反面(files[2]) 已转 v-for+上传按钮，住房租赁合同(files[3]) 进行中；改模板须先补增量计划→plan_review（orchestrate op=plan_review）→用户确认→回填 approved_sha256（dsh-plan-gate 硬门）。
- P1 已核查：删除按 path 同步已证（attachment.addFiles({path,id}) line 55 存 path）；实机入口需上游 seed draft.leaseContractId（draft.js:6，choose() 依赖）；验证需补上传失败/空列表/重复点击删除场景。
- hop5 已完成勿重跑：request.js 加 authHeader/uploadFile、新建 appendix.js、stepAnnex.vue:25-66 的 choose 逻辑、nginx/注册表 9213、build 通过；截图 leaseh5-annex-upload-20261211-153702.png 自检有效但显示硬编码假文件，不能作通过证据。
- 结果：2026-12-11 hop7 已落地本地提交 537ae49（20 文件、仅提交不推送，本仓无 origin）；agent-browser 5 上传按钮/0 假文件、截图、用户确认门均过；端到端真上传（真实 id 2109628820558536706）因 loginByTicket 后续返回 null 的环境约束未做，属环境非代码缺陷；详见事件「取消Mock改动本地提交」。

## 已知坑
- 勿整页读 483 行 Vue（stepAnnex.vue 实为 280 行），grep 行号 + offset 局部读；静态文案复查 pattern 曾漏检 .jpg/.pdf 文件名。
- nginx conf 标 AUTO-GENERATED 手改会被覆盖，须同步改 gen 脚本模板+注册表；注册表 upsert 须带全字段否则 NOT NULL 报错。
- 编排器 op:full 列入黑名单（hop4 起连续失败），dsh-explore 在该链不可用；点击上传无 toast 根因＝模板无 @click，勿重复改 script。
- 2026-12-11 15:54:45 浏览器全页截图显示附件提交页 5 个上传按钮、零伪造/硬编码文件名，助手判定 UI 层通过验证（见事件「附件页硬编码文件名清理验证」）。
- 2026-12-11 实机快照曾发现附件页硬编码文件名房产证.jpg、身份证正面.jpg、身份证反面.jpg、合同第1页.jpg、合同第2页.jpg、补充协议.pdf、物业交割单.jpg，源码与构建产物均命中，后经 UI 验证在界面层清零。


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "cend_real_api",
  "source_extraction_id": "00fad1fdcfb44f689038cab0ff901751",
  "version": 5,
  "memory_type": "entities"
}
-->