---
decision_id: -/zhi2-property-a1a76b15
source_repo: 苏住房后端/zhi2-property
commit_sha: a1a76b15244232836a3cba93b7ae45c5d194ee48
created: 2026-06-05
dedup_key: 05f0c8cd5d95fcc7
---

# feat(allotNotice): 更新划拨通知书核销功能



- 修改 AllotNoticeListDto 中 noticeAmount 和 haveBookkeepingAmount 字段的描述信息
- 在 AllotNoticeQueryDto 中新增 noticeStateList 字段支持多状态查询
- 更新服务层查询逻辑以支持通知书状态列表查询
- 更新控制器接口文档并添加金额计算说明
- 将明细列表接口改为分页查询方式并更新返回类型
- 修改支出类明细增改接口的描述信息
- 更新 ReceiptVerificationDetailListDto 中金额字段的说明
- 修正划拨通知书状态验证逻辑，允许未支用和部分支用状态
- 扩展数据库中 REL_BUSINESS_TYPE 字段长度
- 修正银行账户交易明细表名注释和字段映射

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->