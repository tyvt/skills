# 维修资金模块路由探索
苏住房G前端维修资金模块（页面标题「ST维修资金-苏住房智慧物业ST」）的路由探索，尝试的预算相关路由均重定向到现场踏勘派单页。

## 环境
- 本地服务地址 http://localhost:8167/#/maintenance/maintainanceProject/dispatch，工作目录 D:\repository\苏住房G
- 页面标题为「ST维修资金-苏住房智慧物业ST」

## 路由行为
- 尝试 maintenance/budget 与 maintenance/maintainanceProject/budget 两条路径，均落在 #/maintenance/maintainanceProject/dispatch（现场踏勘管理列表）
- 落地页搜索条件含关键字、派单时间、踏勘状态、业务状态
- 2026-12-08 初步判断未知路由统一重定向到 dispatch；预算页入口仍需通过侧边栏「维修资金申报管理」菜单验证

## 归属
- 所属项目：苏住房G（zhi2-web-admin）

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "maintenance_budget_route",
  "source_extraction_id": "531840041f12482bb211355b02eae6b3",
  "version": 1,
  "memory_type": "entities"
}
-->