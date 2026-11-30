# zhi2-mobile-shimin-h5-c-unlimited
苏住房 SFB 项目的 C 端 H5 前端仓库，以子模块形式由父仓 gitlink 引用。

## 仓库属性
- GitLab 项目路径：`gitlab.zhi.com/zhi-wuxi-shiqu-benefit-fe/zhi2-mobile-shimin-h5-c-unlimited`。
- 当前开发分支 `dev_wuxi-sfb`，子模块提交推送至 `origin/dev_wuxi-sfb`。
- 嵌套子模块结构：提交后需由父仓提升 gitlink（区别于非嵌套的 zhi2-mobile-query-h5-c-unlimited）。
- 生产地址 `https://wygl.wxwgzx.com:8989/szh5/sfb/#/`；部署面板无 sfb 登记、未部署 SFB 容器，本地 809x 为 portal 通用端口非本项目页。

## 关键代码与用法
- H5 跳转使用 `window.lightAppJssdk`；`navigation.show` 为全仓唯一用法、无既有参照，另有 backToApp、faceAuth 用法。
- `src/utils/portal.js` 含 `navigateToExternalUrl`、`resolveWebViewUrl`；`withVoteParams` 拼装 topicvoteid 与 backUrl。
- `usePortal.js` 含 `getOwnerDecisionToken`、`getOwnerDecisionVoteUrl`；`src/pages/home/index.vue` 挂载业主决策调试弹窗。

## 近期变更与待定
- 2026-11-30 回退当日把 H5 跳转改为 `navigation.show` 加 8 秒超时的改动，恢复 `window.location.replace(result.url)`；调试弹窗无 `import.meta.env.DEV` 守卫但按用户要求保留。
- 2026-11-30 子模块提交 `606626e` 推送 `origin/dev_wuxi-sfb`，远端 SHA 一致；父仓 gitlink 仍指向 `18aa0be`（tag `202611301400` 在该点），暂不更新。

<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "zhi2_mobile_shimin_h5_c_unlimited",
  "source_extraction_id": "180a803dc3e3439bae4a50e0e6ebf488",
  "version": 1,
  "memory_type": "entities"
}
-->