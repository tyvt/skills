---
decision_id: estate-manage-v3/data-property-17ff0709-config
source_repo: estate-manage-v3/data-property
commit_sha: 17ff07095934f045d6f7da09e8b1a2f6eb6cd571
created: 2026-03-24
dedup_key: config:3e0d1d942009416c
memory_type: config
---

# feat(version): 添加版本信息接口和配置



- 在主应用类中添加git.properties配置文件支持
- 新增VersionController控制器提供版本信息获取接口
- 接口返回Git分支名、构建时间和最近的Tag名称
- 使用@Value注入git属性，实现动态版本信息展示

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->