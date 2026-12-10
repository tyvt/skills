# 记录 story1546-sfb-interface（实体记录）


# story1546-sfb-interface
一个后端文档与接口迁移项目，为苏州房地产检测 V3 后端增加苏服办用户接入和外部房产核验功能。

## 范围
- 原始目标：以 V0 和 V1 租赁一件事仓库为参考，迁移苏服办相关用户接口和外部房产核验接口。
- 所需产出：一份接口迁移清单，覆盖苏服办用户 API、外部房产核验 API，以及 V0/V1 业务接口差异。
- 所需交付物：在 `story1546-后端设计方案.md` 中新增详细方案章节，包括接口迁移清单、实施方案和验证方案。

## 来源
- V0 来源是 `D:/repository/租赁一件事V0`，位于 `origin/shiqu-stock-dev`。
- V1 来源是 `D:/repository/租赁一件事V1`，位于 `origin/shiqu-dev`。
- 目标仓库是 `D:/repository/苏州市房地产检测V3后端仓库`，位于 `dev` 分支。

## 交接
- 2026-12-09 的交接是链 `story1546-sfb-interface` 的第 1 跳，maxHops 为 10。
- 完成标准是接口迁移清单加详细方案（包含共同所有人和无暂存说明），写入 `story1546-后端设计方案.md` 并交付。

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "story1546_sfb_interface",
  "source_extraction_id": "bc1e1969e82f40d8ac13201b598fa767",
  "version": 1,
  "memory_type": "entities"
}
-->