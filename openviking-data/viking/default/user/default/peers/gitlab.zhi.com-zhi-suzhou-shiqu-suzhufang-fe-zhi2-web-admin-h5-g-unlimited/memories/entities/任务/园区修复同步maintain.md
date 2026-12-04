# 园区修复同步 maintain 任务
2026-12-03 园区公共收益项目 11-25 迁移后的 bugfix 同步到苏住房 `-maintain` 分支的链路任务（chain_id=`园区修复同步maintain`）；hop1–hop4 完成早期回写与迁移方案，hop5–hop6 落地 6 项 content 后于 2026-12-03 永久跳过 7135 并终止链路、不排下一跳（详见实体「Yuanqu Maintain Sync Chain」）。

## 任务口径与规则
- 目标：把园区改过的 Bug 在 `-maintain` 同步后标记为解决；用户口径为免浏览器验证、以「代码修复证据」为唯一判据，按原话「同步过来之后标记为解决」执行。
- 候选提交在园区 `zhi2-web-admin` 子模块而非主仓；三个 Bug 与候选提交标题吻合：7202↔6865、7217↔6896、7213↔6387/5571。
- 交接文档第 27 行写 `maxHops=10`，但排程 prompt 与 AGENTS.md P0 均禁带 maxHops、不设最大跳数；冲突时以 AGENTS.md 为准，只看第 4 节未完成项清零；skill 模板默认 maxHops 同样让位。

## 已完成（不重跑）
- 子模块已切 `-maintain`；7201 已回写 resolved；20 个 11-25 后 bugfix 已 cherry-pick；`npm run build` EXIT=0。hop2 纯核对+决策+交接（未动代码/禅道/build，成本 156k、reasoning-watchdog 告警触发交接，处于步骤边界无进行中提交/构建），交接文档 `...hop2-20261203-1130.md` 于 2026-12-03 11:32:06 接续。
- hop3 文档 `...hop3-20261203-1135.md` 固化 4 项决策，新会话 `session-6936b54e...` 于 11:36:11 接续；cherry-pick `03ea65271`→`9a6236440`（7202/6865 字段名，无冲突）、`db6e2755a`→`6d41333d3`（7217/6896，后者在 `OpeningBuildingDialog.vue:77-89` 冲突：HEAD 无 `defaultQuery`/`elevatorFilterLayout` 定义且 157/470/484 行已引用，保留园区侧定义消标记后 `--continue` 到干净态）。
- hop3 验证：`npm run build` EXIT=0、version.json gitHash=`6d41333d3`=HEAD（分支 `-maintain`），两改动文件 ESLint EXIT=0；禅道回写 7202/7213/7217 同事务 3×UPDATE+3×INSERT（zt_action 14 列），resolved/fixed、resolvedBy=tiany、assignedTo 回 openedBy（zszhangguojian；product=17/project=259/execution=260），comment 含提交号+修复点+build 证据，commit→close。
- hop3 提交推送：子模块 `-maintain` 远程 `6d41333d3`；父仓（`story1558` 分支）gitlink `80530bde`→`6d41333d3`、commit `9660332`、远程 `9660332f`，两端 ls-remote 一致；已清理本次 `.task-state/` 2 个 build 产物（保留历史 bug7097 产物）。
- hop4 交付 11 冲突项手工迁移方案（只给方案不改代码）：在 `-maintain` HEAD `6d41333d3` 用 `git merge-tree --write-tree --merge-base=<sha>^ HEAD <sha>` 只读复现每个 cherry-pick 冲突、提取冲突两侧+HEAD 行号锚点；未改工作树/未 cherry-pick/未回写禅道/未 build。方案文档 `D:/plan/苏住房G/园区修复同步maintain-11冲突项手工迁移方案-20261203.md`；逐项方案详见实体「园区修复11冲突项迁移方案」。

## 核对结论（hop2 决策依据）
- 7202/7217/7213 的园区修复提交都在 11-25 前，不在 hop1「cherry-pick 11-25 后 bugfix」范围，`-maintain` 原无对应修复代码，与用户「应该都是修复过的」预期不符。
- 7202：园区 `03ea65271`（bugfix 6865，11-23）把 `owner/index.vue`「房屋坐落」改为「物业管理区域坐落」；`-maintain` 仍是「房屋坐落」、git log --grep=6865 无命中→原未同步（hop3 已 cherry-pick）。
- 7217：园区 `db6e2755a`（bugfix 6896，11-24）给 `OpeningBuildingDialog.vue` 加 `defaultQuery()/resetQuery` 修复；`-maintain` grep 三符号全空→原未同步（hop3 已 cherry-pick）。
- 7213：症状「楼幢未显示」；已同步的 `1e30fff66`（5571）修的是 `formatHousePosition.js`「房屋坐落」拼接、非楼幢。6387(`a48a281a8`，11-10) 的 4 处修复特征在 `-maintain` 的 `ScopeSelectDialog.vue` 全部存在（`String(dictValue)===String(purpose)` 223 行、应交金额 el-col `v-if` 68 行、`dialog-box` 的 `max-height:100%/min-height:0` 673-674 行、`--zs-dialog-viewport-height` 662 行）→内容已落地（虽 git log --grep=6387 无独立提交）；楼幢列 `prop:'constructionNo'` 305 行存在；但「楼幢未显示」在 6387/5571 diff 无直接对应修改，无专门修复直接证据。

## 用户决策与最终收口
- 决策① 7202/7217 先补 cherry-pick 到 `-maintain` 再标 resolved（取代「暂不能标」口径）、② 7213 按已修复标 resolved、④ 提交并推送 20 个本地 cherry-pick——均 hop3 已完成；hop3 成本 174k 严重超预算、reasoning-watchdog 多次告警，按交接机制把 11 冲突项大探索交接 hop4，hop4 只读复现完成并交付。
- 决策③ 11 个冲突跳过的 bugfix 逐条给手工迁移方案（只给方案不改代码）：7173/7135/7137/7056/物业分页抖动/7003×2/7001/7007/6980/6984——hop4 已交付。
- hop4 交接文档 `HANDOFF-CHAIN-园区修复同步maintain-hop4-20261203-1146.md` 已落盘；排程 `schedule-a305...` 于 11:44:53 投递执行；其余今天新建 Bug 未逐个排查，若执行迁移需另起代码改动流程（计划→plan_review→人工确认→验证门→禅道回写）。
- hop5/hop6 落地 6 项 content（7173/7056/7003A/B/7001/6984），commit `a06de42e0` 已推送、禅道回写、build/eslint 通过；用户裁定永久跳过 7135：不范围扩展、不新增 `listGbDeviceListPayerAccounts` API/出款账户 UI、不回写禅道 7135（`-maintain` 缺依赖 API 且超出 approved「只改 .vue」计划边界）。
- 完成口径书面修正为「6 项 content 落地 + 7135 永久跳过」；hop6 交接文档末尾追加「hop6 裁定与链路终止」节、§4 待决项清零、链路终止无下一跳排程（现有 3 个 active 排程：交易数据同步/禅道工时/早间复盘，均与本链无关）；hop6 无代码改动、无提交推送、无禅道操作、无过程产物，approved 计划正文未改。


<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "园区修复同步maintain",
  "source_extraction_id": "9343f9e4e79b48268b8de93002039e1e",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 5,
  "memory_type": "entities"
}
-->