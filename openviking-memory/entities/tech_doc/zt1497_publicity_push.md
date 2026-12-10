---
audit_status: valid
last_checked: 2026-12-10T15:02:49+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# zt1497 公示推送实施交接链
禅道 1497 公示推送实施链（chain_id=zt1497公示推送实施，hop=1/maxHops=10）于 2026-12-07 启动，目标按备注 106206 未实现清单前后端落地，当前处于探索与计划阶段。

## 目标与验收
- 原始目标：拉取 `D:\repository\estate-manage` 的 `develop/v2.6.2-yuanqu-wg` 最新远端代码，分析待办与后端支持；前后端都实施。
- 验收口径：禅道 1497 备注 106206（2026-12-07 15:20）未实现项 + 用户 ask 补充项，前后端落地、构建通过、前端实机验证用户确认、提交推送、禅道回写。
- 用户 ask（2026-12-07 19:09）：前端仓 `D:\repository\家园区一网通办`（H5）；范围 ⑥⑧⑪+④⑤+⑦ Callbacks，含 ②③预算/决算先选维修申请再跳详情。

## 已完成与缺口
- 禅道 1497 详情/备注/spec 已读：zt_story id=1497 active/projected、spec 3311 字、zt_action 25 条；关键备注 106206/99676/98509/98802/98805/99472/99474/99930。
- 后端仓已 fetch，HEAD=`550b71c`（2026-12-07 17:15），含 1497 四个父仓提交 97c8ee4/bbf89ea/ea67345/f431a54；父仓指针 zhi2-autonomy=40e9e956、common-framework=862be2dd、zhi2-benefit-api=9b1d2a3、zhi2-benefit-server=7b8d49d；主线 develop/v2.6.2 不含。
- 缺口：3 个空 Callback 无公告推送（⑥⑧⑪/④⑤/⑦）；预算/决算深链仅概算→G、预算/决算返回 null，待加按项目+用户查维修申请列表接口。
- 本会话探索：`src/pages-home/news/index.vue` 用 `pageMediaConvergences` API（非目标小区公告）；在 `src/pages-home/news/`、`src/pages-my/message/` 搜 msgBizType|sourceType|SmUserProjectMessageList|displayLocation 均 0 命中。

## 待办与约束
- 待办：完成前端探索定位；写计划→plan_review→ask_user_question→approved_sha256；后端 3 Callback+新接口+msgUrl；前端列表/筛选/详情页/弹窗；验证（构建+实机门）；收尾提交推送+禅道回写+清理。
- P0：改动前必须写计划过 dsh-plan-gate；前端验证门 agent-browser 实机截图→用户确认后才提交推送/禅道回写；禅道任务确认验证通过即默认提交+回写。
- 约束：用户已有 `M src/pages.json` 勿覆盖；开工先 worktree-snapshot；DBX 用 `connection_name=新禅道`；临时文件落 `$env:TEMP`/`D:\禅道附件\`。
- 已知坑：`src/pages-my/project/notice.vue` 是项目公告非 C 端小区公告；`orchestrate op:full` 报编排失败改走窄 grep/glob；.gitmodules 分支不可靠按父仓指针；禁整读长文件。
- 验证状态：禅道/后端代码核对完成；后端构建、前端 build、前端实机验证均未执行（未进入实施阶段）。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "zt1497_publicity_push",
  "source_extraction_id": "eb7519cea468412db29ab961bf67b00b",
  "version": 1,
  "memory_type": "entities"
}
-->