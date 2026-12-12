---
decision_id: -G/zhi2-web-admin-8992db26-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 8992db26528e69ce439728ecf9bb7077ad7f9c4e
created: 2026-11-04
dedup_key: config:ef5b104c5db974ef
memory_type: config
---

# feat(monthlyReport): 月报表详情支持暂存与导出



- 新增「暂存」按钮：待提交编辑态可用，走 /property/monthlyReport/saveDraft，不校验必填完整性，toast 暂存成功并刷新详情
- 新增「导出」按钮：任意单据状态可用（仅受 property:monthlyReport:export 权限点控制），走 /property/monthlyReport/export 以 blob 下载 xlsx
- 依据《物业管理信息月报表支持暂存、导出-前端接口对接文档》(task 2295)

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->