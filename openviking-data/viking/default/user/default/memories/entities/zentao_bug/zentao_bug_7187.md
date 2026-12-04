# 禅道缺陷 7187 分组标题修复
惠山二期G zhi2-web-admin（前端子模块 zhi2-web-admin-h5）的禅道缺陷 7187 于 2026-12-03 完成修复、推送并在禅道 resolved；分组标题由错误的「1选1」改为「候选人数选拟选举人数」（如 3选1）。

## 问题与根因
- 缺陷链接：`http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7187`。
- 问题：业委会选举的配置分组标题错误显示为「1选1」，应显示候选人数选拟选举人数。
- 根因：`CandidateConfigTable.vue:14-15` 把「X选Y」两侧都用了 `committeeCandidateNum`。
- 位置：`zhi2-web-admin/src/views/autonomy/election/components/apply/CandidateConfigTable.vue#L14-L15`。

## 修复与提交
- 修复模板：`{{ (item.ownerCommitteeCandidateList || []).length }}选{{ item.committeeCandidateNum }}`，左侧取候选人数，右侧取拟选举人数。
- 同文件另有 `canEditGroup` 改动（与 7187 文案无关），一并落在本次子模块提交里；提交时仅纳入 Bug 7187 相关文件。
- `npm run build` 改前、改后均通过。
- 子模块 `zhi2-web-admin` 提交 `80b4cd88d`，已推送到 `origin/develop/v2.6.2-xishan`；父仓 `7315acf` 更新 gitlink 并已推送。
- 禅道 7187 已 resolved，指派回报者张国坚；备注含根因、改动点、提交 SHA。

## 验证与待办
- 本地 `http://127.0.0.1:8193/` 登录受验证码/遮挡层影响，未进入业委会选举详情；处理中曾改用 `captcha-login` 脚本闭环登录，浏览器跳错误页后重开仍未进入业务页。
- 已确认构建产物含正确模板，并按用户确认以源码 + `dist` 模板验收。
- 验证证据截图：`C:/Users/Administrator/AppData/Local/Temp/zentao-7187-verify-20260309-083600.png`。
- 建议在测试环境再点「配置分组」确认「3选1」；登记面板仅有 `xishan-v2-g/local`，无 `test` 环境记录。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7187",
  "source_extraction_id": "210d45411dd84afabfaa82d215f95d23",
  "version": 1,
  "memory_type": "entities"
}
-->