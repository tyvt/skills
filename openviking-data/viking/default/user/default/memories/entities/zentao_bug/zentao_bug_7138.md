# 禅道缺陷 7138 首页常用功能对齐工作台
禅道缺陷 7138「首页的常用功能需要和工作台的常用功能保持一致」于 2026-12-01 第 2 跳完成修复、实机验证、提交推送与禅道回写 resolved/fixed。

## 问题与证据
- 链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7138`；标题要求首页常用功能对齐工作台，步骤写「统计概览/组织架构/我的点击提示网络错误」，二者不同事项；用户跳过范围确认，按标题推进。
- 结果图 fileID 25175（`pages/home/index`）3 项：报修工单/报事工单/设施设备；期望图 fileID 25176（`pages/workbench/index`）8 项，多巡检记录/巡查填报/隐患上报/物业自查/汛中巡检。
- `commonFunctions`（`src/pages/home/index.vue:131`）3 项 vs 工作台（`src/pages/workbench/index.vue:55-101`）8 项；统计概览/组织架构/我的为独立底部 tab；tab 网络错误是后端接口失败、非本仓前端缺陷，按计划排除。

## 复现与实施
- 测试端口 8182；agent-browser 登录页图形验证码为 base64 data URL（存文件 OCR 识别），uni-app v-model 不响应 fill，改 click+Control+a+keyboard type 逐字符键入；实机证实首页 3 项/工作台 8 项/tab 网络错误，确认工作台 H5 跳转常量与映射供首页复用。
- 12:37 写 9 节硬交接文档 `D:/plan/物业手持B端/HANDOFF-CHAIN-禅道7138首页常用功能对齐工作台-hop1-20261201-1237.md`（chain_id=禅道7138首页常用功能对齐工作台，hop=1/10，本会话实为第 2 跳），排程 hop2。
- 计划审核 pass（78 分、0 P0、3 P1），用户人工确认后实施；P1 纳入：核对 token/complexId 来源、openH5 空值校验与失败提示、8 key 逐项截图。
- `src/pages/home/index.vue` 改三处：import H5_BASE、补齐 5 项（与工作台 E2 的 key/name/icon 一致）、handleCommon 前加映射表与 openH5 并扩展 handleCommon 覆盖 8 项。
- 基线 build 与改后 build 均 EXIT=0（task-watchdog.ps1 本机未装，改用 ops_bash 后台跑存 .task-state 日志）；eslint 359 行 3 错误属原有 loadHomeData、非本次引入，未改该段。

## 验证与交付
- agent-browser 实机（test 8182、账号 601117997；旧 s7138 间隔 50 分钟失效改用新 session）：首页 8 项渲染，截图 `C:/Users/Administrator/AppData/Local/Temp/zentao-7138/home-8funcs-20261201-1336.png` 入会话经用户确认通过，按免二次问规则授权提交+回写。
- 8 项逐项点击：报修→orderType=2、报事→orderType=1、设施→facility、巡检记录→record?type=inspect、巡查填报/隐患上报/物业自查/汛中巡检→C端 H5 网关（携 token/complexId，落 login.html 属未登录态正常表现）。
- 提交 `845b428`（main-suzhufang）已推送、远端 SHA 一致（ahead=1/behind=0）。
- 禅道回写 resolved/fixed，assignedTo=lichandan、resolvedBy=tiany、product=36/project=141/execution=142，验证图 fileID 25187 附禅道（comment 含内嵌图）；DBX「新禅道」事务 open→begin→UPDATE→INSERT+挂图→复核→commit→close，备注无后端变更信息。
- 过程产物（.task-state、.cap-b64.txt、`({type` 0 字节误建文件、TEMP 截图）清零、后台 open job 停止；仅余既有未跟踪 bun.lock（未纳入提交），链路终止不排下一跳。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7138",
  "source_extraction_id": "a4226318dbd8423d8328c06502986278",
  "version": 4,
  "memory_type": "entities"
}
-->