# 求援工单现场照片手机不显示
管理APP防台防汛求援工单详情页的现场照片在移动 H5 不显示、PC 端显示，禅道工单 7334 于 2026-12-07 反馈并指派 tiany 分析。

## 缺陷信息
- 禅道工单 7334，新禅道 zentao-biz.zhi.com；类型 codeerror，严重程度 4，优先级 1，状态 active。
- 2026-12-07 18:52:34 由 lichandan 建立并指派给 tiany；zt_action 两条（opened/assigned）均无 comment。
- 标题：管理APP：防台防汛-检查记录-汛中巡检-救授工单，查看详情-现场照片不显示图片，PC端有显示。
- zt_file 附件 fileID 26126（手机端）、26127（PC端），缓存至 D:\禅道附件\bug\7334\。

## 现象与证据
- 手机端 H5 求援工单详情：「现场照片 0/6」显示「未上传现场照片」灰色占位、无缩略图、无破图图标（截图 26126）。
- PC 端同一工单：「附件」区显示一张两层带车库房屋缩略图，虽标签为「附件」但即现场照片区（截图 26127）。
- 工单编号 QYGD20261207000002，业务状态「待受理」；上报人李翠萍（13915564039），紧急程度「紧急」。
- 详情 URL：fang.shiqu.suzhou.test.zhishusz.com/#/pages/detail/index?id=2129891230389207042&kind=rescue，PC 端 formMode=view。
- 现场险情与所需支援均为「1」；任务进度：李翠萍（物业服务企业）2026-12-07 18:50:15 提交工单、转社区处置（物业服务企业 → 社区）。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "缺陷",
  "name": "rescue_photo_hidden",
  "source_extraction_id": "0dbdc5bf5c8340bc8351656ba449b68f",
  "version": 1,
  "memory_type": "entities"
}
-->