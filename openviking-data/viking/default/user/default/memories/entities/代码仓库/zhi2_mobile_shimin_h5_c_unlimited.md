# zhi2-mobile-shimin-h5-c-unlimited
苏住房 SFB 项目的 C 端 H5 前端仓库，以子模块形式由父仓 gitlink 引用。

## 仓库属性
- GitLab 项目路径：`gitlab.zhi.com/zhi-wuxi-shiqu-benefit-fe/zhi2-mobile-shimin-h5-c-unlimited`；当前开发分支 `dev_wuxi-sfb`，子模块提交推送至 `origin/dev_wuxi-sfb`。
- 该仓为嵌套子模块结构：提交后需由父仓提升 gitlink，区别于非嵌套的 `zhi2-mobile-query-h5-c-unlimited`。
- 生产地址 `https://wygl.wxwgzx.com:8989/szh5/sfb/#/`；部署面板无 sfb 登记、未部署 SFB 容器，本地 809x 为 portal 通用端口而非本项目页。
- 容器内 H5 跳转应使用 `window.lightAppJssdk.navigation.show`（曾为全仓唯一用法、无既有参照），另有 `backToApp`、`faceAuth` 用法。

## 关联主题
- 业主决策表决外跳排查与 2026-12-01 前的实现另记在 `owner_vote_jump`；2026-12-02 中转页桥接另记在 `vote_bridge_storage`；外跳 URL 解码核查另记在 `external_webview_decode`。


<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "zhi2_mobile_shimin_h5_c_unlimited",
  "source_extraction_id": "b1aa989a84394db082085a88a770881d",
  "version": 11,
  "memory_type": "entities"
}
-->