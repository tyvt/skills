# Summary
On 2026-12-08, during local verification at http://localhost:8201/#/pages_sinking_fund/index, the fundusage page showed the community 东湖大郡花园一期, house 49幢1单元1101室, a maintenance balance of 15,368.85 yuan, and 10 repair applications including 6 in progress; listProjectApply?projectId=156 returned 404 while selectHousePage?complexId=156 returned 200.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
✓ 维修资金使用
  http://localhost:8201/#/pages_sinking_fund/index
=== snapshot ===
- generic [ref=e14] clickable [cursor:pointer]
=== NEW XHR (selectMaintenanceApply) ===
[10388.370] GET http://localhost:8201/api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156 (XHR) 404
[10388.469] GET http://localhost:8201/api/v2.0/maintenance/fundusage/owner/selectHousePage?pageNum=1&pageSize=100&complexId=156 (XHR) 200

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
- generic
  - generic [ref=e14] clickable [cursor:pointer]
    - image
  - StaticText "维修资金使用"
- generic
  - image
  - StaticText "东湖大郡花园一期"
  - StaticText "49幢1单元1101室"
  - generic
    - StaticText "维修资金余额："
    - generic
      - StaticText "15,368.85 元"
  - StaticText "申请查看明细"
  - generic
    - generic
      - image
    - generic
      - StaticText "维修申请：10"
      - StaticText "含进行中 "
      - StaticText "6"
      - StaticText "个"
    - generic
      - image

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The fundusage index shows real data. I need real apply/project IDs for the deep-link verification. Let me start a fresh HAR, click "申请查看明细", and capture the apply list XHR.

<!-- MEMORY_FIELDS
{
  "event_name": "fundusage_data_check",
  "goal": "Inspect live fundusage data",
  "summary": "On 2026-12-08, during local verification at http://localhost:8201/#/pages_sinking_fund/index, the fundusage page showed the community 东湖大郡花园一期, house 49幢1单元1101室, a maintenance balance of 15,368.85 yuan, and 10 repair applications including 6 in progress; listProjectApply?projectId=156 returned 404 while selectHousePage?complexId=156 returned 200.",
  "ranges": "56-65",
  "source_extraction_id": "2ca153ddeb954b158188a0f9e02113f3",
  "version": 1,
  "memory_type": "events"
}
-->