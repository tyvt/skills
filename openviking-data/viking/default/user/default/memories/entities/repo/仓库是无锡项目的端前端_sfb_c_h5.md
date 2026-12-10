# zhi2-mobile-shimin-h5-c-unlimited（实体记录）
zhi2-mobile-shimin-h5-c-unlimited 仓库是无锡 SFB 项目的 C 端 H5 前端，作为嵌套 submodule 由父仓库的 gitlink 引用。

## 仓库属性
- GitLab 路径：`gitlab.zhi.com/zhi-wuxi-shiqu-benefit-fe/zhi2-mobile-shimin-h5-c-unlimited`；当前开发分支 `dev_wuxi-sfb`；submodule 提交推送到 `origin/dev_wuxi-sfb`。
- 这是嵌套 submodule 结构：在这里提交后，父仓库必须更新 gitlink，与非嵌套的 `zhi2-mobile-query-h5-c-unlimited` 不同。
- 生产地址 `https://wygl.wxwgzx.com:8989/szh5/sfb/#/`；部署面板没有 SFB 条目，没有部署 SFB 容器，本地 809x 端口是通用门户端口，不是该项目的页面。
- 容器内 H5 导航应使用 `window.lightAppJssdk.navigation.show`；它曾是该仓库中唯一的使用案例，且没有现成参考，不过同时也存在 `backToApp` 和 `faceAuth` 的用法。

## 相关主题
- 2026-12-01 之前的业主决策投票跳转调查与实现记录在 `owner_vote_jump`；2026-12-02 的过渡页桥接记录在 `vote_bridge_storage`；外部 WebView URL 解码检查记录在 `external_webview_decode`。

<!-- MEMORY_FIELDS
{
  "category": "repo",
  "name": "sfb_c_h5",
  "source_extraction_id": "06f1f9392ce54dce99628f61462b27ff",
  "version": 12,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "repo",
  "name": "sfb_c_h5",
  "source_extraction_id": "06f1f9392ce54dce99628f61462b27ff",
  "version": 12,
  "memory_type": "entities"
}
-->