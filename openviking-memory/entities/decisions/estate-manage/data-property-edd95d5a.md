---
decision_id: estate-manage/data-property-edd95d5a
source_repo: estate-manage/data-property
commit_sha: edd95d5a87153a665a065f31a8a26b332cef6c4a
created: 2026-08-04
dedup_key: a0a1f823c7f09b80
---

# feat(building): 更新Excel导入模板文件名并修复下载问题



- 将楼幢导入模板文件名从"楼幢导入模版.xlsx"改为"building-import.xlsx"
- 将房屋导入模板文件名从"房屋导入模版.xlsx"改为"house-import.xlsx"
- 将项目导入模板文件名从"项目导入模版.xlsx"改为"project-import.xlsx"
- 将单元导入模板文件名从"单元导入模版.xlsx"改为"unit-import.xlsx"
- 将维修资金支出数据导入模板文件名从"维修资金用户支出数据导入.xlsx"改为"account-expenditure-import.xlsx"
- 修复HTTP响应头Content-Disposition编码问题，使用标准的RFC 5987格式
- 在维修退款项目选择VO中新增涉及业主总建筑面积和涉及维修资金户数字段
- 在维修退款服务实现中设置建筑面积和户数数据


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->