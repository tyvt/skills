# 禅道缺陷 7148
信息报送备案详情页「工程进度名称」显示原始字典码「0」而非中文标签的根因、修复与交接状态。

## 根因与修复
- 根因：`detail.vue:290-294` 与 `changeDetail.vue:341-344` 的 `contentInfo` 将「工程进度名称」声明为 `type: 'tag'` 但未传 `options`，`dict-tag.vue:84-85` 无匹配项时回退显示原始码「0」。
- 字典 `project_Progress_Name` 已由 `initDict()` 通过 mixin 的 `immediate: true` watch 加载，选项存在但未传给 `dict-tag`。
- 修复：两文件各加一行 `options: this.projectProgressNameOptions`；修复计划评审 80/100 通过，用户已确认。

## 验证状态
- 2026-12-01：`npx eslint` 0 errors（21 个既有 `prefer-zs-components` warnings 与本次无关），`npm run build` exit=0。
- UAT（127.0.0.1:8103）登录成功，但信息报送备案详情页实机截图验证未完成；前端验证门未过，未提交/推送/禅道回写。
- 并发会话 bug7147 在同两文件有未提交改动（`unit:'元'→'万元'`，line 300/351）；提交时 `git add -p` 只暂存两处 options 行以避开。

## 交接
- 2026-12-01 交接文档：`D:\plan\苏州市房地产监测V3\HANDOFF-CHAIN-bug7148-projectprogress-dict-hop1-20261201-1637.md`。
- 下一跳排程 16:36:26 投递（new_once，hop1/10），chain_id=`bug7148-projectprogress-dict`。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "禅道缺陷",
  "name": "zentao_bug_7148",
  "source_extraction_id": "a517fbd0b6ae48eaa1d250c9323bf8d1",
  "version": 1,
  "memory_type": "entities"
}
-->