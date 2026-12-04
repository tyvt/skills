# 禅道缺陷 7264
苏州市房地产监测V3机构注册页「平台使用协议」弹窗中配置的协议内容不换行的缺陷，根因已确认、修复计划已批准，代码由下一跳实施。

## 现象与链路
- 禅道地址：`http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7264`。
- 现象：机构注册页「平台使用协议」弹窗中 `platform.usage.agreement` 配置的协议内容（`（一）～（五）`）挤成一段，既无换行也无字面 `<br>`（禅道两张截图原图已确认）。
- 链路：`参数设置` 配 `platform.usage.agreement` → `GET /system/config/getByKey/{key}` → `src/utils/agreementContent.js:22` 取 `res.data` → `PlatformAgreementDialog.vue:10` 用 `v-html` 渲染。
- 前端响应链（`jsonParseSafeIds`、`apiV3Normalize`）确认不做 HTML 转义；`getAgreementContent` 仅两个调用方且都是 `v-html` 弹窗，无纯文本调用方。
- dev 库只有 `szf.user.policy`、无 `platform.usage.agreement`（仅客测环境有）；UAT 8103 该配置缺失、弹窗为空，无法复现。

## 根因
- 2026-12-04 用户提供客测环境地址（9002，站点跳登录页但协议弹窗在机构注册页公开）后实机复现：接口返回纯文本 + `\n\n`（innerHTML 为中文加 `\n\n`，`brCount=0`、`pCount=0`）。
- `v-html` 渲染纯文本时 `\n` 被 HTML 折叠成空格，导致全挤成一段；根因与 `<br>` 无关。

## 修复计划与交接
- 计划改 `src/utils/agreementContent.js` 做换行归一化；审核 PASS（P0=0），构建基线 exit 0（仅 Sass 弃用告警），用户确认实施。
- 2026-12-04 会话累计等效成本 1.12M 越过 1.00M 硬交接档位，代码改动前按 P0 指令执行 session-handoff：链 `zentao7264-agreement-linebreak` hop 1→2（上限 10），新会话 16:49:41 投递并置于列表顶部。
- 交接文档：`D:\plan\苏州市房地产监测V3\HANDOFF-CHAIN-zentao7264-agreement-linebreak-hop1-20261204-1649.md`。
- 代码尚未改动；未完事项：`src/utils/agreementContent.js` 换行归一化 → eslint → 实机出图 → 用户确认 → 提交推送 + 回写禅道 7264（附图）。取数、定位、复现、审核均已完成，下一跳不重跑。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "禅道缺陷",
  "name": "zentao_bug_7264",
  "source_extraction_id": "d3b05e7e91d84798994c7613f7fae244",
  "version": 1,
  "memory_type": "entities"
}
-->