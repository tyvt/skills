---
decision_id: estate-manage-v3/common-api-426a41e5-config
source_repo: estate-manage-v3/common-api
commit_sha: 426a41e50f6c181abba873fc31f9c8e6f7dde7fc
created: 2026-03-19
dedup_key: config:813e2a39eec28b62
memory_type: config
---

# refactor(bank): 移除银行服务接口中的注释代码



- 移除了 RemoteExternalBankFallbackFactory 中的注释代码块
- 移除了 RemoteExternalBankService 接口中的注释代码块
- 清理了未使用的导入包
- 保持了银行服务的 Feign 客户端配置不变

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->