---
decision_id: estate-manage/data-property-0055637b-bug_fix
source_repo: estate-manage/data-property
commit_sha: 0055637bbf0c1d32ed74e975beb5a7bd705ec739
created: 2026-04-22
dedup_key: bug_fix:b4ab6ca30f05081c
memory_type: bug_fix
---

# refactor(common): 统一公共组件到common包并优化区块链上传功能



- 将AcceptanceConclusionEnum从maintenance.common迁移至common.enums包
- 将AccountSplitConstants从maintenance.common迁移至common包
- 将AnalyzeFileUtil从building.common和company.common迁移至common.utils包
- 将AsianFontProvider从company.common.config迁移至common.config包
- 将AttachmentService及其实现类从company.common迁移至common.service包
- 将BaseController从maintenance.common迁移至common包
- 将BigDecimalSum从maintenance.common迁移至common包
- 将BizCodePrefix从building.common迁移至common.constant包
- 将BlockchainUploadService统一到common.blockchainUpload包并扩展支持多实体类型
- 将BlockchainUploadServiceImpl迁移到common.blockchainUpload.impl包
- 添加区块链功能开关配置blockchain.enabled
- 重构BlockchainUploadServiceImpl支持企业信息和设施设备信息上传
- 移除区块链上传中的冗余代码和注释掉的字段设置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->