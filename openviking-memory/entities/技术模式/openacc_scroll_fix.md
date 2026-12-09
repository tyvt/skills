# 开户明细弹窗表格第9-10行不可达修复
苏住房G 业主账户开户详情「新增开户明细」弹窗每页10条只能划到第8行，第9-10行不可达（禅道7209）。

## 问题根因
- 弹窗表格由 zs-table.vue 渲染，容器高度固定且 overflow:hidden 裁切，导致第9-10行无法滚动到达。
- 调用方 ScopeSelectDialog.vue 在受限视口中打开弹窗，表格高度未随可用高度自适应。

## 修复要点
- zs-table.vue:44 新增 containerHeight prop，容器高度按可用高度自适应并改为可滚动（overflow:auto）。
- zs-table.vue:181 改为高度优先返回，传入 containerHeight 时优先采用。
- 修复后弹窗10行全部可见可达，每页10条分页正常。

## 涉及文件
- zhi2-web-admin/src/components/zs-table.vue（改动 +6 行）。
- ScopeSelectDialog.vue（调用方）。

## 验证与归属
- 禅道7209；所属项目：苏住房G。
- 实机验证：本地部署前端代理到姑苏 test 网关 maintain.gusu.suzhou.test.zhi.com，草稿账户 YZKH20261203000004（绿城玫瑰园，与禅道截图同小区）编辑态打开弹窗，10行全可见，用户确认通过。
- 截图证据：bug7209-verify-full-20261203-1350.png。
- 子模块提交 HEAD 86b82df2a，构建 version.json.gitHash 核对一致。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "openacc_scroll_fix",
  "source_extraction_id": "c8bbf425d48247e496d0f81cbbf93354",
  "version": 1,
  "memory_type": "entities"
}
-->