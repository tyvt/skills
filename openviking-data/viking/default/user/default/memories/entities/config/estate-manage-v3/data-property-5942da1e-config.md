---
decision_id: estate-manage-v3/data-property-5942da1e-config
source_repo: estate-manage-v3/data-property
commit_sha: 5942da1e774335dd513d1be99443bb36135529f0
created: 2026-03-20
dedup_key: config:cbf1974def45fcaf
memory_type: config
---

# refactor(package): 重构并规范包路径



- 删除了无用的 DTO 类 AddTempOwnerCardRequestDto
- 将多个模块中 server 包路径移除，统一为顶级模块包路径
- 更新对应 import 语句，替换旧路径为新路径
- 重命名区块链上传服务实现类名以反映模块归属更改
- 相关 XML Mapper 文件命名空间同步更新
- 组织代码结构，提升代码可维护性和模块一致性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->