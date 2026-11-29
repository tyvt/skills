---
audit_status: valid
last_checked: 2026-11-29T10:17:53+08:00
verdict_note: 命中 h5RouteMap、openH5、workbench、from=handheld，禅道2953 工作台入口与跳转描述属实。
---
# 禅道任务2953工作台新增入口及跳转
禅道任务2953/story1548要求在工作台与H5端落地四项入口、筛选和跳转改动，相关代码与验证已完成但提交回写仍待处理。

## 需求与完成标准
- Workbench“常用功能”新增5个入口（巡检记录/巡查填报/隐患上报/物业自查/汛中巡检）和3个分组（电动车巡检/项目检查/防台防汛）；常用快捷方式与分组入口必须指向同一H5链接。
- 物业自查发起页必须将管理区默认设为页面顶部当前选中区域。
- 四类检查（物业自查/街镇/区县/市级）在“更多筛选”中移除首项“行政区划”；街镇/区县/市级检查移除“发起检查”按钮。
- 完成标准：四项要求落地、用户确认验证图、两仓提交推送、禅道2953附图回写。

## 代码与环境决策
- 物业手持B端是uni-app项目，仅有src/pages/workbench/index.vue且无“项目检查”页；git起初只有未跟踪bun.lock。
- 需求2–4的project-check页在兄弟仓苏住房防汛C端/苏住房G；需求文档未给新H5 URL且仓库无链接配置，用户确认两仓都要改并复用兄弟路由。
- 权威规格：常用快捷方式与分组入口共用同一H5链接；仅项目检查和防台防汛有专门兄弟路由，巡查填报和隐患上报复用最接近的兄弟路由。
- 顶部选中区识别为userStore.projectId/projectName并经from=handheld带入H5起始页；openH5追加H5 base和from=handheld，H5中用window.open、小程序中用webview导航。
- audit_status=valid；last_checked=2026-11-28T13:29:37+08:00；verdict_note：物业手持B端实见h5RouteMap、openH5、workbench(4处)，代码锚点与现状一致。

## 已完成进度
- plan review 84/100，3处灰区确认并锁定，approved_sha256=02e249cc8b…；B端工作台扩为6组，pages.json注册webview路由；H5改动完成；两仓npm run build EXIT=0。
- 更早完成的工作包括禅道证据、两仓定位、批准计划回填approved_sha256、常用功能从3项扩为8项并新增3组。
- B端localhost:8180登录凭证一度不可用；凭证已在部署面板注册验证（密码存privacy DB无明文，账号601117997/密码来自privacy DB且单引号填充回读正确，含property/admin角色和H5网关；修正secret_ref不匹配，login_user=601117997的property角色曾被admin ref覆盖）。
- 登录根因/解决：POST /api/v2.0/security/auth/userLogin曾返回400和“用户名或密码错误”但验证码通过；hop13用eval点击单个uni-button后URL→/#/pages/home/index，user/permission/msg 200，token在localStorage（42259字符），当前区域嘉樾时代花园（projectId=667585159348728），工作台加载6组，锚点src/pages/workbench/index.vue:197-256。
- 提交状态：用户确认验证并授权免二次问提交推送与禅道回写；提交回写仍待处理，费用阈值交接细节见交接链实体。

<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao_task_2953",
  "source_extraction_id": "2db5786b906544c9bb99a7978db98aba",
  "version": 8,
  "memory_type": "entities"
}
-->