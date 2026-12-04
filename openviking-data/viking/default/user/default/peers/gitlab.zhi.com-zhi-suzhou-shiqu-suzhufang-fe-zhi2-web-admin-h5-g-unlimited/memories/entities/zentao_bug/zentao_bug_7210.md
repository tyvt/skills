# 禅道缺陷7210 开户详情弹框移除结息字段
苏住房G禅道缺陷 7210 于 2026-12-03 完成「开户详情」弹框移除「是否结息/结息类型」两字段，查看态实机验证通过，代码已提交推送，禅道带图回写 resolved/fixed，链路终止（chain `禅道7210移除业主账户开户结息字段` hop=1）。

## 需求与改动
- 目标：业主账户「开户详情」弹框（查看态+编辑态）移除「是否结息」「结息类型」，其余字段完好；禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7210。
- 改动 `OpenDetailDialog.vue`：删除编辑态两处 `el-form-item` 与查看态 `contentInfo` 两项（同源组件模板级删除）。
- build exit 0（仅无关 Sass 弃用告警）、lint exit 0；按交接文档不重跑已完成项、不重试深链 `/openacc/homeowner/62` 重定向失败。

## 实机验证
- 测试环境 8167，biz 业务账号登录，菜单「维修资金」→「业主账户开户」进入（深链直接访问被重定向/403，从菜单进入有权限）。
- 记录 `YZKH20261202000003`（`/homeowner/62?formMode=view`，禅道附件同一条）：查看态弹框无两字段、其余 15 字段完好，`hasJiexi=false`；截图 `C:/Users/Administrator/AppData/Local/Temp/zentao-7210/view-20261203-133900.png` 经用户确认。
- 编辑态未实机验证：记录 62 已备案、行内编辑 disabled，待提交记录明细为空无法打开编辑弹框；以静态核查+查看态实测替代，用户已确认接受。
- 验证码网关限流(429)改用 magpie-vision 识别，重试后登录成功。

## 提交与回写
- 子模块提交 `7c752d5f`（`develop/v2.6.2-suzhufang-maintain`），本地与远端一致；`zs-table.vue`（containerHeight prop）等非本任务改动未纳入、保留未提交。
- 父仓在 `story1558`、子模块在 `maintain`，文档未要求 gitlink 且部署走子模块构建，未更新父仓指针。
- 禅道回写：截图上传 fileID=25560，`zentao-resolve.mjs` 生成事务；UPDATE zt_bug→resolved/fixed/resolvedBy=tiany/assignedTo=zszhangguojian，INSERT zt_action id=104453 附图，复核提交。
- 收尾：临时目录 `Temp/zentao-7210/` 清零、停后台浏览器 job；无待定项。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7210",
  "source_extraction_id": "a2fa1a6696a44a9598d1607ac916c062",
  "version": 1,
  "memory_type": "entities"
}
-->