---
decision_id: -C--b595f750-deploy_env
source_repo: 苏住房防汛C端
commit_sha: b595f7503cfbc23efe9e3ed574b4a2c6213758b1
created: 2026-11-06
dedup_key: deploy_env:02f8cdb8e89bf124
memory_type: deploy_env
---

# fix(nav): ref8443 页面移除自绘 Ref8443Header，统一使用原生导航栏



defaultnav 改造将所有页面切到原生默认导航栏后，ref8443 各页仍保留
自绘 Ref8443Header，导致原生导航 + 自绘标题双标题栏。移除
Ref8443Inspection/Rescue/History/Detail 中的 Ref8443Header 引用及
其不再使用的 useBack/back/titles 导入，使测试环境 ref8443 渲染只剩
原生单标题栏。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->