---
decision_id: estate-manage-v3/common-api-373c52e9-config
source_repo: estate-manage-v3/common-api
commit_sha: 373c52e917a1aa70aa84617eaf6283965a251e05
created: 2026-03-26
dedup_key: config:5c07acad48ebd2d1
memory_type: config
---

# refactor(api): 取消接口路径中的v2.0前缀



- 移除所有controller类中@RequestMapping注解的/v2.0前缀
- 更新CommonApi常量类中所有服务路径，去掉/v2.0版本号
- 统一接口路径格式，简化调用路径
- 保持原有接口功能和注解配置不变

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->