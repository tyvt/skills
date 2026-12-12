---
decision_id: -V3/zhi2-web-admin-f85daff3-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f85daff305075f1ef969f78d163acfb5f380b98f
created: 2026-12-08
dedup_key: config:5762b6585399f2a4
memory_type: config
---

# http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=3184 3184 【房产】预售许可综合查询



需求1614：综合查询独立页面改造——index.vue 重写为自包含列表页（不再复用 permit/components/index.vue 共用列表组件，列显隐配置存储键独立 presale_permit_comprehensive 不与共用组件互相覆盖），按设计稿筛选（项目名称/预售许可证号/办件类型含全部下拉/开发企业/有效期至日期范围拆 validToBegin/validToEnd 含起止当日）、列表按一申请一行展示（后端 UNION 行）、办件类型蓝(primary)橙(warning)标签列、有效期合并列（初次行「至 yyyy-MM-dd」、延期行 pre-line 两行「原/现」）、申请时间保留、延期行批次/楼幢/面积/户数按设计稿展示「—」、查看按办件类型分流（初次行本菜单 comprehensive/detail、延期行跨菜单 findRouterByFilePath 跳 presale/permitExtend/detail 并回填 backUrl）、导出走 /presale/permit/comprehensive/export（先探测命中行数防空文件、loading 态独立）；新增 constants.js（办件类型选项/标签配色、有效期两行格式化、日期截断与空值「—」兜底、延期节点映射前端兜底）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->