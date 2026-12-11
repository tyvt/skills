# C端页面真实接口对接任务
Story1546 租赁 H5 的“取消所有页面Mock/静态稿，对接/leaseContract/c真实接口”实施任务，计划于 2026-12-11 审核通过并由用户确认实施。

## 计划与审核
- 计划文件 `D:/plan/苏州市区租赁一件事H5/cend-real-api-all-pages.md`，上下文为“取消所有页面Mock/静态稿，对接/leaseContract/c真实接口”。
- 审核结果 PASS，评分 78/100，审核模型 workbuddy/hy4flash-free，P0 阻断项 0 个。
- approved_sha256=`bc869aac2f926309f0d598335e42528851e41cad3f83fe206fb924c46c7756d4`，approved_version=1，verdict=pass；审核通过后设置 status=approved、human_confirmed=true 并绑定该 sha256 与版本。
- 2026-12-11 用户选择“确认实施（推荐）”，助手更新计划状态并开始落地代码改动；同日该计划文件更新成功。

## 审核问题与建议（均为 P1）
- 验证覆盖不足：仅构建、首页/详情浏览和截图，未声明纯逻辑 unit，也未 e2e 覆盖暂存、提交、上传、当事人、核验、证书预览等关键链路。
- API/DTO 依赖未明确：步骤涉及 coOwner.list/save、lessor/lessee.list、certificate、submit 等，待人确认 leaseContract 的函数及字段映射是否齐备。
- 边界异常未定义：详情/核验空返回、状态枚举未知、上传失败、暂存/提交失败及重复点击并发处理策略缺失。
- 修改建议：增加 leaseContractForm.js 单测（日期、映射、payload 空值）；补充 API 清单与 DTO 映射表并确认/新增缺失函数；e2e 覆盖暂存、提交、上传失败、证书预览及详情状态。

## 相关代码与约束
- 后端 C 端 DTO `LeaseContractIdDto.java`（`D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend/zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/domain/`）：单个主数据 ID 入参包装，用于详情/打印备案证明等仅传单个 ID 的接口，替代 @RequestParam、统一为类包裹；字段 `Long id` 带 @NotNull（message=“租赁合同信息ID不能为空”），作者 zhishu，@date 2026-10-12。
- 已查看前端文件：`src/pages/leaseContract/addPersonInfo.vue`（当事人新增，lessee.add 保存、chooseImage 上传 idFront/idBack）、`stepLeaser.vue`（租期信息，draft.patch({leaseInfo}) 后跳 stepTenantry）、`detailLeaser.vue`（详情进度时间轴，当前第 3 步“区县审核”、审核中）。
- 环境坑：src/后端大目录 grep/glob 会触发 orchestrator-gate 拒绝，须用 orchestrate op:“full” 真跑命令/检索；agent-guard 拒绝在 D:/repository 根 glob，须改窄到具体子目录；本轮还出现 plan_review 的 PowerShell ParserError、langgraph-orchestrator 路径缺失（No module named src.jsonbridge）与 orchestrator 编排失败。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "任务",
  "name": "cend页面真实接口对接任务",
  "source_extraction_id": "c32f1a85588f4fc1a77774ff85e86180",
  "version": 1,
  "memory_type": "entities"
}
-->