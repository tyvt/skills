---
decision_id: -V3/zhi2-web-admin-f840f9f8-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f840f9f81205b6e739675fd7b0cb2bced5c910fb
created: 2026-10-30
dedup_key: config:f4977c77af45edae
memory_type: config
---

# feat(ui): 替换顶栏与首页热门应用菜单图标



- 引入 Downloads 参考图标集至 public/assets/images/menu-icons（line/filled）
- 顶栏 Navbar 使用生成 SVG sprite，默认线性/选中面性
- 首页热门应用优先后台 picture，无配置时按菜单标题匹配本地图标
- 新增 scripts/generate-navbar-menu-icons.mjs 与 menuPlatformIcons 映射工具

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->