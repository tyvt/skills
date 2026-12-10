# zhi1-mobile-shimin-h5-zhishu-c（实体记录）
Kunshan Wugang C 端是一个 uni-app 和 Vue 3 H5 项目，其 GitLab 路径为 `gitlab.zhi.com/zhi/suzhou/kunshan/wuguan/fe/zhi1-mobile-shimin-h5-zhishu-c-unlimited`，主分支为 `main`。

## 项目配置与审计
- 包管理器是 npm；H5 构建使用 `npm run build`，小程序构建使用 `npm run build:mp`。
- 个人中心页面是 `src/pages_home/personal.vue`；vConsole 工具位于 `src/utils/vconsole.js`，且 `vconsole` 已是项目依赖项。
- 在本地，该项目通过端口 8190 上的独立 nginx 站点部署。
- 2026-11-29T10:12:22+08:00 的审计有效：昆山市民的 `.git/config` remote 与 `gitlab.zhi.com/.../zhi1-mobile-shimin-h5-zhishu-c-unlimited` 匹配，vConsole、`pages_home/personal` 和 `build:mp` 的命中记录确认了项目详情。

## 已知问题与遗留项
- `npm run build:mp` 因一个既有的 axios adapter 解析问题而失败（来自 `node_modules/axios-miniprogram-adapter` 的 `axios/lib/core/createError`），与该变更无关。
- worktree 中已有的 `.npmrc`/`vite.config.js` 更改和 untracked files 早于本次会话，未包含在 feature commit 中。

## 关键提交
- 2026-11-27，commit `4600470` “feat: personal center avatar taps 10 times to open vConsole console” 已推送到 `origin/main`。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi1_mobile_shimin",
  "source_extraction_id": "b1cf2e9c22244fffa24714be5957cac9",
  "version": 6,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi1_mobile_shimin",
  "source_extraction_id": "b1cf2e9c22244fffa24714be5957cac9",
  "version": 6,
  "memory_type": "entities"
}
-->