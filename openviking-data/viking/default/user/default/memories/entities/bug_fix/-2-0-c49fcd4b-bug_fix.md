---
decision_id: -2-0-c49fcd4b-bug_fix
source_repo: 产品2.0
commit_sha: c49fcd4b935a6d788f073c2aef137507dae1c541
created: 2026-08-18
dedup_key: bug_fix:7ac2bfb82cd22fe8
memory_type: bug_fix
---

# fix: 更新 zhi2-web-admin 子模块，修复考评内容弹窗表单布局问题



- 修复 el-col 属性写法 (:sm="12":md="12" -> :sm="12" :md="12")
- 弹窗宽度从 400 调整为 700
- 新增按钮移至 Headline #right 插槽
- 操作列改用通用 zs-operate-column 组件
- 表格下方添加分页组件

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->