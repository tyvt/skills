# 苏住房后端访问记录接口 bizType 参数报错
苏住房后端 `/v2.0/article/visitLog/record` 接口用 `@RequestParam` 接收 bizType/bizId，前端用 JSON body 传参导致报「bizType不能为空」。

## 问题现象
- 前端以 `Content-Type: application/json` 和 `--data-raw '{"bizType":3,"bizId":"1916383459998818306"}'` 调用 POST 接口
- 后端返回 `{code: 1105, msg: "bizType不能为空", data: null}`，body 中已带 bizType=3 仍报空
- 排查于 2026-12-09，历史记忆无此接口报错记录

## 根因与接口约定
- `VisitLogController.record` 用 `@RequestParam("bizType") Integer bizType`、`@RequestParam("bizId") Long bizId`，只绑定 query 参数或表单，不解析 JSON body
- 需改用 query 参数或 `application/x-www-form-urlencoded` 传参，或后端改 `@RequestBody` DTO
- `VisitBizType` 枚举：1新闻公告、2政策法规、3流程指南、4在线课堂(视频)、5经典案例、6常见问题；本次 bizType=3 为流程指南

## 验证与归属
- 涉及文件：`VisitLogController.java`、`VisitBizType.java`（service-expand-server 的 `com/zhishu/article/visitLog` 包）
- 后端仓库：`D:\repository\苏住房后端`；查询接口 `GET /v2.0/article/visitLog/count` 同样用 `@RequestParam`


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "苏住房后端技术",
  "name": "访问记录接口bizType参数报错",
  "source_extraction_id": "cb83d07c1d8f466397a7e415903c5398",
  "version": 1,
  "memory_type": "entities"
}
-->