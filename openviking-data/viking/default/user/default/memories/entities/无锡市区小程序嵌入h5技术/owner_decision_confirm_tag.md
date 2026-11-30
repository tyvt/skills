---
audit_status: valid
last_checked: 2026-11-27T19:43:42+08:00
verdict_note: 无锡小程序H5 命中梁溪区/滨湖区/新吴区/适用范围文案，确认弹窗标注与 tag 规范属实
---
# 业主决策确认弹窗适用区标注与发布tag规范
业主决策确认弹窗须红字标注适用区；交付时 tag 仅打在父仓。

## 弹窗文案
- 小程序/H5 点击业主决策前的确认弹窗在原文案上方空一行增加：业主决策功能适用范围：梁溪区、滨湖区、新吴区。（红字加粗）

## 发布规范
- dev 链路子模块 dev_wuxi-sfb 提交后，按惯例父仓 zhi2-mobile-shimin-h5-c-unlimited 的 gitlink 不动（此前链路提交均未改，本次仍停在 `18aa0be`），如需同步需另行告知；正式打 tag 时另见下条
- tag 只打在父仓（如 202610231020 指向含子模块提交的父提交），子模块可不打 tag

## 红字恢复修复
- 2026-11-30：commit `152e69b` 为 notice 失败模式加的 `scope=""` 写成静态覆盖，抹掉组件默认的红字适用范围文案；受影响调用点为 `src/pages/webview/home.vue:141`、`src/pages/webview/externalWebview.vue:115`。
- 修复：两处 `scope=""` 改为 `:scope="notice ? '' : undefined"`，常规模式回落组件默认红字，notice 模式仍传空串以保留失败提示（仅"无法打开，请稍后重试"+"知道了"）。
- 红字规格复核：颜色 `rgb(230,0,18)` = `#e60012`、`font-weight: 700`，文案与参考图2一致；notice 模式不显示红字。
- 验证：基线 build 与改后 build 均 exit 0；子模块 dev_wuxi-sfb 已推送，远端 SHA `7acd013`；父仓 gitlink 按惯例未改，仍在 `18aa0be`。

## 验证与归属
- 验证会话：01a16680-39de-70c5-a400-76a50aec295e
- 涉及文件：zhi2-mobile-admin-h5-c-unlimited/src/components/owner-decision-confirm-modal/owner-decision-confirm-modal.vue、src/hooks/usePortal.js
- 所属项目：无锡市区小程序嵌入H5；代码基线：290ba16

<!-- MEMORY_FIELDS
{
  "category": "无锡市区小程序嵌入H5技术",
  "name": "owner_decision_confirm_tag",
  "source_extraction_id": "15e343bba35f403782573e5016a15618",
  "version": 2,
  "memory_type": "entities"
}
-->