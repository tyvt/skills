---
decision_id: -V3--28af495f-config
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 28af495fd4d75d3f78c8c0a311bdf3e4d6b41169
created: 2026-12-07
dedup_key: config:b3b666ae5d329259
memory_type: config
---

# http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=3132 3132 【房产】开发企业管理综合查询-后端新增：/company/developerManageQuery/page 分页列表与 /export 固定9列导出接口——数据口径为开发企业(ORGAN_TYPE=01)+有效+已备案完成(BIZ_STATE=2)，企业入网时间取审核通过备案时间RECORD_TIME(范围含起止当日,DM DATEADD开区间上界)，行政区划PROVINCE_CITY_AREA精确匹配(region-cascader叶子编码)，项目/股东/资质证书编号条件EXISTS命中任意有效记录即返回该企业，展示列多项目/多股东由Service层两条批量IN查询Java侧顿号拼装(项目明细携带PROJECT_ID供前端逐项目跳详情)，资质证书编号取最新一条有效资质(ROW_NUMBER窗口)；区域数据权限与开发企业管理列表applyRegionScope同口径(市级不限/区县按部门绑定区域/未绑定1=2)，列表与导出共用同一SQL片段保证口径一致；导出走ExcelUtil+VO@Excel固定列,行政区划经dictType=full_region翻译区域名称

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->