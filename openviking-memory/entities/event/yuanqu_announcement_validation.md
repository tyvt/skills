
# 园区公告验证（2026-12-08）
园区 H5 公告深链与申请列表数据的实机前端验证事件。

## 验证证据
- 2026-12-08 实机验证使用公告 `2130202032359874561`，并深链跳转至 `#/pages_sinking_fund/apply-list?projectId=64162&stage=Y`。
- `GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162` 返回 `{"code":200,"data":[]}`，因此申请列表显示 `暂无维修申请记录`（无维修申请记录）。
- 实机前端验证产出了有效的公告与深链截图。

## 用户决策
- 用户选择先修复读取接口 500 错误，因此提交/推送与禅道回写保持待定。
- 2026-12-08 稍晚，用户否决了 type 2/type 3 的深链数据结果，并要求继续核验该数据。


<!-- MEMORY_FIELDS
{
  "category": "event",
  "name": "yuanqu_announcement_validation",
  "source_extraction_ids": [
    "607894f853b14917bfb3efb737db2f55",
    "a43dadf8eea14218871cd4a86c4131e6"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->