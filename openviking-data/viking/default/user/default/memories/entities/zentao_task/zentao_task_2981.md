---
audit_status: invalid
last_checked: 2026-11-29T07:16:09+08:00
verdict_note: 禅道任务进度快照（status=pending），GenerateRoutes/listRouters 仅见记忆归档，当前代码与任务状态无法核对，属易过时记录。
---
# 禅道任务2981泰兴G首页迁移
禅道任务2981是以惠山二期G为参考迁移泰兴物管G平台v2首页并实现三端分流的开发任务。

## 需求与验收
- 标题“【泰兴物管】系统首页更新优化”；type=devel。
- 目标：完整移植v2首页；三端分流为C端→index-v2、B端→index.vue（苏住房版）、财务cwzxt→index-bak。
- 即使无后端数据，苏住房专属面板也必须保留；假定后端API可用，空响应可接受。
- 完成标准：人工确认守卫修复计划、三端验证截图、前端验证门、提交推送、禅道2981附图回写与清理产物。

## 基线与修复约束
- hop3前禅道详情、已批准计划、文件复制已完成；plan_review pass（80分，sha256=576c4a1…d58；80/100，P0=0）。
- 关联项目“zhi2-web-admin 泰兴G”；项目/接口/登录基线见该实体。
- task2981-guard-fix.md仍status=pending、approved_sha256未回填；人工确认守卫修复计划是首要阻塞，确认前不得自行改码。
- 最小改动仅src/router/index.js:164一行；分流入口index-wrapper.vue保持不变，守卫文件可改，有疑问问用户。
- hop3关于“404/sign.js阻断GenerateRoutes”的假设已被否定，勿修改sign.js。

## 根因与证据
- 症状：注入token后应用挂载但router-view和body空白；getInfo/profile返回200，secret/key返回404。
- 根因（2026-11-28，diag4）：src/router/index.js:164守卫仅在roles.length===0时注入动态路由，roles已设置时走else分支（198-200行）只next()不addRoute，导致/index的matched=0、页面空白。
- 证据：浏览器手动dispatch('GenerateRoutes')返回24条路由（含/index、/to-C、/toB）；dispatch后path=/index、matched=2、bodyLen=742且页面渲染。
- 证据：listRouters 200/353KB与路由转换正常；即使/system/profile报错，getInfo也能安全解析。

<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao_task_2981",
  "source_extraction_id": "2f43262f49654e939e20e9a9e8effc16",
  "version": 6,
  "memory_type": "entities"
}
-->