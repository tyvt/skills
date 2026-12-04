# xishan-owner-h5（无锡锡山物管 C 端业主 H5）
无锡锡山物管 C 端（业主端）H5 项目，含业委会选举/表决页面；GitLab 工作区标识 gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited，部署面板注册名 `xishan-owner-h5`，本次改动活跃分支 `main-feature-v2`。

## 代码结构
- 业主端页面在 `pages_ownerV2/`，旧版在 `pages_owner/`；两处各有 `decision/components/DecisionList.vue`，二者渲染业务类型方式不同。
- `getDictLabel`（utils/index.ts:128-137）把 dictValue 映射为 dictLabel；字典 key `decision_business_type`，值「2」对应「业委会选举表决」。
- `pages_ownerV2/elect/index.vue` 为业委会选举列表页，第 39 行导入 DecisionList 组件（历史曾误引旧版，详见禅道缺陷 7245）。

## 表决模块（V2）
- `src/pages_ownerV2/decision/` 按 `decisionType` 分为三套实现：`NORMAL`→generalVote→`decision/common/`，`OPTION`→optionVote→`decision/optional/`，`SORT`→sortVote→`decision/sort/`。
- `decision/index.vue:101` 拉取 `decisionTypeList: ["NORMAL","OPTION","SORT"]`，`:125-134` 按类型路由到三个子目录；`decision/detail.vue:157-170` 将三类型映射为 generalVote/optionVote/sortVote；`decision/form.vue:6-10` 按 `decisionType` 挂载 StepChooseCommon/Optional/Sort。
- 三个子目录各有 `detail.vue / form(StepChoose) / DecisionRecord / DecisionResult / ResultStatistics` 完整页面链。
- H5 V2 无以“多议题 / multiply”命名的页面；严格意义的多议题表决（含表决项表格 `VotingItemsTable`）属于 G 端后台，不在本 H5 仓库。

## 环境与验证约束
- 本地站点返回 HTTP 200；agent-browser 可经 cmd.exe 截图，但 a11y 快照在 uni-app 页面会挂起，CLI 独立运行时易因残留守护进程挂起。
- 选举列表需灵犀（企业微信）SSO 登录，部署面板未登记测试账号；纯浏览器自动登录缺 OAuth 参数无法完成。
- 登录态持久化到 `uni.setStorageSync('user', ...)`；agent-browser 支持 `network route` 自定义响应体，可 mock 接口绕过登录验证组件渲染。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "xishan_owner_h5",
  "source_extraction_id": "4a0aa3ba9d3a45ea9a7c9843c9ed85a5",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->