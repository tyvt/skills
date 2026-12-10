---
decision_id: -2-0/zhi2-web-admin-4da84e7a
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 4da84e7a125508965079255bded57611265b64e6
created: 2026-02-04
dedup_key: 74da523e238b49ff
---

# refactor(components): 替换zs-select-dialog为函数式调用方式



重构多个视图组件中的选择对话框，将原有的zs-select-dialog组件调用方式改为使用函数式调用。主要修改包括：
1. 移除原有的zs-select-dialog组件模板代码
2. 引入SelectDialog函数式组件
3. 实现统一的对话框打开逻辑
4. 优化对话框关闭后的数据处理流程

修改涉及多个业务模块的视图组件，包括企业、考评、信用等模块的选择对话框交互。通过函数式调用简化代码结构，提高组件复用性。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->