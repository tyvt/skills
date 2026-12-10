# xishan-owner-h5（实体记录）
无锡锡山业主/业委会决策 C 端 H5 项目，支持业委会选举与表决页面。

## Identity And Deployment
- Título da interface no navegador: Wuxi Xishan Owner Decision.
- Ambiente registrado: local, com status habilitado.
- Porta base do ambiente registrado: 8194.
- URL de frontend do registro de ambiente: http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com/.
- Gateway de backend do registro de ambiente: http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com.
- GitLab 仓库 `gitlab.zhi.com/zhi-wuxi-xishan-wuguan-fe/zhi0-mobile-shimin-h5-c-unlimited`，部署面板 key `xishan-owner-h5`，主分支 `main-feature-v2`。
- 本地工作副本 `D:\repository\无锡锡山业主决策H5`，本地地址 `http://localhost:8194/`；`D:/nginx/conf/env-sites/xishan-owner-h5-local.conf` 声明 project=xishan-owner-h5、env=local、port=8194、root `D:/repository/无锡锡山业主决策H5/dist`、网关 `http://unlimited.g.h5.admin.web.v2.product.unlimited.unlimited.test.zhi.com`。
- 本地 nginx 配置由 `gen_nginx_sites.ps1` 自动生成、禁止手改：Host 设为网关域名，清空 X-Forwarded-For（网关 WAF 拒绝 XFF=127.0.0.1），client_max_body_size 100m，静态资源 js/css/image/font/map/json/xlsx 设 expires 7d + Cache-Control: public。
- 本地 nginx 对 `/api/v2.0/`、`/api/v3.0/` 做身份 rewrite 保留前缀（去掉会 405），并代理 `/zhi2/`、`/zhi2-dev/`、`/zhi2-test/` 到上述网关。
- On 2026-12-09 browser verification: the default login route `pages/common/login` uses 灵犀 SDK auto-login and renders no interactive elements; account/password login is the separate route `pages/login/index` at `http://localhost:8194/#/pages/login/index`, whose snapshot showed phone=e2, password=e3, login button=e1. The stable agent-browser session for this worktree was `zsempty-11b603456a1d` (agent-browser 0.43.0) and the site returned HTTP 200.

## Repository And Build
- Seletor de login do registro de ambiente: #username.
- A senha não foi resolvida no registro de ambiente; nenhuma senha em texto simples foi incorporada.
- Credenciais de login foram armazenadas como referências de privacidade do OpenViking, não como valores inline.
- 独立仓库、无 submodule，含 `bun.lock`/`bunfig.toml`、`vite.config.ts`、`uno.config.ts`，使用 uni-app，无 ESLint 配置。
- `npm run build` 为主检查须 exit 0；package.json 脚本：`test` = `uni build -m test --outDir ./dist`，`build` = `uni build --outDir ./dist`。
- `uni` Vite v4.0.4 dev server 起在 `http://127.0.0.1:5199/`（区别于 nginx 8194）；`.env.test` 含脱敏 key `VITE_DEV_PHONE`、`VITE_DEV_PASSWORD`、`VITE_APP_API_BASE_URL`。
- In development mode `src/pages/login/index.vue` prefills phone/password from `VITE_DEV_PHONE`/`VITE_DEV_PASSWORD`, validates a mobile number and non-empty password, then calls `justLogin` POST `/security/ctAuth/justLogin` with `encryptPwd(form.password)`, stores `data.accessToken` via `userStore.setToken`, calls `getUserInfo`, and redirects to `/pages/index/home` (missing token rejects with "V2 token missing").

## 决策记录越权展示 Bug 与修复
- 2026-12-09 截图「我的决策」的「决策记录」列出他人（周正清、吴灵燕等），布局对应 `pages_ownerV2/decision/common/DecisionResult.vue`。
- `pages.json` 在 `pages_owner` 与 `pages_ownerV2` 下均注册 `decision/common/DecisionResult`、`decision/optional/DecisionResult`、`decision/sort/DecisionResult`（导航标题「我的决策」），另注册 `elect/DecisionResult`。
- `pages_ownerV2/decision/common/DecisionResult.vue` 顶卡用 `detailInfo.state/sign/lastDate`；`getDetail()` 调 `selectMaintainResult` 传 `decisionId`、`idNumber: userStore.idNumber`、`decisionRangeId`，顶卡取自 `data.decisionOptionResponseList[0]`。
- 该 V2 组件把 `data.decisionOptionResponseAllList` 映射为「决策记录」CardList：label 取 `decisionPlayerName`、value 取 `decisionOptionName`、remark 取 `createTime`；点击卡片跳 `/pages_ownerV2/decision/common/DecisionRecord?recordId=...`。
- `src/api/autonomy.ts` 的 `selectMaintainResult` 为 POST `/autonomy/AppDecision/getMaintainResult`，头 `Desensitize-Flag: "0"`，`showLoading: true`。
- 旧 `pages_owner/decision/common/DecisionResult.vue` 改调 `getVoteResultHistory`（传 `ownerVoteOpinCode`、`tableId`），用 `obligeeName`、`createTimeStamp` 映射 `voteRecords`。
- 2026-12-09 后端核查：`huishan` 分支无 `maskPlayerNames`；BUG #5508 姓名脱敏仅在 `yuanqu-wg`；huishan 经优化 35316（按房屋而非参与者查）有意包含其他业主记录。本次按用户要求不做脱敏，huishan 保持现状、不增删脱敏调用。
- 2026-12-09 确认为空 `decisionRangeId` 根因：`pages_ownerV2/decision/index.vue` 的 `onclick` 仅带 `id`、`decisionType`（无 `rangeId`）拼 DecisionResult URL，导致 `selectMaintainResult`/`getMaintainResult` 收到空 `decisionRangeId`。
- `src/utils/decisionRange.js` 定义 `pickRangeIdFromRow`（从 `rangeId`/`decisionRangeId`/`decisionRangeIds[0]` 取，null/''/'undefined' 视为无效）与 `resolveDecisionRangeId`（回退 `listDecisionRangeId({ decisionId })`，GET `/autonomy/AppDecision/listDecisionRangeId` 在 `src/api/autonomy.ts`）。
- 路由修复仅接入 `elect/`：`pages_ownerV2/elect/index.vue` 设 `rangeId: pickRangeIdFromRow(el)`，`pages_ownerV2/elect/DecisionResult.vue` 在 `selectMaintainResult` 前 await `resolveDecisionRangeId`（带 `detailSeq` 守卫）；`pages_ownerV2/decision/` 各变体仍直接传 `decisionRangeId: rangeId.value`，截图页修复不完整。
- 2026-12-09 查明"选举那边改过这个问题"/计划 E7"elect 路径已用 `utils/decisionRange.js` 兜底"指提交 `0775098`（完整 hash `0775098c5d05c9eb7b257a9edbaf7f57573e0dda`，2026-12-03 18:08:36 +0800，作者 ty `<example@example.com>`，H5 仓库 `无锡锡山业主决策H5`）：标题 `fix(ownerV2): 选举跳转补 rangeId，消除 URL 中 rangeId=undefined`，改 `src/utils/decisionRange.js`（新增 37 行）、`src/pages_ownerV2/elect/index.vue`、`elect/DecisionResult.vue`、`AgreementPage.vue`（共 4 文件 +63/-9）；这是"选举侧已补 rangeId 兜底、决策侧漏传"的对照点，即本次越权修复的根因参照。
- 提交者 ty 与本次 7418 后端三端修复（`38d71a9b`/`a417922`）为同一人。
- 易混淆的另一提交 `aa1371de`（完整 hash `aa1371de61591267d2099f876962858890ce6f57`，2026-12-01 11:00:47 +0800，作者 caoxinxing `<919512607@qq.com>`，子模块 `zhi2-autonomy`）：标题 `2986 【惠山物管】选项表决、多议题表决、业委会选举表决明细中表决结果通过权限控制`，是按角色白名单控制结果字段可见性、非按业主房屋范围自查；与本次越权问题机制不同，勿混用。
- 后端 `APPDecisionServiceImpl.selectOptionH5V2` 通过注释掉的 `decisionPlayerIdNumber` 过滤保留优化 35316 共业主可见；非 V2 `selectOptionH5`（422-443 行）按 decisionId + decisionRangeId 查 DecisionPlayer。
- 2026-12-09 范围过滤代码事实：`DecisionView`（类声明 :19，无继承）仅一个 `decisionRangeId: Long` (:124)；`DecisionResponse extends BaseEntity` (:25) 有 `decisionRangeIds` 列表（`DecisionResponse.java:146`）；mapper XML parameterType `com.zhishu.autonomy.decisionResponse.domain.DecisionResponse` (:67)，`DecisionResponseMapper.xml:140-145` 支持 `decision_id` 过滤、`:155-161` 支持 `decision_range_id IN (...)`，故须在 DecisionResponse 上显式 set `decisionRangeIds`（无继承映射）。
- `APPDecisionServiceImpl.java:1191` huishan `getMaintainResult` 无自查、直接调 `selectOptionH5/V2`；`:632-648` huishan V2 的 `decisionPlayerIdNumber` 过滤被注释、`decisionRangeId` 仅前端传值时才设置。`DecisionPlayerServiceImpl.java:52-58` 有 `listByIdNumberAndDecisionId(idNumber, decisionId)` 本地查参与者（含 `decisionRangeId`）。`APPDecisionServiceImpl.java:1178-1206` huishan `listDecisionRangeId` 可按登录人房屋自查范围（远程房屋服务+实名校验）。
- 2026-12-09 批准方案：后端按登录人+房屋自查 `decisionRangeIds` 覆盖前端 rangeId 作为 `selectOptionH5/V2` 过滤，空/异常 fail-closed 返回空；登录人取 `SecurityUtils.getCtUserLoginInfo().getIdNumber()`，加密沿用 V2 `finalCtUserIdNumber`（`encryptionService.isEncryptionEnabled()` 时 SM4 加密+大写）；用 `listByIdNumberAndDecisionId(证件号, decisionId)` 查参与者取 `decisionRangeId` 去重成 `List<Long>`；`DecisionView.java` 新增 `List<Long> decisionRangeIds` 内部承载字段；查询前显式 `DecisionResponse.setDecisionRangeIds(myRangeIds)` 覆盖前端值并移除注释掉的 `decisionPlayerIdNumber` 死码。
- 范围解析口径（写码前核对一次、写死单一路径）：先确认 huishan `t_decision_player.id_number` 与登录 `getIdNumber()` 明文/SM4 是否一致——一致用本地 `listByIdNumberAndDecisionId`（`DecisionPlayerServiceImpl.java:52-58`，无远程依赖）；不一致用 `listDecisionRangeId`（`APPDecisionServiceImpl.java:1178-1206`，走 `listMyHouseIds`+`selectRangeIdByDecisionIdsAndHouseIds`，含实名校验）。不留「能否命中」模糊判据；null/空/异常统一 fail-closed 不降级全量。
- Em 2026-12-09, o front-end não foi alterado porque a filtragem pelo back-end tornou o `rangeId` opcional; o alvo era o submódulo zhi2-autonomy `develop/v2.6.2-huishan`, envolvendo `APPDecisionServiceImpl.java` e `DecisionView.java`. Naquele momento não havia worktree local para huishan, o checkout era `develop/v2.6.2-yuanqu-wg` com dirty=4, e commit/push aguardavam confirmação; depois zhi2-autonomy foi mudado para `develop/v2.6.2` (`38d71a9b`).
- 验证计划：编译 `mvn -pl zhi2-autonomy-server -am compile -DskipTests`（huishan worktree 内），>30s 走后台 + task-watchdog 心跳；`APPDecisionServiceImplTest` 新增 A/B 用户范围隔离、多 range 合并、空范围 fail-closed、自查异常 fail-closed 用例，mock mapper 断言传 `decisionRangeIds` 而非仅 decisionId；入口回归 common/optional/sort/elect 四类共用 `getMaintainResult` 均走自查；逻辑验收同一 decisionId 下 A 仅见本房屋 range 记录、自查为空则列表为空；未执行真实环境接口联调/agent-browser 实机验证（待部署，纯后端改动无前端 UI 产物）。

## Change History
- 测试环境房屋列表由 `getHouse`/`listHouse` 改用 `getMyHouseList`（用户选推荐方案 `test_env_house_list`）；评审要求 `getMyHouseList` 的 `rows/total` 映射、`identityType:1`/`identityStatus:2` 参数、强制 e2e 抓包或 mock 兜底；`src/pages/index/house.vue` 于 2026-12-07 更新。
- 计划 `D:\plan\无锡锡山业主决策H5\18f94346a6f5.md` 经两轮评审（78/100、82/100）后确认实施。
- 2026-12-03 工作区在 `main-feature-v2` 起步干净；修复 commit `ca136bf` 推送到 `origin/main-feature-v2`（`2327916..ca136bf`）。
- 2026-12-03 “4~4” 显示修复 commit `5a2d233` 推送到 `main-feature-v2`；基线与修复后 `npm run build` 通过、dist 含新逻辑，但用户选择自行验证故未截图。
- 2026-12-09 越权展示修复计划 `D:\plan\无锡锡山业主决策H5\f54a5c75601f.md` 曾两轮被 plan_review 退回（58/100、76/100，P0 为缺自查范围 SQL 过滤、缺 maskPlayerNames 步骤验证），现已人工确认批准：status=approved、approved_version=3、human_confirmed=true、risk=low、approved_sha256=`209e9eb09a5777299577862bb8a72499a02a24eace30b86de225e5c08c19e6d6`。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "xishan_owner_h5",
  "source_extraction_id": "93a5c4562b304dafa720e68647f1faa5",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "version": 15,
  "memory_type": "entities"
}
-->