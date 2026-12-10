---
decision_id: -V3/zhi2-web-admin-f9f10a39
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f9f10a393f972885737e0c50a98df9e9e528c889
created: 2026-11-03
dedup_key: b13b8c88930bf88f
---

# fix(prefund): 详情页附件改用机构同款要件组件并修正撑满不滚动



- 附件从 detail-container 裸挂 AnnexUpload 改为表单内 Headline + AppendixPackageSection
  （原来 title-text/bus-code/bus-id 均非 AnnexUpload 的 prop，导致附件区永远空白）
- 新增 prefundAppendixConstants.js 统一四个页面的 busCode，沿用现有小写拼音缩写风格
- 监管机构、监管协议两个详情页补齐此前缺失的附件区
- 附件进表单后 detail-container 回到 overflow:hidden + 撑满，页面不再纵向滚动
- 新增 prefund-detail-layout.spec.js 断言附件内置、无裸附件兄弟节点、容器无溢出

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->