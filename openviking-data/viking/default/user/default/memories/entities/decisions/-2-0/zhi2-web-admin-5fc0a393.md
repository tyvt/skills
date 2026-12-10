---
decision_id: -2-0/zhi2-web-admin-5fc0a393
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 5fc0a393012d42576b52725d8c2133cda0640078
created: 2026-02-05
dedup_key: 7a2d11c4d534b628
---

# refactor(组件): 统一表格列点击事件处理方式



将多个组件中的 zs-table-column 的点击事件处理从 type="link" 和 :function 属性改为使用 @setData 事件

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->