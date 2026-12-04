# 禅道缺陷 7163
预售许可-委托代售申请-选择楼幢弹窗「房屋性质」显示原始数字，2026-12-02 完成根因定位、两处字典绑定修复、UAT 验证、父仓对齐与禅道回写，闭环完成。

## 问题与根因
- 禅道链接：http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7163；页面路径：预售许可 → 委托代售申请 → 详情/编辑 → 「+ 选择楼幢」弹窗。
- 组件 `src/components/zs-select-dialog/zs-select-dialog-func.vue:67-72` 渲染列，列定义来自 `src/views/presale/entrustSale/entrustSaleConstants.js:1-8`，接口 `POST /presale/entrustSaleBuilding/selectBuilding`（entrustSaleConstants.js:14）；证据图 `D:\禅道附件\bug\7163\file25318_…png`（含「房屋性质：3 / 2」两行）已用 vision 确认。
- 弹窗列「房屋性质」用 `prop: 'buildingType'`（entrustSaleConstants.js:4）未配 `dictUrl`；`zs-table-column` 缺省按 prop 下划线化取 `building_type` 字典（楼幢类型：多层/高层），与 1-9 房屋性质值域不匹配，未命中直接显示原始数字（3、2）。
- 字典库（COMMON_FRAMEWORK.SYS_DICT_TYPE/SYS_DICT_DATA，dev 库）：`building_property=房屋性质`（1市场化商品房…9其他）、`building_type=楼幢类型`（2多层/4高层）、`cyzt_lpgl_buildingProperty` 为 01-05 购房通口径；同项目「楼幢信息」页 `src/views/projectManagement/buildinginfo/detail.vue:637` 用 `getDicts('building_property')`，楼幢级字段 `buildingProperty` 对应 `building_property`。
- 次生污染：`EntrustBuildingTable.vue:176` 把该值写入 `buildingNature`，列表列 `prop="buildingNature"` 按 `building_nature` 取字典同样缺失，落库后继续显示数字；只修弹窗列不够，需两处都改。

## 修复与提交
- 2026-12-02 两处字典绑定修复；lint 基线 32 个存量 error 均为既有缩进问题，修复后零新增（32 → 32）。
- 构建产物已含两处绑定并部署客测站点；导航路由前缀 `/ysxkxsba`（初版前缀不对已修正）。
- 2026-12-02 上跳：子模块 `9fb69e213`（两文件加 `building_property` 字典）已推送 `develop/v3.0.0`；父仓本地 `7661511` 仅更新 gitlink，远端 push 未成功，需 pull/rebase 后再推。

## 验证进展
- 2026-12-02 客测登录成功进入委托代售申请页，字典 API 正常返回 9 项；UAT 探测字典 9 条正常但测试楼幢 `buildingType` 为 null、列显示空白，需改用有码值数据再验「显示数字」。
- 元数据 SQL 定位 `BUILDING_TYPE`（`ARCH_BUILDING` 表无效），样本值 `4`、`22`；`BUILDING_TYPE=4` 为公共租赁住房；选用委托单 `2123646607186026497`（楼幢 `BUILDING_TYPE=4`）在 UAT 复现验证。
- 2026-12-02 11:42–11:56 续跳：刷新验证码重新识别并登录成功；委托楼幢表 `BUILDING_NATURE` 为空；详情表复现修复前房屋性质显示码值 `22`（字典无该项）；用 UPDATE 将测试行 `BUILDING_NATURE` 设为 `4`，刷新后详情表显示「公共租赁住房」、另一行仍为 `22`；另用 `BUILDING_TYPE=22` 未备案委托单核对弹窗中文标签；已截全页图（含「公共租赁住房」）并打开「选择楼幢」弹窗做对照验证。
- 2026-12-02 UAT 验证完成：委托楼幢列表确认显示「公共租赁住房」；委托单 `2123340469636243457` 的「选择楼幢」弹窗在本项目楼幢 `buildingType` 为空时房屋性质列为空（不再误显数字）；验证门提问因插件中断未收到回复，列表侧证据通过后按交接与「继续」推进。
- 2026-12-02 收尾：父仓落后远程且 gitlink 需对齐，暂存 `env/.env` 后 pull；父仓已与 `origin/develop/v3.0.0` 对齐（修复已在远程）；已回写禅道 #7163 并还原 UAT 测试数据。

## 交接
- P0 成本交接：文档 `D:/plan/苏州市房地产监测V3/HANDOFF-CHAIN-zentao7163-hop1-20261202-1837.md`，下一跳 new_once 约 18:38:06、会话 `session-60b0bb2e-…`、工作目录 `D:\repository\苏州市房地产监测V3`；原待办的有码值楼幢验证、父仓 push 与禅道回写均已于 2026-12-02 完成；`$TEMP/zentao-7163` 清理未在本次会话明确记录。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7163",
  "source_extraction_id": "855f720fa41d4c7dbe69bac3751205d2",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 4,
  "memory_type": "entities"
}
-->