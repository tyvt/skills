# zhi2-mobile-shimin（实体记录）
该项目是苏住房业主端 H5/uni-app Vue3 应用，处理业主倡议和签名，位于 `D:\repository\苏住房C\zhi2-mobile-shimin`，后端事务/推送服务在 gitlab.zhi.com。

## 身份与来源
- 子模块 main-v2.1/mp/sfb 的 gitlink 为 2a8d1eb7（父 f5212d5）、e3635bf3（父 4ddde2c）、b5ab9af6（父 b43c13b）；父仓库为苏住房C，GitLab 路径 `zhi2-mobile-shimin-h5-zhishu-c-unlimited`，gitlink 为 `suzhou-shiqu-suzhufang-main-v2.1`、`suzhou-shiqu-suzhufang-main-v2.1-mp`、`dev-sfb`。
- 项目覆盖二手房、新房、贷款指南和政策页；没有 baseline；来源包括 Cursor session `fd000b83-ec69-43c3-8313-394ae8ba40c3`；验证在苏住房C 中完成，证据为 `extracted source=cursor project=苏住房C`。
- 2026-11-09 防汛 C 端 `suzhufang-fe/zhi2-mobile-query-h5` 引用它实现首页/我的页；2026-11-28T20:22:22+08:00 的有效审计确认 menuRouteMap/propose-new 指向苏住房 C/szffluzm 和 zhi2-mobile-shimin，结构与迁移描述有效。

## 迁移与环境
- 为榆林业主倡议新增 propose-new：list、create、proposal-item-detail、detail、detailResponse、SignBoard、CancelPopup、DecisionList 和 utils.js。
- 报告描述四步签名：addAppSuggest 顶层 `signatureUrl`，cancelSuggestV2 撤销 `signatureUrl`，appSuggestResponse 的 `suggestResponseStatus` 1/2 加 `signatureUrl`。
- 旧 propose 页面被替换，menuRouteMap.js/pages.json 指向 propose-new；工单模块从榆林小程序迁移；property.js 迁到 `/property/workOrder/app/` 接口，覆盖 index、add、submit、五个页面和 RepairCard。
- `build:mp-weixin` 因既有 ZsPaging.vue 错误在干净 HEAD 上失败；pre-commit lint-staged 因父工作区模块缺失失败；提交使用 `--no-verify`。
- Gitee 是废弃个人 fork，正确目的地是 gitlab.zhi.com 的 origin；部署使用 nginx UI/admin 端口 9000、站点 `家园区一网通办H5.conf`、目录 `D:\nginx`、listen 8093、base `/wechatapph5/`、root 为项目 dist；主分支为 dev-v；bun 和 eslint 装在父根目录，需要在那里运行。

## 构建与脚本
- 项目只构建 mp-weixin（package.json:5-6），无 H5/App 目标；构建输出到父仓库 `../dist`（苏住房C/dist），而 nginx 服务 zhi2-mobile-shimin/dist，因此本地浏览器验证前需要同步。
- package.json 名为 `uni-preset-vue`、版本 `0.0.0`；`dev` 为 `uni -p mp-weixin --outDir ./dist`；`build` 依次为 `uni build -p mp-weixin --outDir ../dist`、prune-main-static.mjs、merge-main-leaks.mjs、relocate-datetime-picker.mjs、relocate-z-paging.mjs、relocate-uni-icons.mjs、restore-main-vendor-deps.mjs、prune-component-wxss-leak.mjs、validate-dist.mjs、prune-orphan-assets.mjs。
- 其它脚本：`compress:images`=`node scripts/compress-images.mjs`，`size:main`=`node scripts/size-main-package.mjs`，`size:owner`=`node scripts/size-owner-package.mjs`，`lint:fix`=`eslint --ext .js,.vue src/ --fix`，`type-check`=`vue-tsc --noEmit`，`prepare`=`husky install`；lint-staged 对 `src/**/*.{js,vue}` 运行 `npx eslint --fix`。
- 运行时依赖包括 @dcloudio/uni-app、uni-components、uni-h5、uni-mp-weixin 3.0.0-3080720230703001，@dcloudio/uni-ui 1.4.28，dayjs 1.11.9，echarts 5.4.1，md5 2.3.0，pinia 2.0.32，vue 3.2.45，z-paging ^2.8.8。
- QuestionDetail 位于 pages_my 的 `#/pages_my/onlineService/QuestionDetail`；新闻详情也以 `pages/news/detail` 存在。

## 验证与参考
- mp-weixin 的 wxss/wxml 输出不能在浏览器中渲染，因此 agent-browser 真机截图不可用。
- 验证使用构建加 wxss/wxml 产物双重检查；长标题、小屏和系统字体放大的真机视觉验收由人工完成。
- 构建检查包含零损坏组件引用和 validate-dist 检查。
- 包体检查通过：MAIN upload estimate 2007.2KB，pages_owner upload estimate 2037.1KB。
- 访问日志细节、技术模式、UI 先例和事故见 `registros_zhi2_mobile`；规划约定、前端验证门和苏住房C 写入门见 `plano_suzhufang_c`。


<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi2_mobile_shimin",
  "source_extraction_id": "a99e9a3db5ff4d4d8d3c56378ca819aa",
  "version": 35,
  "memory_type": "entities"
}
-->