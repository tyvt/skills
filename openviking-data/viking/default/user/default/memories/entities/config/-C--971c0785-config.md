---
decision_id: -C--971c0785-config
source_repo: 苏住房防汛C端
commit_sha: 971c07854ac88b57e184840b79585732e6360b60
created: 2026-11-04
dedup_key: config:dad5a8292dc2c565
memory_type: config
---

# feat(login,home): 登录页/我的/数智按设计稿还原，工作台与间距对齐，错误提示改toast



- 登录：主登录页恢复用户/机构tab+账号密码登录；设计图版验证码登录另存为 pages/login-design
- 图形验证码恢复真实接口(remote/同源/api拉取)
- 我的：新建 pages/mine 按设计稿还原
- 数智：按设计稿还原完整数据看板
- 工作台：删除综合查询tab、默认项目检查、卡片去副标题角标、图标对齐
- 顶部间距统一为参考站口径(56px页头)
- 全局移除内联错误横幅，接口/校验错误改用 toast
- 新增 playwright.visual.config.ts 与 tests/e2e/visual.spec.ts 视觉断言

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->