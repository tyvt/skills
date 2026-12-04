# 需求1596业主委员会委员数三端改造
zhishu-estate-manage 工作区的业委会选举委员数三端改造需求，C 端聚焦两个勾选组件。

## 范围与代码
- 覆盖 zhishu-estate-manage 工作区的三端业委会选举委员数改造，C 端聚焦 StepChoose.vue 与 StepChooseGroup.vue。
- 两组件结构相同，原渲染 `detailInfo.min~max` 为「X~Y位候选人」，用 `chooseHint` 提示上下限、`validate()` toast 及 next 按钮逻辑；2026-12-03 后续修复中，分组模式 `minOptionNum` 为空经 `|| optionNum` 兜底成 4 导致「4~4」，改为 `optionNumRangeText`，无有效下限或下限≥上限只显示上限，正常区间显示 `min~max`，`getDetail` 用 `Number(minOptionNum)>0` 兼容 0/'0'/空值。
- 2026-12-02 两组件提示字号 10→14，移除「下一步」按钮 `:disabled` 与 `disableNext`；6 处目标编辑完成，每文件原有两处 `disableNext`（模板和定义），删除安全。
- 编译产物确认 size:14、无 `disableNext`，`groupRange` 仍在 `chooseHint:100` 使用；`elect/detail.vue` 仅设 `limit=optionNum`、读单字段，无 range 展示。
- `elect/form.vue` 用 `options.type` 区分分组/非分组，`options.id` 作 decisionId；`electType != '0'`（type=1）渲染 StepChoose 区间「3~5位候选人」。

## 构建与计划
- 2026-12-02 基线构建用 `GOMAXPROCS=1` exit 0；压缩上下文后由 `BASELINE_EXIT=0`、日志 `req1596-baseline-build4.log` 恢复状态，dist 于 15:49 刷新。
- 早期裸构建遇到 esbuild OOM（Windows pagefile/commit 耗尽，PeakUsage 20479/20420 MB，剩约 1.4 GB；DSH 测试框架 2.8 GB node 进程不可杀）；`GOMAXPROCS=1` 降低链接并发，内存压力降至 3676 MB。
- 四段式计划 `256434ad98d1.md` 通过 `plan_path`（非 `plan`）提交 `plan_review`，含 OOM 回退说明与 session ID `session-256434ad-98d1-458f-a865-5b1ac22a4b25`，84/100 通过；P1 建议为超限 toast 与仅新构建证据，未改已批准文件以保持哈希。
- 用户编辑前确认，frontmatter 更新 `approved_sha256/status/human_confirmed`；改后 `REBUILD_EXIT=0`，8194 nginx 服务正确 dist。
- 2026-12-03 后续修复基线构建与最终构建均 exit 0，dist 产物含新逻辑；用户要求打包后直接推送且自验，未截图。

## 验证与证据
- `GET /autonomy/AppDecision/{decisionId}` 在 `http://localhost:8194/api/v2.0/autonomy/AppDecision/2055125507187396608?` 检查；真实 API 需 token，故用 `network route --body` 注入 code 200 的 min/max 数据；`listLastDecisionOptionId` 401 触发登录跳转也需 mock。
- min=3/max=5 时提示「已选0/5位，至少还需选3名」「已选6/5位，最多可选5名」；MiniText 为 `font-size:12px` + `transform:scale(size/12)`，缓存绕过重载确认 `scale(14/12)`/`matrix(1.16667)`，旧缓存曾显示 10px。
- type=1 非分组表单「下一步」`disabled:null`，点击触发 toast「至少还需选3名」于 `uni-simple-toast__text`；截图 `req1596-c-nongroup-toast-20261202-161248.png` 保存并自检有效。
- 2026-12-02 早前 mock 截图 `req1596-c-end-range-20261202-152700.png`、`req1596-c-end-maxcheck-20261202-152900.png` 存于 `$env:TEMP` 且 `read_image` 自检通过。

## 交接与约束
- 成本达 1.07M 超过 1.0M 档触发硬交接；本链 P0 无跳数上限，hop26 完成，hop27 定于 2026-12-02 16:14:41。
- 交接文档 `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-hop26-20261202-1614.md`；早前 hop24 文档 `D:/plan/estate-manage/HANDOFF-CHAIN-需求1596-业委会选举委员数三端改造-hop24-20261202-1531.md`，hop25 已排期。
- 必需流程为基线构建、计划审批、编辑、重建、agent-browser mock 截图、验证门、用户确认；hop27 剩余 type=0 分组表单验证，需两张截图嵌入和用户确认才能过门。
- 2026-12-02 hop27 C 端验证门收尾：两张截图确认、不提交、清理 73 项产物；用户随后追加 G 端需求，G 端补全（hop28）见「需求1596业委会选举委员数三端改造」任务卡。
- 旧约束：除非用户改指令，否则不插数据库、不 commit、不 push、不回写禅道；C 端 hop27 验证后当时要求不提交并清理过程产物。2026-12-03 用户明确改为打包后直接推送并自验。

<!-- MEMORY_FIELDS
{
  "category": "requirement",
  "name": "requirement_1596",
  "source_extraction_id": "e3d7c3042d9847359dc84219cd871df8",
  "source_extraction_ids": [
    "78521360c9b14e5e9024be6b747bc9c8",
    "abfa94d4180c41ed8ac41594c7b18fb3"
  ],
  "version": 4,
  "memory_type": "entities"
}
-->