# 禅道缺陷 7433 物业管理信息月报表业务编码为空
禅道缺陷 7433：苏住房管理端APP「物业管理信息月报表」提交时提示业务编码不能为空，2026-12-09 由 lichandan 报告并指派 tiany，截至 2026-12-10 仍在排查。

## 基本信息
- 禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7433
- 标题：【苏住房】管理端APP：物业管理信息月报表提交提示业务编码不能为空
- status=active、severity=3，openedBy=lichandan、assignedTo=tiany
- product=50、project=141、execution=142、openedBuild=7
- 2026-12-09 17:56 opened/assigned，17:56:26 与 17:56:37 各 edited 一次

## 现象与证据
- 复现步骤：住房服务 → 物业管理信息月报表 → 去填报，填写后提交提示「业务编码不能为空」
- 禅道附图 fileID 26531（image.png），已下载至 D:\禅道附件\bug\7433\file26531_image.png

## 处理方向
- 用户要求参考苏住房G对应功能，或直接从数据库菜单表查询对应业务编码
- 截至 2026-12-10 已查 bug 详情/备注并下载截图，尚未定位根因或修复

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7433",
  "source_extraction_id": "80b6761929784dd3a29558cb73c18938",
  "version": 1,
  "memory_type": "entities"
}
-->