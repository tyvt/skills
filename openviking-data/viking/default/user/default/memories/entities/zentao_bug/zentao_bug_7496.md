# 禅道 Bug 7496
禅道缺陷 7496 是 benefit 协议终止按钮权限字符大小写不一致问题，2026-12-11 已由 tiany 回写为 resolved/fixed。

## 基本信息
- product=10、project=141、execution=142、openedBy=lichandan；回写后 assignedTo=lichandan。
- 分支 develop/v2.6.2-suzhufang；会话中出现提交 `6cb85c767`，最终工作区锚定 `2470a87b3338eafeac5ab3016df9d517d7759279`，回写备注记录短号 `2470a87b3` 的 fix(benefit) 协议终止 permsPrefix 小写。
- 相关权限标准：菜单/后端为 `benefit:pubRegulatoryAgreementEnd:*`，页面 businessName 为 `PubRegulatoryAgreementEnd`。

## 根因与修复
- 根因：按钮权限拼成 `benefit:PubRegulatoryAgreementEnd:submit/edit`，与标准小写权限不一致；提交接口 `/benefit/PubRegulatoryAgreementEnd/submit` 路径未改，但鉴权按小写权限字符。
- 修复：`pubRegulatoryStopAgreement/index.vue` 覆盖 `permsPrefix` 为 `benefit:pubRegulatoryAgreementEnd`；`pubRegulatoryStopAgreement/detail.vue` 的 `operation-btn-group` 增加 `permission-prefix`。
- 另有禅道 action 备注“更新前端代码，调整菜单权限字符，P小写”。

## 验证与回写
- 测试环境确认保存/提交不再提示“没有访问权限”。
- 上传截图 `zentao7496-perms-fix-20261211-113800.png` 得到 fileID 26798（png），备注内嵌 `<img src="{26798.png}" ... fileID=26798>`。
- SQL 序列由 `zentao-resolve.mjs` 生成，使用新禅道 DBX session `mcp-session-42e3e992-84f4-4141-a5f0-2c7dcfff711b`，事务状态 active；UPDATE zt_bug、INSERT zt_action 及附件挂接语句均返回受影响 1 行。
- 查询结果显示 bug 7496 为 status=resolved、resolution=fixed、assignedTo=lichandan；zt_action 有 tiany/resolved 于 2026-12-11 11:44:42，lichandan/activated 于 2026-12-11 11:14:44。


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7496",
  "source_extraction_id": "ee57eabde43b4ae4bd2a036058d45de2",
  "version": 1,
  "memory_type": "entities"
}
-->