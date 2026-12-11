# Story1546 租赁 H5 项目
Story1546 租赁 H5 项目的仓库、后端联调入口与关联记录，独立于通用的苏服办 V3 联调环境。

## 仓库与运行
- 前端仓库 `D:/repository/苏州市区租赁一件事H5`，包名 `suzhou-lease-one-thing-h5`，版本 `1.0.0`，private，描述为“苏州市区租赁一件事 C端 H5 (Story1546 苏服办个人住房租赁备案)”。
- 脚本：`dev:h5`=`uni -p h5`、`build:h5`=`uni build -p h5`、`build`=`uni build -p h5`；engines 要求 Node `>=22.12.0`。
- 2026-12-09 创建 `.env` 并后台启动 `build:h5` 以嵌入 API 基址。

## 后端联调
- 后端 C 端代码位置、接口设计文档、接口行为与 service 层结构详见 `story1546_backend_cend`。

## 关联记录
- 滚动锁定见 `scroll_lock_fix`，占位符可见性见 `placeholder_css_task`，提交/工作区清理见 `build_commit_state`。
- 页面行为见 `lease_contract_index` 与 `add_person_info`；全局视觉令牌见 `lease_design_tokens`，UI 文案见 `lease_ui_content`；工作流守卫见 `change_plan_gate`。
- Tailwind/PostCSS 配置与 Material Icons 替换见 `tailwind_setup`。
- C端页面真实接口对接任务（取消 Mock、对接 /leaseContract/c）见 `cend页面真实接口对接任务`。
- 承租人保存对象字段见 `lessee_save_dto`。
- 我的备案列表字段核查见 `我的备案列表字段核查`。
- C 端产权核验表单字段映射与申请身份字段不一致问题见 `lease_contract_mapping`。
- C端办理进度与共有人保存对象见 `租赁合同C端后端DTO`。
- 延续登记保存对象见 `延续登记保存对象`。
- stepLeaser 租赁信息保存与回填改造（2026-12-11）见 `stepLeaser_save_backfill`。
- stepTenantry 当事人区静态稿改动态渲染（2026-12-11）见 `stepTenantry_parties_dynamic`。
- stepAnnex 附件提交对接排查（2026-12-11）见 `stepAnnex_submit_integration`。
- C端真实接口对接首跳验收（2026-12-11，chain_id=cend-real-api-all-pages）见 `cend真实接口对接首跳验收`。
- C端上传链路查证（2026-12-11，承 cend-real-api-all-pages 链）见 `cend上传链路查证`。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "story1546_lease_h5",
  "source_extraction_id": "4dfdb5c072a54f5882a5d0731b5f940c",
  "source_extraction_ids": [
    "c7a702b5fadd4ae2a1e68b36f63588da",
    "fe24d887fe5342169556eb7cb71eb47a"
  ],
  "version": 25,
  "memory_type": "entities"
}
-->