# 苏州租赁 H5 项目记录
苏州市区租赁一件事H5 是用于苏州租赁合同备案与产权核验开发的 uni-app H5 项目，本地通过 nginx 8202 和 hash 路由访问。

## 入口与关联记录
- 验证入口为 `http://127.0.0.1:8202/#/pages/leaseContract/propertyVerify`，曾以 390px agent-browser 验证。
- 部署记录见 deploy_env 环境卡，路由与界面变更见“租赁H5界面卡”，项目环境见 story1546 环境卡，全局工具与工作流守卫规则见 dev_tool_guardrails 卡。

## 范围说明
- 备案首页列表与 z-paging 布局细节拆分到“备案首页列表渲染”组件卡；接口渲染、真实接口与 Mock 排查拆分到“租赁 H5 真实接口”技术卡。


<!-- MEMORY_FIELDS
{
  "category": "软件项目",
  "name": "suzhou_lease_h5",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "version": 25,
  "source_extraction_ids": [
    "2cc548be2f76473a9f5676e6d152b9dd",
    "adbaf3165f5443798a902f8e15d2ceb7",
    "bd00b68faf754600acbed1b09bf7d831"
  ],
  "memory_type": "entities"
}
-->