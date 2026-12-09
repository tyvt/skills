# story1546-fe-be-dev 前后端开发链
The story1546 front-end/back-end development chain for the Suzhou Real Estate Detection V3 backend repository is currently at hop35.

## 基本信息
- The chain identifier is `chain_id=story1546-fe-be-dev`, the current hop is `hop=35`, and maxHops is unset (AGENTS.md P0).
- 原始目标是同步开始前后端开发；完成判定为后端编译通过、前端十二页经验证门通过并完成相关接口联调。

## 代码位置
- 后端主仓当前工作目录为 `D:/repository/苏州市房地产检测V3后端仓库`；改动在 worktree `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend`。
- 前端新仓为 `D:/repository/苏州市区租赁一件事H5`，git init 未提交；前端操作使用绝对路径。
- 前端关键文件包括 `src/pages.json`、`src/pages/leaseContract/*.vue`、`index.html`、`src/App.vue`、`src/api/request.js`；`index.html` 的 G1 勿重注，`App.vue` 的 G2 勿重做；nginx 根目录为 `dist/build/h5`。

## 页面与路由
- 全部页面为 index、selectIdentity、propertyVerify、stepHouseInfo、stepLeaser、stepTenantry、stepAnnex、detailLeaser、detailTenantry、certificate、addPersonInfo、repeatRecord。
- 哈希路由格式为 `http://127.0.0.1:8202/#/pages/leaseContract/<page>`。
- 设计稿根目录为 `C:/Users/Administrator/Downloads/C端租赁/C端租赁/{1,2,3,4,5,_1.._12}/code.html`，可用 URL 编码后的 `file://` 直接渲染对比；设计稿 body 从行号 150 起。

## 验证与部署
- 部署端口为 8202；前端地址为 `http://localhost:8202/`；C 端后端自 hop34 起直连 `http://127.0.0.1:9213`（原 8080 网关把 `/leaseContract/c/*` 当静态资源返回 404）；禁止绕过面板直改 nginx。
- 增量返工计划文件为 `D:/plan/苏州市房地产检测V3后端仓库/session-b77071f3-9e4c-4487-9180-0e198721c3c4.md`，状态为 approved+human_confirmed，sha 为 `465a6a91f167144571274f3b97d460b40461d7463e295d165457e181fec9c40b` v1。

## 当前状态（hop35）
- hop35 已证伪「token 卡点」：3.1–3.11 无需 token，直连 9213 即可；真正阻塞是达梦表 `t_lease_contract` 缺 `APPLICANT_TYPE` 列，致 3.3/3.5/3.10 返回 500。
- 接口实测：3.1/3.6/3.9=200；3.2/3.4/3.7/3.8/3.11=400（空 payload 的业务校验，非缺陷）；3.3/3.5/3.10=500（DB 缺列，待修）；服务 9213/8080/8202/8848 全存活。
- 当前待办：P0 用 DBX 只读查列确认缺列 → 用户确认后补列/修映射 → 真实合同 id 重测到 200；P1 真实 payload 串跑 3.1–3.11；P2 C 端 mine 深化 + 提交 + 回写禅道附图。

<!-- MEMORY_FIELDS
{
  "category": "开发链",
  "name": "story1546_fe_be_dev",
  "source_extraction_id": "483fa8a267de4c54b69473b2d6b74fa2",
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "version": 4,
  "memory_type": "entities"
}
-->