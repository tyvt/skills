# data-property-041fcb42（实体记录）

---
decision_id: estate-manage/data-property-041fcb42
source_repo: estate-manage/data-property
commit_sha: 041fcb42667d91013cc0339f33ba47495925f839
created: 2026-02-02
dedup_key: fd36539cb75230f4
---


# data-property-041fcb42

技术记忆（data-property-041fcb42）。

# ``` refactor(allocation): 优化维修资金分配服务的资金校验机制



- 添加账户资金快照一致性校验方法，验证余额=本金+利息、冻结≤余额、初缴≥0
- 在分配过程中增加余额池剩余检查，确保所有账户余额均≥0
- 增加清册冻结金额与专户金额一致性校验
- 完善支用申请流程中的参数校验和数据验证
- 修复注释中的错别字，将"维系项目级账户"改为"维修项目级账户"
- 添加分摊金额一致性校验，确保分摊=专户+自筹、专户=本金+利息
- 优化支用申请中的金额计算逻辑，支持多清册汇总处理
```


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->