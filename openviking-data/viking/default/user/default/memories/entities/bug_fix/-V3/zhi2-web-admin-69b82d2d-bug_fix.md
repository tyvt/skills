---
decision_id: -V3/zhi2-web-admin-69b82d2d-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 69b82d2d3c093ddf6da3e194e6943944a7866e69
created: 2026-10-09
dedup_key: bug_fix:3a4e95ac4b287bcc
memory_type: bug_fix
---

# [dialog-layout] 批1：zs-dialog 宽度统一基础设施 + 21 个试点弹窗



宽度收敛为组件内部两档，调用方不再传 width/zs-size：
- single=700px / double=1100px

新增 formLayout prop；有 formLayout 时丢弃 zsSize 类，
配合双类名选择器 (0,3,0) 压过无前缀的 .medium/.common/.mini (0,2,0)，
不依赖 <style> 异步 chunk 加载顺序。

detail-form.scss 新增 .zs-dialog--form-double 作用域双列分支
(0,6,0)，压过存量三列 (0,5,0) 与 form-box (0,4,0)!important，
存量弹窗无此类名→ 选择器不匹配 → 零影响。

约束层：
- ESLint 规则 zs-dialog-form-layout（禁裸 width、禁非法 zs-size）
- 检查脚本 check-dialog-form-layout（台账 + 左树豁免 + 双列门禁）

批1 迁移 21 个弹窗（17 single + 4 double），
顺带修复 width+zs-size 双传、无单位 width、失效 zs-size 等历史问题。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->