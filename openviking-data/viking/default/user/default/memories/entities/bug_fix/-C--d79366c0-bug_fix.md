---
decision_id: -C--d79366c0-bug_fix
source_repo: 苏住房防汛C端
commit_sha: d79366c01b07f6ae702a43e07e2e5aca374fcfed
created: 2026-11-11
dedup_key: bug_fix:42ebb9adac000350
memory_type: bug_fix
---

# feat(housing): 从 main 分支迁移综合查询(page-query)功能并接入住房服务菜单



- 引入 origin/main 的 page-query subPackage(物业区域查询/企业查询/数据总览/数据分析/马上办统计等10页及组件)
- 新增支撑依赖: api/common,property,query; utils/index,formatter,patterns; hooks/useLoadMore; env; store/user,app,index; 组件 SectionIcon/ZsImage/ZsDict/ZsEmpty/ZsSearch
- pages.json 注册 page-query subPackage 路由
- 住房服务菜单卡片跳转对应功能(公共收益查询 main 无对应页面, 保留占位)
- 修复 vue-router useRoute -> onLoad 以适配 uni-app 运行时
- 补充依赖 dayjs/echarts/zrender/tslib/md5/lodash

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->