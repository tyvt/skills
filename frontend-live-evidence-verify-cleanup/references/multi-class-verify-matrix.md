# 多类页面验收汇总表（模板）

复制到汇报或 handoff 前填写；每一行一类场景（业务码 / 路由 / 附件配置 / 交互门禁）。

| 类型 | 标识（业务码或路由键） | 状态 | 证据 |
|------|------------------------|------|------|
| normal | 080333 | 已验证 | 相关资料页截图，含目标 PDF 名 |
| option | 080353 | 已验证 | 全页截图 + 视觉回读文件名列表 |
| electSup | qwqewq | 无法验证（豁免） | 库表 T_APPENDIX 行存在；账号 405 无法进详情 — 写清单据 id 与接口码 |
| elevator | jjkkh | 无法验证（豁免） | dev 无 REL_BUSINESS_TYPE 对应单据 — 写清查询结论 |
| revoke-popup | propose-detail | 部分已证（缺实数据） | 已证：dist `pages_owner-…-detail.<hash>.js` 含 `onConfirm`；cache-bust 后加载同名 chunk。未证：库无 >24h 且 0/3 倡议；before vision 无「无法撤回」弹窗 — 用户门 pending |

**状态取值**：`已验证` | `无法验证（豁免）` | `部分已证（缺实数据）` | `待补测`

**证据列**：截图路径（验收前）、自检一句话、dist 扫描/fix 标记、已加载 asset URL、或旁证 SQL/HTTP 码；勿编造未执行的截图或未加载的 chunk。

## 无实数据：已证 / 未证（handoff 必填）

| 项 | 已证 | 未证 |
|----|------|------|
| 部署 | robocopy 目标路径、新 chunk/CSS 文件名 | — |
| 加载 | cache-bust URL、`eval` 列出的 stylesheet/script href | 仍命中旧 hash |
| 包体 | grep/扫描：绑定名、`onConfirm`、关键文案在 dist | 修复未进产物 |
| 交互/UI | 真实点击路径截图 + vision 见弹窗 | 仅 setupState 仍无弹窗；无「我要撤回」等入口 |
| 用户门 | `ask_user_question` 选通过 | pending / 未问 |

下一跳待办写：找符合条件的业务单据、造数、或用户接受缩小范围验收。

## 自检提问示例（vision）

- 「逐字列出页面可见的文件名；是否出现 `<目标串>`？」
- 「数出附件配置组数量；是否至少 N 组（说明 N 的构成）？」
- 「是否出现标题为『无法撤回』的弹窗？是否能看到 24 小时相关文案与确认按钮？」

## 用户门（选项示例）

- 通过（继续还原 nginx / 提交关票 / 清理）
- 通过（仅接受包体 + 关闭链路证据，实数据弹窗待补）
- 不通过（说明缺截图、换账号、造 dev 数据、补 dist 同步等）

仅在用户选含「通过」的选项后执行路由还原与 `Remove-Item` 临时截图；选「待补」类选项时保留截图路径写入 handoff。
