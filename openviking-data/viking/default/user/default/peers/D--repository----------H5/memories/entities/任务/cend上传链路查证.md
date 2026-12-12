# C端上传链路查证（Story1546）
2026-12-11 成本交接链 cend-real-api-all-pages 的只读查证记录，聚焦附件上传链路三个待确认事实，承接首跳验收。

## 任务背景与约束
- 三个待确认事实：token header 名、appendixConfigId 来源、C 端上传登录态
- 交接文档第 9 节要求先用只读探索查证，查不到才向用户询问
- 工作区 `D:\repository\苏州市区租赁一件事H5` 在 master、dirty=19、HEAD 117b843f73e2
- 首跳曾判断 stepAnnex 上传端点在本仓库与 C 端 controller 均不存在，后续跳已推翻：后端 common-framework 确有上传端点

## 后端仓库与文件定位
- 后端仓库：`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend`
- 附件控制器 `common-framework\src\main\java\com\zhishu\file\appendix\controller\AppendixController.java`：`:34 @RequestMapping("/file/appendix")`、`:170 @PostMapping("/upload")` 登录态、`:182 @PostMapping("/uploadAnonymous")` 免登录需网关白名单
- 配置控制器 `AppendixConfigController.java:34 @RequestMapping("/file/appendixConfig")`、`:63 @PostMapping("/listByBusCode")` 入参 `@RequestBody String busCode`（裸 JSON `"zlhtba"`）、`:52 /listByBusCodeAndParam` 用 `@RequestParam busCode,param`
- 上传入参 `common-api\src\main\java\com\zhishu\commonApi\file\api\appendix\domain\AppendixUploadParam.java`：`busId`/`appendixConfigId`/`busCode` 三个 @NotBlank，返回 `AppendixVo`（含 appendixId）
- 配置 VO `common-api\src\main\java\com\zhishu\commonApi\file\api\appendixConfig\domain\AppendixConfigVo.java`；同目录另有 AppendixBusinessRequestVo、AppendixCopyToBusCodeRequest、AppendixService 等附件相关类

## 查证结果与未决
- 三个待确认事实已查证：上传端点为 `/file/appendix/upload`（登录态）与 `/file/appendix/uploadAnonymous`（免登录需网关白名单）；appendixConfigId 按 busCode=zlhtba 及 sub-code 查配置；配置查询缺 token 返回 500 须带 token
- busCode=`zlhtba`；sub-code：`zlhtba_djbasqs`（登记备案申请书，恒必传）、`zlhtba_zcglwts`（资产管理委托书）、`zlhtba_gyrtyczzm`（共有人同意出租证明）
- 后端在 9213 已启动，C 端接口全部 code=200；token header 名待前端 request.js 接入时确认（request.js 当前不挂 token）
- 工具限制：read 达 5 次阈值触发 orchestrator-gate，glob/pwsh 递归列举被 agent-guard 拒绝，需缩窄 path 到具体子目录或先 search 定位


<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "cend上传链路查证",
  "source_extraction_id": "23bb155c8b014a89aefa8acd8b8a405c",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->