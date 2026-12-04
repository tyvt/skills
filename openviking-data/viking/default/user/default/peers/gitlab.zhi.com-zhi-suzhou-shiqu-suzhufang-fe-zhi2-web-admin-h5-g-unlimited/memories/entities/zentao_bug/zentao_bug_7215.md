# ZenTao Bug 7215
禅道缺陷 7215 是姑苏维修资金电梯消防开户详情「新增开户明细」弹窗左侧树楼幢/单元文字标签缺失问题（chain `bug7215-elevator-tree-label`）；截至 2026-12-03 hop2 已完成前端 label 兜底改动并通过 eslint/build 静态检查，链路终止；未实机验证、未提交、未回写禅道。

## 现象与定位
- 禅道链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7215`，分配给 tiany，type=codeerror，无评论，steps 263 字符，附件截图 25523.png 下载到 D 盘缓存。
- 页面为姑苏维修资金电梯消防开户详情 →「新增开户明细」弹窗，左侧树「绿城玫瑰园」下楼幢节点只显示复选框、文字标签全为空（截图红框处）；截图使用姑苏维护测试专属网关，不在 deploy-panel registry 中。
- 用户授权「无浏览器验证直接改，不提交不回写禅道」。
- 组件 `zhi2-web-admin/src/views/maintenance/components/OpeningBuildingDialog.vue`：左侧 `el-tree`（第 10 行）懒加载 `loadNode`（第 408 行）；标签函数（212–218 行）`label: (data, node) => data[['name','name','name'][node.level - 1]]`，三级全部取 `data.name`。
- 电梯详情页 `OpenDetailTable.vue:27` 覆盖 `tree-url="/maintenance/openaccdtl/propertyProjectBuildTreeList" leaf="1"`；label 映射在各项目副本一致，属数据依赖问题。

## 后端根因
- `TMfOpenaccDtlServiceImpl.projectBuildTreeListById()`（苏住房后端 :500-550）给二级楼幢节点写 `tempMap.put("name", buildingName)`。
- `queryBuildingNameListTwo` 中 `buildingName = nvl(POLICE_NO, CONSTRUCTION_NO)`；两列皆空则前端 `data.name` 为空 → 复选框在、文字无；表位于 `ZHISHU_BUILDING` schema。
- 本地后端 `propertyProjectBuildUnitTreeList` 是 `return null` 桩（:468）；部署的姑苏后端实现不在本地仓。

## 验证阻塞与交接
- 三重验证门卡住：agent-browser 打开姑苏域名报 `net::ERR_BLOCKED_BY_CLIENT`（换端口/白名单无效）；curl 可访问但登录要验证码（`{"code":500,"msg":"验证码不能为空"}`）拿不到 token；DBX「苏住房测试」`T_MF_OPENACC` 无该站点 id=64 数据。
- 2026-12-03 P0 成本触顶按 session-handoff 交接；文档 `D:\plan\苏住房G\HANDOFF-CHAIN-bug7215-elevator-tree-label-hop1-20261203-1328.md`（9 节，chain_id/bug7215-elevator-tree-label，hop=1/maxHops=10，§4 列未完成项）。
- 下一跳 `schedule-8a9e088b-d6d6-4cf6-8429-790f14160f25`，13:29:17 投递，`target=new_once`；4 个遗留后台 job 全部 kill。
- 下一跳（hop2，本会话 2026-12-03）待办已完成：`OpeningBuildingDialog.vue` 的 `treeProps.label` 保留 `node.level` 索引取值，为空时依次兜底 `buildingName→unitName→projectName`（实际 222-226 行），diff 仅此 1 文件（+2/-1），已汇报。
- 静态检查：单文件 eslint 通过（exit 0）；build-gate 强拦后补跑 `npm run build` 通过（exit 0），无编译错误（仅既有 Sass @import 弃用告警）。
- 未做/收尾：未实机验证（用户本轮豁免）、未 commit/push/回写禅道（按授权）；链路第 4 节未完成项清空，链路终止不排程。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7215",
  "source_extraction_id": "ffcdbdf52a1d4765b571cd6f22269875",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->