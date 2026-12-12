# Story1546 租赁 H5 项目
Story1546 租赁 H5 项目的仓库、后端联调入口与关联记录，独立于通用苏服办 V3 联调环境。

## 仓库与运行
- 前端仓库 `D:/repository/苏州市区租赁一件事H5`，包名 `suzhou-lease-one-thing-h5`，版本 `1.0.0`，private，描述“苏州市区租赁一件事 C端 H5 (Story1546 苏服办个人住房租赁备案)”。
- 脚本：`dev:h5`=`uni -p h5`，`build:h5`/`build`=`uni build -p h5`；engines 要求 Node `>=22.12.0`。
- 2026-12-09 创建 `.env` 并后台启动 `build:h5` 嵌入 API 基址。

## 后端联调
- 后端 C 端代码位置、接口设计文档、接口行为与 service 层结构见 `story1546_backend_cend`。
- 后端根 Maven 工程 `szfc-mgmt` 3.0.0（zhi3，区别于苏住房 zhi2 2.6.1），reactor 含 common-utils、common-api、zhi3-presale；由 2026-12-11 编译日志 `cend-hop25-build.log` 反查，确切目录待改代码时确认。
- C端登录接口：前端 `src/api/leaseContract.js` 前缀 `/leaseContract/c`，`captcha()` 无参调 `/user/captcha` 返回 `{clientId, imgBase64}`，`login(data)` 调 `/user/login`；登录页 `src/pages/login/index.vue` 提交 `{account, password, clientId, captcha}`，数据按登录态隔离、前端不传 userId。
- 本地 C端登录凭据 target key `suzhou-lease-h5-local-cend-login`（字段 username/password/database/note，值存 OpenViking privacy 树）。

## 关联记录
- 交互/样式：滚动锁定 `scroll_lock_fix`、占位符可见性 `placeholder_css_task`、提交/工作区清理 `build_commit_state`、全局视觉令牌 `lease_design_tokens`、UI 文案 `lease_ui_content`、工作流守卫 `change_plan_gate`、Tailwind/PostCSS 配置与 Material Icons 替换 `tailwind_setup`。
- 页面/字段/对象：页面行为 `lease_contract_index`、`add_person_info`；C端页面真实接口对接任务（取消 Mock、对接 /leaseContract/c）`cend页面真实接口对接任务`；承租人保存对象 `lessee_save_dto`；我的备案列表字段核查 `我的备案列表字段核查`；C端产权核验表单字段映射与申请身份字段不一致问题 `lease_contract_mapping`；C端办理进度与共有人保存对象 `租赁合同C端后端DTO`；延续登记保存对象 `延续登记保存对象`。
- 2026-12-11 页面改造：stepLeaser 租赁信息保存与回填 `stepLeaser_save_backfill`、stepTenantry 当事人区静态稿改动态渲染 `stepTenantry_parties_dynamic`、stepAnnex 附件提交对接排查 `stepAnnex_submit_integration`、stepAnnex 附件模板动态化编辑事件「stepAnnex附件模板动态化编辑」；C端真实接口对接首跳验收 `cend真实接口对接首跳验收`、C端上传链路查证 `cend上传链路查证`、租赁合同ID精度问题 `租赁合同ID精度问题`、字符串化修复与构建验证事件「租赁合同ID字符串化改造」、浏览器 HAR 验证事件「租赁合同ID字符串化浏览器验证」。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "story1546_lease_h5",
  "source_extraction_id": "a6f889a967af4f0bb5b22dfb2bb7514a",
  "source_extraction_ids": [
    "c7a702b5fadd4ae2a1e68b36f63588da",
    "fe24d887fe5342169556eb7cb71eb47a"
  ],
  "version": 34,
  "memory_type": "entities"
}
-->