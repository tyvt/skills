# z-paging
uni-app 分页组件库，提供列表分页、下拉刷新与滚动加载能力。

## 基本信息
- 版本 2.8.8，发布日期 2025-08-29，作者 ZXLee，邮箱 admin@zxlee.cn。
- 文档地址 https://z-paging.zxlee.cn；GitHub 地址 https://github.com/SmileZXLee/uni-z-paging；DCloud 插件地址 https://ext.dcloud.net.cn/plugin?id=3935。
- 反馈 QQ 群 343409055。

## 技术实现
- 核心组件 `z-paging.vue` 基于 `scroll-view` 实现，支持下拉刷新、滚动到底加载、页面滚动模式（usePageScroll）、聊天记录模式（useChatRecordMode）与二楼 F2 插槽。
- 拦截器 `js/z-paging-interceptor.js` 定义 `FetchParams`、`FetchResult` 两个 key，提供 `handleFetchParams`、`_handleFetchParams`、`handleFetchResult`、`_handleFetchResult` 四个函数拦截并处理 fetch 参数与结果。

## 使用情况
- 该库安装在 `D:\repository\苏州市区租赁一件事H5\node_modules\z-paging\components\z-paging\`，供苏州市区租赁一件事H5项目使用。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "前端组件库",
  "name": "z_paging",
  "source_extraction_id": "935acd61e7a240e09136809f9b1cbc99",
  "version": 1,
  "memory_type": "entities"
}
-->