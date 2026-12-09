# 禅道缺陷 7258 门户票据免登闪登录页
苏住房防汛C端门户点子应用后先闪登录页再进首页的缺陷，2026-12-04 完成修复、构建与提交推送，按用户明示未回写禅道、由用户部署自验。

## 问题与目标
- 禅道 bug7258：门户点子应用后，目标应用苏住房防汛C端先闪登录页再进首页。
- 目标：门户票据免登期间隐藏登录页、直达首页。
- 用户明示「改完直接提交推送，我自己部署后验证」，前端验证门例外，不代跑 agent-browser/截图/禅道回写。

## 方案与改动
- 改动落点 `D:/repository/苏住房防汛C端`，dev 分支，共 3 文件。
- `src/utils/portalTicketGate.ts`：新增门闩 ref。
- `src/App.vue`：票据换 token 期间置/释门闩。
- `src/pages/login/index.vue`：门闩未释放时隐藏登录页，避免闪现。
- 禅道详情/附件、根因定位、计划审核、3 文件修复落盘在交接前已完成，不重跑。

## 验证与交付
- `npm run build` exit 0（DONE Build complete，编译通过）。
- `npm run typecheck` 失败，错误全部来自基线既有文件（store/user.ts、utils/index.ts、authInfo.ts、responseDecrypt.ts、watermark.ts），本次 3 文件零错误，按交接约束未扩大修复范围。
- 提交推送 `d7633e0`（802b076..d7633e0 dev -> dev），分支 dev → upstream origin/dev，工作区干净。
- 禅道未回写；待用户部署后自验，如需回写禅道提供验证结果即可。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7258",
  "source_extraction_id": "2832c2f305ce40f28617c1cc3124c376",
  "version": 1,
  "memory_type": "entities"
}
-->