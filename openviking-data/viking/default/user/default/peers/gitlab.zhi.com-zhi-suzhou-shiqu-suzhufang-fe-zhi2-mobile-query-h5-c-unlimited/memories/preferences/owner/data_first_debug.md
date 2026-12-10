
- 当字段名、枚举或 API 响应不确定时，先查询一条真实数据样本或表结构；在拿到结果前不要读业务代码或臆测字段形态。
- 对 getTrueInfo 而言，fieldName 是后端映射名而非页面字段名；例如 idNumber 映射到 legalPersonIdNumber，phone 映射到 contactPhone。
- 映射未知时调用 getCompanyRecordDetail(companyRecordId)，但要先确认详情响应中存在 companyRecordId，否则修复将不生效。
- 信息不足时查看父任务与 zt_storyspec.spec，并用 git log --grep 检索跨项目历史。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "data_first_debug",
  "source_extraction_id": "bfe6180222a2431d996e2c272e81f632",
  "version": 1,
  "memory_type": "preferences"
}
-->