---
decision_id: -C--83ce98ef
source_repo: 苏住房防汛C端
commit_sha: 83ce98ef932ad3ede52164ee40ad338297ed91c0
created: 2026-11-03
dedup_key: efa7d90cad7aa5ca
---

# feat(login): 新增登录页并改为手动账号密码登录

决策背景：命中决策信号 改为。

- 新增 pages/login 登录页（账号/密码、显隐切换、错误提示、loading）
- pages.json 注册登录页为入口页
- App.vue 移除 .env 静默自动登录，无 token 时停在登录页
- store 新增 logout，工作台「我的」支持退出登录回登录页
- theme.css 追加登录页样式

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->