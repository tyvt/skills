# login navigation（实体记录）


# login_navigation
zhi2-mobile-shimin-h5-b-unlimited 中的登录导航流程，用于在登录或票据兑换后路由用户。

## 路由与端点
- 2026-12-07，本地浏览器在 `#/pages/login/index` 显示登录页；`src/api/index.js:120` 引用了 `/pages/login/index`，`src/api/security.js:71` 提交了 `/security/ctAuth/loginOrSign`，`src/api/security.js:99` 提交了 `/security/ctAuth/wechat/login`。

## 目标选择
- `prepareLoginTarget` 会在缺失或 `G` terminalType 且 `userStore.restoredSelectedProject` 存在时映射到 `home`，否则映射到 `complex`；`B` 会拉取 `complexPage({pageNum:1,pageSize:1,bizState:'2'})`，把第一行设为项目，若无则报 `当前账号暂无可用小区`。
- `navigateToTarget` 切换到 `/pages/home/index`，或用 reLaunches 打开 `/pages/complex-select/index?from=login`。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "auth_flow",
  "name": "login_navigation",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->