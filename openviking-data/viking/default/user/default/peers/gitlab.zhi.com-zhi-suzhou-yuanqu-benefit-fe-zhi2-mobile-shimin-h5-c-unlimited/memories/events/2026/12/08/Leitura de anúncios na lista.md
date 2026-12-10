# Leitura de anúncios na lista（记录）
Diante de tabela e interface de leitura já implementadas no backend mas não enviadas e do frontend ainda sem consumo de readFlag, o plano propôs implementar leitura/não leitura somente em src/pages_common/announcement/index.vue: mapear readFlag/msgId no getList, exibir ponto vermelho localmente, filtrar status de leitura e chamar POST /property/msg/read para marcar vários itens ou um item clicado como lido; NoticeList é compartilhado por seis páginas e não deve ser alterado; src/api/property.js deve adicionar announcementRead(msgIds).
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...[Notice: revision=cce61890886cfbf5e8a64cd80a38ca65c3580b2dcfc7173976296640c583c9f9; bytes=6413.]
15 | 预算/决算维修资金使用公示挂在维修项目上，后端推送公告未写 msgUrl，C 端只能进通用公告详情；按 99676 需按当前用户关联项目查可选申请，多条弹窗选择后跳详情对应预算/决算 tab。同时禅道 106206 要求公示公告列表增加已读未读设计；后端已读表/接口已落地未提交，前端尚未消费 readFlag。
16 |
17 | ## 二、现状与证据
18 | - E1 `zhi2-autonomy/.../PublicityMaintenanceCallBackServiceImpl.java:72-79,93-98`：仅概算(15)写 `/pages_sinking_fund/detail?applyId=<relBusinessCode>&stage=G`；预算(1)/决算(3) 返回 null 不写 msgUrl。
19 | - E2 `zhi2-autonomy-api/.../PublicityCallBackBeanType.java:17,19,31`：预算=1、决算=3、概算=15，beanName 同为 `publicityMaintenanceCallbackService`。
20 | - E3 `zhi2-maintenance/.../MaintenanceApplyController.java:48-54`：G 端 `GET /listProjectApply?id=<projectId>&keyWord=` 返回 `PageResult<MaintenanceApply>`，C 端无同类接口。
21 | - E4 `zhi2-autonomy/.../PublicityOwnerController.java:25-35`：`/v2.0/autonomy/publicity/owner/detail` 为 C 端公示聚合接口，可作新接口落点。
22 | - E5 `园区V2H5/src/pages_sinking_fund/api.js:22-49,221-226`：前端阶段码 G/Y/J（预算=Y、决算=J），`selectMaintenanceApplyPage` 按 houseId 查申请，无 projectId 查询。
23 | - E6 `src/pages_sinking_fund/detail.vue:238-244` 已支持 `applyId + stage` 三 tab；`apply-list.vue:47-62` 无 projectId/stage 入参。
24 | - E7 `src/utils/announcement.js:27-30`、`src/pages_common/message/index.vue:193-218`：含 `/pages_sinking_fund/` 的 msgUrl 原样透传，跳转入口无需改造。
25 | - E8 `园区物管2.0/zhi2-web-admin/src/views/home/index.vue:353-357`、`msg/msg/index.vue:123-129`：G 端仅 msgType=6 用 msgUrl；本推送 msgType=1，G 端前端零改动。
26 | - E9 快照：前端 dev-v2 @1f57f69（干净）；zhi2-autonomy DETACHED @40e9e956；zhi2-maintenance develop/v2.6.2-huishan；zhi2-property develop/v2.6.2-yuanqu-wg（已读表改动未提交，本次纳入交付：编译验证后随前端一起提交，分支维持 yuanqu-wg，不重复写业务代码）。
27 | - E10 `zhi2-property/.../MsgController.java:43-69`：`/page` 返回 `AnnouncementVo`、`POST /read` 接受 `List<Long> msgIds`；`MsgServiceImpl.java:144-158` 回填 readFlag，:164-193 幂等标记已读。
28 | - E11 `src/pages_common/announcement/index.vue:7-8,61-92`：公告列表用公共 `NoticeList`、getList 映射无 readFlag；`src/components/NoticeList.vue` 被 6 处页面共用，禁止改公共组件，红点/已读样式只在 announcement/index.vue 局部实现。
29 | - E12 `zhi2-autonomy/.../PublicityApiImpl.java:52-73`：维修资金三阶段公示 relBusinessCode 2021 年后已不等于维修项目编号（实测按 code 13 条、按 id 2432 条），必须按 relBusinessId 关联 → 预算/决算 msgUrl 的 projectId 必须取 `publicityInfo.getRelBusinessId()`，不能用 relBusinessCode；概算仍用 relBusinessCode 作申请编号，保持原样。
30 |
31 | ## 三、实施方案
32 | | 步骤 | 落点文件:函数 | 改动 | 验证 |
33 | |---|---|---|---|
34 | | 1 | 后端 `zhi2-autonomy` 切 `develop/v2.6.2-yuanqu-wg`（基于 origin 建本地分支） | 建立实施分支落点；不触碰 zhi2-property 未提交改动与 dev-v0 stash | git branch/status |
35 | | 2 | `PublicityMaintenanceCallBackServiceImpl.java:75-79,93-98` | 预算(1)→Y、决算(3)→J；概算 URL 逐字不变；预算/决算 msgUrl=`/pages_sinking_fund/apply-list?projectId=<relBusinessId>&stage=Y|J`（E12：relBusinessCode 2021 年后非项目ID）；relBusinessId 空时不写 URL；msgType/displayLocation 不动 | 后端编译 + 推送日志 |
36 | | 3 | `PublicityOwnerController`/`PublicityOwnerServiceImpl` | 新增按项目+用户查可选维修申请接口，仿 listProjectApply，返回申请编号/名称/对象类别/名称；projectId 校验当前用户所属小区/项目 dept 范围（复用 `listComplexCommunitySubdistrictByUserId` 思路），无权/空 projectId 返回空列表不报错，不泄露非本人项目申请 | 接口冒烟（本人/无权/空值） |
37 | | 4 | `src/pages_sinking_fund/api.js` | 新增按 projectId 查申请方法；保留原 houseId 列表；阶段码继续用 Y/J | build |
38 | | 5 | `src/pages_sinking_fund/apply-list.vue` | 接收 projectId+stage；有 projectId 走新接口（多条弹窗选择、单条直跳），无则维持原 houseId 列表；确认后跳 `detail?applyId=<申请编号>&stage=<Y\\|J>` | build + agent-browser |
39 | | 6 | `src/pages_common/announcement/index.vue` | getList 映射 readFlag/msgId；列表局部渲染（不改公共 NoticeList）实现未读红点；已读状态筛选；批量标记已读调 `POST /property/msg/read`；点击条目单条标记已读 | build + agent-browser |
40 | | 7 | `src/api/property.js` | 新增 announcementRead(msgIds) 调 `/property/msg/read` | build |
[Notice: 1 rendered line(s) use reversible escapes; ops_edit_file matches oldText as raw bytes first, then as this displayed form decoded....

<!-- MEMORY_FIELDS
{
  "event_name": "Leitura de anúncios na lista",
  "goal": "Mostrar leitura de anúncios",
  "summary": "Diante de tabela e interface de leitura já implementadas no backend mas não enviadas e do frontend ainda sem consumo de readFlag, o plano propôs implementar leitura/não leitura somente em src/pages_common/announcement/index.vue: mapear readFlag/msgId no getList, exibir ponto vermelho localmente, filtrar status de leitura e chamar POST /property/msg/read para marcar vários itens ou um item clicado como lido; NoticeList é compartilhado por seis páginas e não deve ser alterado; src/api/property.js deve adicionar announcementRead(msgIds).",
  "ranges": "24-52",
  "source_extraction_id": "802d27e90a3e452c9a7c39904e8d4cc1",
  "version": 1,
  "memory_type": "events"
}
-->