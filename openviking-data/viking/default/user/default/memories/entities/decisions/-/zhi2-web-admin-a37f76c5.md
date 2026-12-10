---
decision_id: -/zhi2-web-admin-a37f76c5
source_repo: 门户/zhi2-web-admin
commit_sha: a37f76c56cfae324c94708e901800eafcc72d1f9
created: 2026-10-30
dedup_key: f9448155e9367cb6
---

# fix(portal): 经纪机构信用记录 tab 对齐项目通用下划线样式



信用记录/交易记录 tab 改为对齐项目 39 处业务页通用的 zs-tabs 下划线式 tab：按钮固定 40px 高并在 60px 工具栏内垂直居中，2px 主色下划线由按钮自身 ::after 贴住文字底部（原 align-self:stretch 把按钮拉成 60px，下划线贴到工具栏底边与文字脱节），激活态主色 + 字重 500。

public-portal-interactions.spec.ts 补 tab 结构断言（间距 32px、按钮高 40px、字号 20px、激活色/字重、::after 高度与位置、按钮顶部留白 10px）锁住该回归；表头断言同步去掉「指标分类」。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->