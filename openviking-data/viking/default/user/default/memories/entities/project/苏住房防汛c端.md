---
audit_status: valid
last_checked: 2026-11-28T08:18:18+08:00
verdict_note: 苏住房防汛C端 仓库存在，src/pages/data/index.vue 含数智页面，项目实体描述属实。
---
# 苏住房防汛C端
苏住房防汛C端移动查询H5项目，基于 uni-app Vue3 的 C 端移动网页，包含数智页面等模块。

## Description
- uni-app Vue3 H5 移动查询应用，主工作区 dev 分支；2026-11-25 部署面板核对 dev 为 http://localhost:8161（test 为 8162，health up），8095 仅为本地 nginx 备份/旧结论（原 root 指向主工作区 dist）而非部署面板端口
- 工作区路径 D:\repository\苏住房防汛C端（worktree 曾用 D:\repository\苏住房防汛C端-wt-shuzhi）
- 页面路由含 src/pages/data/ 数智页面，参考本地 HTML 静态稿重新实现

## Relations
- 负责人为 Lead（peer_id: gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited），任务分配与构建协调由其负责
- 与苏住房C（zhi2_mobile_shimin）为不同项目，但同属苏住房系列

## Related Cards
- 数智页还原做法、关键数值与 E2E 细节见「数智页静态稿还原」
- 汛期阶段筛选弹窗与工单列表参数透传见「汛期阶段筛选弹窗与工单列表联动」

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "苏住房防汛C端",
  "source_extraction_id": "fc898aa9db5749e6b8abf2406f60aca1",
  "version": 5,
  "memory_type": "entities"
}
-->