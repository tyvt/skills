
# listProjectApply 为空的根本原因
G 侧直接查询 listProjectApply?id=64162 返回 total=0 rows=[]，证明该空结果与用户可见的社区校验无关。

## 根本原因
- MaintenanceApplyServiceImpl.java:222-234 中的历史业务过滤条件（含 `.isNull(maintenanceProjectCode)`）会排除真实的历史申请，因为这些申请已关联到项目。
- 深链入口复用了"创建项目-选择申请"端点，导致与预期查询产生语义错配。

## 状态
- 结论记录于 2026-12-08；相关代码当时已定稿并完成编译，本次会话未做代码改动。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "technical_pattern",
  "name": "listprojectapply_empty_cause",
  "source_extraction_id": "2cf39149aaa74997bd6117694e12c9f4",
  "version": 1,
  "memory_type": "entities"
}
-->