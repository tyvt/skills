# 记录 文档：refactor: update table column properties to use 'function' i

---
decision_id: -2-0/zhi2-web-admin-a7b9ff08
source_repo: 产品2.0/zhi2-web-admin
commit_sha: a7b9ff0852476663c2d09831e3996935bfe2105e
created: 2026-03-31
dedup_key: 236d5025cbd74de0
---

# refactor: update table column properties to use 'function' instead of 'index' and add 'type' attribute

决策背景：命中决策信号 instead of。

Modified multiple table components to replace ':index' with ':function' for better clarity and functionality. Additionally, added 'type="link"' to relevant columns to enhance user interaction.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->